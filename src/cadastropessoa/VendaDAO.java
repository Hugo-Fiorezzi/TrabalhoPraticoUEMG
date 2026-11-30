package cadastropessoa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class VendaDAO {

    public boolean inserir(Venda v){
        if(!vendaValida(v)){
            return false;
        }
        String sqlVenda = "INSERT INTO venda(data_venda, cliente_id) VALUES(?,?)";
        String sqlEstoque = "UPDATE produto SET estoque = estoque - ? " +
                            "WHERE id = ? AND estoque >= ?";
        String sqlItem = "INSERT INTO item_venda(venda_id, produto_id, quantidade, valor_unitario) " +
                         "VALUES(?,?,?,?)";

        try(Connection con = Conexao.getConexao()){
            if(con == null){
                return false;
            }
            con.setAutoCommit(false);
            try(PreparedStatement psVenda = con.prepareStatement(sqlVenda,
                        Statement.RETURN_GENERATED_KEYS);
                PreparedStatement psEstoque = con.prepareStatement(sqlEstoque);
                PreparedStatement psItem = con.prepareStatement(sqlItem,
                        Statement.RETURN_GENERATED_KEYS)){

                LocalDateTime data = v.getDataVenda() != null ? v.getDataVenda() : LocalDateTime.now();
                v.setDataVenda(data);
                psVenda.setTimestamp(1, Timestamp.valueOf(data));
                psVenda.setInt(2, v.getCliente().getId());
                psVenda.executeUpdate();
                try(ResultSet rs = psVenda.getGeneratedKeys()){
                    rs.next();
                    v.setId(rs.getInt(1));
                }

                for(ItemVenda item : v.getItens()){
                    psEstoque.setInt(1, item.getQuantidade());
                    psEstoque.setInt(2, item.getProduto().getId());
                    psEstoque.setInt(3, item.getQuantidade());
                    if(psEstoque.executeUpdate() == 0){
                        con.rollback();
                        desfazerIds(v);
                        JOptionPane.showMessageDialog(null,
                                "Estoque insuficiente para o produto \"" +
                                item.getProduto().getNome() + "\".\n" +
                                "A venda não foi gravada.",
                                "Estoque insuficiente", JOptionPane.WARNING_MESSAGE);
                        return false;
                    }

                    psItem.setInt(1, v.getId());
                    psItem.setInt(2, item.getProduto().getId());
                    psItem.setInt(3, item.getQuantidade());
                    psItem.setDouble(4, item.getValorUnitario());
                    psItem.executeUpdate();
                    try(ResultSet rs = psItem.getGeneratedKeys()){
                        rs.next();
                        item.setId(rs.getInt(1));
                    }
                }
                con.commit();
                return true;
            }catch(Exception ex){
                con.rollback();
                desfazerIds(v);
                JOptionPane.showMessageDialog(null,
                        "Erro ao gravar a venda. Nada foi gravado.\n" + ex.getMessage());
                return false;
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null,
                    "Erro ao gravar a venda.\n" + ex.getMessage());
            return false;
        }
    }

    private boolean vendaValida(Venda v){
        if(v == null || v.getCliente() == null || v.getCliente().getId() == null || v.getCliente().getId() <= 0){
            JOptionPane.showMessageDialog(null, "Selecione um cliente válido.");
            return false;
        }
        if(v.getItens() == null || v.getItens().isEmpty()){
            JOptionPane.showMessageDialog(null, "A venda deve possuir pelo menos um produto.");
            return false;
        }
        for(ItemVenda item : v.getItens()){
            if(item == null || item.getProduto() == null || item.getProduto().getId() == null || item.getProduto().getId() <= 0){
                JOptionPane.showMessageDialog(null, "Produto inválido na venda.");
                return false;
            }
            if(item.getQuantidade() <= 0){
                JOptionPane.showMessageDialog(null, "A quantidade deve ser maior que zero.");
                return false;
            }
            if(item.getValorUnitario() <= 0){
                JOptionPane.showMessageDialog(null, "O valor unitário deve ser maior que zero.");
                return false;
            }
        }
        return true;
    }

    private void desfazerIds(Venda v){
        v.setId(0);
        for(ItemVenda item : v.getItens()){
            item.setId(0);
        }
    }

    public boolean excluir(Venda v){
        String sql = "DELETE FROM venda WHERE id = ?";
        try(Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, v.getId());
            ps.executeUpdate();
            return true;
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null,
                    "Erro ao excluir venda: " + ex.getMessage());
            return false;
        }
    }

    public double calcularTotal(int vendaId){
        String sql = "SELECT SUM(quantidade * valor_unitario) AS total " +
                     "FROM item_venda WHERE venda_id = ?";
        try(Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, vendaId);
            try(ResultSet rs = ps.executeQuery()){
                return rs.next() ? rs.getDouble("total") : 0;
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null,
                    "Erro ao calcular o total da venda.\n" + ex.getMessage());
            return 0;
        }
    }

    public List<Venda> listar(){
        String sql = "SELECT " +
                     " v.id, v.data_venda, v.cliente_id, " +
                     " pe.nome, pe.endereco, pe.email, " +
                     " pf.cpf " +
                     "FROM venda v " +
                     " INNER JOIN pessoa_fisica pf " +
                     "  ON v.cliente_id = pf.pessoa_id " +
                     " INNER JOIN pessoa pe " +
                     "  ON pf.pessoa_id = pe.id " +
                     "ORDER BY v.id";
        List<Venda> listaVenda = new ArrayList<>();
        try(Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                PessoaFisica cliente = new PessoaFisica(
                        rs.getString("nome"),
                        rs.getString("endereco"),
                        rs.getString("email"),
                        rs.getString("cpf")
                );
                cliente.setId(rs.getInt("cliente_id"));
                List<ItemVenda> listaItens = listarItens(con, rs.getInt("id"));
                Venda venda = new Venda(cliente, listaItens);
                venda.setId(rs.getInt("id"));
                Timestamp ts = rs.getTimestamp("data_venda");
                if(ts != null){
                    venda.setDataVenda(ts.toLocalDateTime());
                }
                listaVenda.add(venda);
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null,
                    "Erro ao buscar Lista de Vendas.\n" + ex.getMessage());
        }
        return listaVenda;
    }

    private List<ItemVenda> listarItens(Connection con, int vendaId) throws Exception{
        String sql = "SELECT " +
                     " iv.id, iv.quantidade, iv.valor_unitario, " +
                     " pr.id AS produto_id, pr.nome AS produto_nome, pr.preco, pr.estoque, pr.fornecedor_id, " +
                     " pe.nome AS fornecedor_nome, pe.endereco, pe.email, " +
                     " pj.cnpj, pj.nome_fantasia " +
                     "FROM item_venda iv " +
                     " INNER JOIN produto pr " +
                     "  ON iv.produto_id = pr.id " +
                     " INNER JOIN pessoa_juridica pj " +
                     "  ON pr.fornecedor_id = pj.pessoa_id " +
                     " INNER JOIN pessoa pe " +
                     "  ON pj.pessoa_id = pe.id " +
                     "WHERE iv.venda_id = ? " +
                     "ORDER BY iv.id";
        List<ItemVenda> listaItens = new ArrayList<>();
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, vendaId);
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    PessoaJuridica fornecedor = new PessoaJuridica(
                            rs.getString("fornecedor_nome"),
                            rs.getString("endereco"),
                            rs.getString("email"),
                            rs.getString("cnpj"),
                            rs.getString("nome_fantasia")
                    );
                    fornecedor.setId(rs.getInt("fornecedor_id"));
                    Produto produto = new Produto(
                            rs.getString("produto_nome"),
                            rs.getDouble("preco"),
                            rs.getInt("estoque"),
                            fornecedor
                    );
                    produto.setId(rs.getInt("produto_id"));
                    ItemVenda item = new ItemVenda(
                            produto,
                            rs.getInt("quantidade"),
                            rs.getDouble("valor_unitario")
                    );
                    item.setId(rs.getInt("id"));
                    listaItens.add(item);
                }
            }
        }
        return listaItens;
    }

}
