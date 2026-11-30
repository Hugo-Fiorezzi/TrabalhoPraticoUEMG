package cadastropessoa;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class TelaVenda extends javax.swing.JInternalFrame {

    private static final Locale BRASIL = Locale.forLanguageTag("pt-BR");

    private final PessoaDAO pessoaDAO = new PessoaDAO();
    private final ProdutoDAO produtoDAO = new ProdutoDAO();
    private final VendaDAO vendaDAO = new VendaDAO();

    private final List<PessoaFisica> clientes = new ArrayList<>();
    private final List<Produto> produtos = new ArrayList<>();

    private final List<ItemVenda> itens = new ArrayList<>();

    public TelaVenda() {
        initComponents();
        carregarClientes();
        carregarProdutos();
    }

    private void carregarClientes() {
        clientes.clear();
        cbCliente.removeAllItems();
        for (Pessoa pessoa : pessoaDAO.listar()) {
            if (pessoa instanceof PessoaFisica) {
                clientes.add((PessoaFisica) pessoa);
                cbCliente.addItem(pessoa.getNome());
            }
        }
        cbCliente.setSelectedIndex(-1);
    }

    private void carregarProdutos() {
        produtos.clear();
        cbProduto.removeAllItems();
        produtos.addAll(produtoDAO.listar());
        for (Produto produto : produtos) {
            cbProduto.addItem(produto.getNome() + " (estoque: " + produto.getEstoque() + ")");
        }
        cbProduto.setSelectedIndex(-1);
        txtValorUnitario.setText("");
    }

    private Produto getProdutoSelecionado() {
        int indice = cbProduto.getSelectedIndex();
        if (indice < 0 || indice >= produtos.size()) {
            return null;
        }
        return produtos.get(indice);
    }

    private int quantidadeNaVenda(Produto produto) {
        int total = 0;
        for (ItemVenda item : itens) {
            if (item.getProduto().getId().equals(produto.getId())) {
                total += item.getQuantidade();
            }
        }
        return total;
    }

    private double calcularTotal() {
        double total = 0;
        for (ItemVenda item : itens) {
            total += item.getQuantidade() * item.getValorUnitario();
        }
        return total;
    }

    private void atualizarTotal() {
        lblTotal.setText("Total: R$ " + formatarValor(calcularTotal()));
    }

    private String formatarValor(double valor) {
        return String.format(BRASIL, "%.2f", valor);
    }

    private void limparVenda() {
        itens.clear();
        ((DefaultTableModel) tblItens.getModel()).setRowCount(0);
        cbCliente.setSelectedIndex(-1);
        txtQuantidade.setText("1");
        atualizarTotal();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblCliente = new javax.swing.JLabel();
        cbCliente = new javax.swing.JComboBox<>();
        lblProduto = new javax.swing.JLabel();
        cbProduto = new javax.swing.JComboBox<>();
        lblQuantidade = new javax.swing.JLabel();
        txtQuantidade = new javax.swing.JTextField();
        lblValorUnitario = new javax.swing.JLabel();
        txtValorUnitario = new javax.swing.JTextField();
        btnAdicionarItem = new javax.swing.JButton();
        btnRemoverItem = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblItens = new javax.swing.JTable();
        lblTotal = new javax.swing.JLabel();
        btnFinalizarVenda = new javax.swing.JButton();

        setClosable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Vendas");

        lblCliente.setText("Cliente");

        lblProduto.setText("Produto");

        cbProduto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbProdutoActionPerformed(evt);
            }
        });

        lblQuantidade.setText("Quantidade");

        txtQuantidade.setText("1");

        lblValorUnitario.setText("Valor unitário");

        btnAdicionarItem.setText("Adicionar item");
        btnAdicionarItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdicionarItemActionPerformed(evt);
            }
        });

        btnRemoverItem.setText("Remover item");
        btnRemoverItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoverItemActionPerformed(evt);
            }
        });

        tblItens.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Produto", "Quantidade", "Valor unitário", "Subtotal"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblItens.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblItens.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(tblItens);

        lblTotal.setFont(lblTotal.getFont().deriveFont(lblTotal.getFont().getStyle() | java.awt.Font.BOLD, lblTotal.getFont().getSize()+2));
        lblTotal.setText("Total: R$ 0,00");

        btnFinalizarVenda.setText("Finalizar venda");
        btnFinalizarVenda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFinalizarVendaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCliente)
                            .addComponent(lblProduto)
                            .addComponent(lblQuantidade))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cbCliente, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbProduto, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(lblValorUnitario)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtValorUnitario, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnAdicionarItem)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnRemoverItem)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 560, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTotal)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnFinalizarVenda)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCliente)
                    .addComponent(cbCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblProduto)
                    .addComponent(cbProduto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblQuantidade)
                    .addComponent(txtQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblValorUnitario)
                    .addComponent(txtValorUnitario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAdicionarItem)
                    .addComponent(btnRemoverItem))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTotal)
                    .addComponent(btnFinalizarVenda))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cbProdutoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbProdutoActionPerformed
        Produto produto = getProdutoSelecionado();
        if (produto != null) {
            txtValorUnitario.setText(formatarValor(produto.getPreco()));
        }
    }//GEN-LAST:event_cbProdutoActionPerformed

    private void btnAdicionarItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdicionarItemActionPerformed
        Produto produto = getProdutoSelecionado();
        if (produto == null) {
            JOptionPane.showMessageDialog(this, "Selecione um produto.");
            return;
        }

        int quantidade;
        double valorUnitario;
        try {
            quantidade = Integer.parseInt(txtQuantidade.getText().trim());
            valorUnitario = Double.parseDouble(txtValorUnitario.getText().trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Informe uma quantidade inteira e um valor unitário válidos.");
            return;
        }
        if (quantidade <= 0) {
            JOptionPane.showMessageDialog(this, "A quantidade deve ser maior que zero.");
            return;
        }
        if (valorUnitario <= 0) {
            JOptionPane.showMessageDialog(this, "O valor unitário deve ser maior que zero.");
            return;
        }

        int jaNaVenda = quantidadeNaVenda(produto);
        if (jaNaVenda + quantidade > produto.getEstoque()) {
            JOptionPane.showMessageDialog(this,
                    "Estoque insuficiente para \"" + produto.getNome() + "\".\n"
                    + "Em estoque: " + produto.getEstoque()
                    + " | Já nesta venda: " + jaNaVenda
                    + " | Disponível: " + (produto.getEstoque() - jaNaVenda),
                    "Estoque insuficiente", JOptionPane.WARNING_MESSAGE);
            return;
        }

        ItemVenda item = new ItemVenda(produto, quantidade, valorUnitario);
        itens.add(item);
        ((DefaultTableModel) tblItens.getModel()).addRow(new Object[] {
            produto.getNome(),
            quantidade,
            formatarValor(valorUnitario),
            formatarValor(quantidade * valorUnitario)
        });
        atualizarTotal();
        txtQuantidade.setText("1");
    }//GEN-LAST:event_btnAdicionarItemActionPerformed

    private void btnRemoverItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoverItemActionPerformed
        int linha = tblItens.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione na tabela o item que deseja remover.");
            return;
        }
        itens.remove(linha);
        ((DefaultTableModel) tblItens.getModel()).removeRow(linha);
        atualizarTotal();
    }//GEN-LAST:event_btnRemoverItemActionPerformed

    private void btnFinalizarVendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalizarVendaActionPerformed
        int indiceCliente = cbCliente.getSelectedIndex();
        if (indiceCliente < 0) {
            JOptionPane.showMessageDialog(this, "Selecione o cliente da venda.");
            return;
        }
        if (itens.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Adicione pelo menos um item à venda.");
            return;
        }

        double total = calcularTotal();
        Venda venda = new Venda(clientes.get(indiceCliente), new ArrayList<>(itens));

        if (vendaDAO.inserir(venda)) {
            JOptionPane.showMessageDialog(this,
                    "Venda nº " + venda.getId() + " finalizada com sucesso!\n"
                    + "Total: R$ " + formatarValor(total));
            limparVenda();
        }
        carregarProdutos();
    }//GEN-LAST:event_btnFinalizarVendaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdicionarItem;
    private javax.swing.JButton btnFinalizarVenda;
    private javax.swing.JButton btnRemoverItem;
    private javax.swing.JComboBox<String> cbCliente;
    private javax.swing.JComboBox<String> cbProduto;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JLabel lblProduto;
    private javax.swing.JLabel lblQuantidade;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JLabel lblValorUnitario;
    private javax.swing.JTable tblItens;
    private javax.swing.JTextField txtQuantidade;
    private javax.swing.JTextField txtValorUnitario;
    // End of variables declaration//GEN-END:variables
}
