package cadastropessoa;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class TelaCadProduto extends javax.swing.JInternalFrame {

    private static final Locale BRASIL = Locale.forLanguageTag("pt-BR");

    private final ProdutoDAO produtoDAO = new ProdutoDAO();
    private final PessoaDAO pessoaDAO = new PessoaDAO();

    private final List<PessoaJuridica> fornecedores = new ArrayList<>();
    private List<Produto> produtos = new ArrayList<>();
    private int posicao = -1;

    public TelaCadProduto() {
        initComponents();
        carregarFornecedores();
        carregarProdutos();
        limparCampos();

        tblProdutos.getSelectionModel().addListSelectionListener(evt -> {
            int linha = tblProdutos.getSelectedRow();
            if (!evt.getValueIsAdjusting() && linha != -1 && linha != posicao) {
                mostrarProduto(linha);
            }
        });
    }

    private void carregarFornecedores() {
        fornecedores.clear();
        cbFornecedor.removeAllItems();
        for (Pessoa pessoa : pessoaDAO.listar()) {
            if (pessoa instanceof PessoaJuridica) {
                fornecedores.add((PessoaJuridica) pessoa);
                cbFornecedor.addItem(pessoa.getNome());
            }
        }
        cbFornecedor.setSelectedIndex(-1);
    }

    private void carregarProdutos() {
        produtos = produtoDAO.listar();
        DefaultTableModel modelo = (DefaultTableModel) tblProdutos.getModel();
        modelo.setRowCount(0);
        for (Produto produto : produtos) {
            modelo.addRow(new Object[] {
                produto.getId(),
                produto.getNome(),
                "R$ " + formatarValor(produto.getPreco()),
                produto.getEstoque(),
                produto.getFornecedor().getNome()
            });
        }
    }

    private String formatarValor(double valor) {
        return String.format(BRASIL, "%.2f", valor);
    }

    private void mostrarProduto(int indice) {
        posicao = indice;
        Produto produto = produtos.get(indice);
        txtNome.setText(produto.getNome());
        txtPreco.setText(formatarValor(produto.getPreco()));
        txtEstoque.setText(String.valueOf(produto.getEstoque()));

        cbFornecedor.setSelectedIndex(-1);
        for (int i = 0; i < fornecedores.size(); i++) {
            if (fornecedores.get(i).getId().equals(produto.getFornecedor().getId())) {
                cbFornecedor.setSelectedIndex(i);
                break;
            }
        }

        tblProdutos.setRowSelectionInterval(indice, indice);
        tblProdutos.scrollRectToVisible(tblProdutos.getCellRect(indice, 0, true));
        lblPosicao.setText("Produto " + (indice + 1) + " de " + produtos.size());
    }

    private void limparCampos() {
        posicao = -1;
        txtNome.setText("");
        txtPreco.setText("");
        txtEstoque.setText("");
        cbFornecedor.setSelectedIndex(-1);
        tblProdutos.clearSelection();
        lblPosicao.setText("Novo produto");
        txtNome.requestFocusInWindow();
    }

    private Produto lerProdutoDaTela() {
        String nome = txtNome.getText().trim();
        String textoPreco = txtPreco.getText().trim();
        String textoEstoque = txtEstoque.getText().trim();

        if (nome.isEmpty() || textoPreco.isEmpty() || textoEstoque.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos: nome, preço e estoque.");
            return null;
        }
        if (fornecedores.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não há fornecedores. Cadastre uma Pessoa Jurídica antes de cadastrar produtos.");
            return null;
        }
        int indiceFornecedor = cbFornecedor.getSelectedIndex();
        if (indiceFornecedor == -1) {
            JOptionPane.showMessageDialog(this, "Selecione o fornecedor do produto.");
            return null;
        }

        double preco;
        try {
            preco = Double.parseDouble(textoPreco.replace(",", "."));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Preço inválido. Digite apenas números, ex.: 10,50");
            return null;
        }
        int estoque;
        try {
            estoque = Integer.parseInt(textoEstoque);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Estoque inválido. Digite um número inteiro, ex.: 20");
            return null;
        }
        if (preco <= 0) {
            JOptionPane.showMessageDialog(this, "O preço deve ser maior que zero.");
            return null;
        }
        if (estoque < 0) {
            JOptionPane.showMessageDialog(this, "O estoque não pode ser negativo.");
            return null;
        }

        return new Produto(nome, preco, estoque, fornecedores.get(indiceFornecedor));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblNome = new javax.swing.JLabel();
        lblPreco = new javax.swing.JLabel();
        lblEstoque = new javax.swing.JLabel();
        lblFornecedor = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        txtPreco = new javax.swing.JTextField();
        txtEstoque = new javax.swing.JTextField();
        cbFornecedor = new javax.swing.JComboBox<>();
        btnGravar = new javax.swing.JButton();
        btnNovo = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnListar = new javax.swing.JButton();
        btnAnterior = new javax.swing.JButton();
        lblPosicao = new javax.swing.JLabel();
        btnProximo = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblProdutos = new javax.swing.JTable();

        setClosable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Cadastro de Produtos");

        lblNome.setText("Nome:");

        lblPreco.setText("Preço (R$):");

        lblEstoque.setText("Estoque:");

        lblFornecedor.setText("Fornecedor:");

        btnGravar.setText("Gravar");
        btnGravar.setToolTipText("Grava um produto novo ou atualiza o produto exibido");
        btnGravar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGravarActionPerformed(evt);
            }
        });

        btnNovo.setText("Novo");
        btnNovo.setToolTipText("Limpa a tela para cadastrar um produto novo");
        btnNovo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNovoActionPerformed(evt);
            }
        });

        btnExcluir.setText("Excluir");
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });

        btnListar.setText("Listar");
        btnListar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListarActionPerformed(evt);
            }
        });

        btnAnterior.setText("◀");
        btnAnterior.setToolTipText("Produto anterior");
        btnAnterior.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnteriorActionPerformed(evt);
            }
        });

        lblPosicao.setText("Novo produto");

        btnProximo.setText("▶");
        btnProximo.setToolTipText("Próximo produto");
        btnProximo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProximoActionPerformed(evt);
            }
        });

        tblProdutos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nome", "Preço", "Estoque", "Fornecedor"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblProdutos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblProdutos.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(tblProdutos);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNome)
                            .addComponent(lblPreco)
                            .addComponent(lblEstoque)
                            .addComponent(lblFornecedor))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNome)
                            .addComponent(txtPreco)
                            .addComponent(txtEstoque)
                            .addComponent(cbFornecedor, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnGravar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnNovo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnExcluir)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnListar)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnAnterior)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblPosicao)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnProximo)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 520, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNome)
                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPreco)
                    .addComponent(txtPreco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEstoque)
                    .addComponent(txtEstoque, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFornecedor)
                    .addComponent(cbFornecedor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGravar)
                    .addComponent(btnNovo)
                    .addComponent(btnExcluir)
                    .addComponent(btnListar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAnterior)
                    .addComponent(lblPosicao)
                    .addComponent(btnProximo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGravarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGravarActionPerformed
        Produto produto = lerProdutoDaTela();
        if (produto == null) {
            return;
        }
        boolean gravou;
        String mensagem;
        if (posicao == -1) {
            gravou = produtoDAO.inserir(produto);
            mensagem = "Produto cadastrado com sucesso!";
        } else {
            produto.setId(produtos.get(posicao).getId());
            gravou = produtoDAO.atualizar(produto);
            mensagem = "Produto atualizado com sucesso!";
        }
        if (gravou) {
            JOptionPane.showMessageDialog(this, mensagem);
            carregarProdutos();
            limparCampos();
        }
    }//GEN-LAST:event_btnGravarActionPerformed

    private void btnNovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoActionPerformed
        carregarFornecedores();
        limparCampos();
    }//GEN-LAST:event_btnNovoActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        if (posicao == -1) {
            JOptionPane.showMessageDialog(this,
                    "Nenhum produto está sendo exibido para excluir!\n"
                    + "Use ◀ ▶ ou clique num produto da tabela.");
            return;
        }
        Produto produto = produtos.get(posicao);
        int resposta = JOptionPane.showConfirmDialog(this,
                "Deseja realmente excluir o produto \"" + produto.getNome() + "\"?",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION);
        if (resposta == JOptionPane.YES_OPTION && produtoDAO.excluir(produto)) {
            JOptionPane.showMessageDialog(this, "Produto excluído com sucesso!");
            carregarProdutos();
            limparCampos();
        }
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnListarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListarActionPerformed
        carregarProdutos();
        limparCampos();
        if (produtos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nenhum produto cadastrado.");
            return;
        }
        StringBuilder texto = new StringBuilder();
        for (Produto p : produtos) {
            texto.append(p.toString()).append("\n --------- \n");
        }
        JOptionPane.showMessageDialog(this, texto.toString());
    }//GEN-LAST:event_btnListarActionPerformed

    private void btnAnteriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnteriorActionPerformed
        if (produtos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nenhum produto cadastrado.");
            return;
        }
        int anterior = (posicao == -1) ? produtos.size() - 1 : posicao - 1;
        if (anterior >= 0) {
            mostrarProduto(anterior);
        } else {
            JOptionPane.showMessageDialog(this, "Não existem mais produtos no cadastro");
            limparCampos();
        }
    }//GEN-LAST:event_btnAnteriorActionPerformed

    private void btnProximoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProximoActionPerformed
        if (produtos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nenhum produto cadastrado.");
            return;
        }
        int proximo = posicao + 1;
        if (proximo < produtos.size()) {
            mostrarProduto(proximo);
        } else {
            JOptionPane.showMessageDialog(this, "Não existem mais produtos no cadastro");
            limparCampos();
        }
    }//GEN-LAST:event_btnProximoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAnterior;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnGravar;
    private javax.swing.JButton btnListar;
    private javax.swing.JButton btnNovo;
    private javax.swing.JButton btnProximo;
    private javax.swing.JComboBox<String> cbFornecedor;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblEstoque;
    private javax.swing.JLabel lblFornecedor;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel lblPosicao;
    private javax.swing.JLabel lblPreco;
    private javax.swing.JTable tblProdutos;
    private javax.swing.JTextField txtEstoque;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtPreco;
    // End of variables declaration//GEN-END:variables
}
