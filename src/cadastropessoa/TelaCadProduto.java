/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package cadastropessoa;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author peuan
 */
public class TelaCadProduto extends javax.swing.JInternalFrame {
    
private ProdutoDAO produtoDAO = new ProdutoDAO();
private PessoaDAO pessoaDAO = new PessoaDAO();

private List<PessoaJuridica> fornecedores = new ArrayList<>();
private List<Produto> produtos = new ArrayList<>();

    /**
     * Creates new form TelaCadProduto
     */
  public TelaCadProduto() {

    initComponents();

    configurarTabela();
    carregarFornecedores();
    carregarProdutos();

    btnExcluir.addActionListener(evt -> btnExcluirActionPerformed(evt));

    btnLimpar.addActionListener(evt -> btnLimparActionPerformed(evt));

    tblProdutos.getSelectionModel().addListSelectionListener(evt -> {
        if (!evt.getValueIsAdjusting()) {
            selecionarProduto();
        }
    });
}
    private void configurarTabela() {

    DefaultTableModel modelo = new DefaultTableModel(
        new Object[][] {},
        new String[] {
            "ID", "Nome", "Preço", "Qtd Estoque", "Fornecedor"
        }
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    tblProdutos.setModel(modelo);
}

private void carregarFornecedores() {

    fornecedores.clear();
    cbFornecedor.removeAllItems();

    List<Pessoa> pessoas = pessoaDAO.listar();

    for (Pessoa pessoa : pessoas) {

        if (pessoa instanceof PessoaJuridica) {

            PessoaJuridica fornecedor = (PessoaJuridica) pessoa;

            fornecedores.add(fornecedor);
            cbFornecedor.addItem(fornecedor.getNome());
        }
    }
}

private void carregarProdutos() {

    produtos = produtoDAO.listar();

    DefaultTableModel modelo =
            (DefaultTableModel) tblProdutos.getModel();

    modelo.setRowCount(0);

    for (Produto produto : produtos) {

        modelo.addRow(new Object[] {
        produto.getId(),
        produto.getNome(),
        produto.getPreco(),
        produto.getEstoque(),
        produto.getFornecedor() != null
        ? produto.getFornecedor().getNome()
        : "Sem fornecedor"
});
    }
}


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblNome = new javax.swing.JLabel();
        lblPreco = new javax.swing.JLabel();
        lblEstoque = new javax.swing.JLabel();
        lblFornecedor = new javax.swing.JLabel();
        btnSalvar = new javax.swing.JButton();
        btnAtualizar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        txtNome = new javax.swing.JTextField();
        txtPreco = new javax.swing.JTextField();
        txtEstoque = new javax.swing.JTextField();
        cbFornecedor = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblProdutos = new javax.swing.JTable();

        setMaximizable(true);
        setResizable(true);
        setTitle("Cadastro Produtos");

        lblNome.setText("Nome do Produto");

        lblPreco.setText("Preço");

        lblEstoque.setText("Qtd no estoque");

        lblFornecedor.setText("Fornecedor");

        btnSalvar.setText("Salvar");
        btnSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalvarActionPerformed(evt);
            }
        });

        btnAtualizar.setText("Atualizar");
        btnAtualizar.setActionCommand("");
        btnAtualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtualizarActionPerformed(evt);
            }
        });

        btnExcluir.setText("Excluir ");

        btnLimpar.setText("Limpar");

        txtNome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNomeActionPerformed(evt);
            }
        });

        txtPreco.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPrecoActionPerformed(evt);
            }
        });

        txtEstoque.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtEstoqueActionPerformed(evt);
            }
        });

        cbFornecedor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbFornecedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbFornecedorActionPerformed(evt);
            }
        });

        tblProdutos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Nome", "Preço", "Qtd Estoque", "Fornecedor"
            }
        ));
        jScrollPane1.setViewportView(tblProdutos);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnSalvar)
                        .addGap(18, 18, 18)
                        .addComponent(btnAtualizar)
                        .addGap(27, 27, 27)
                        .addComponent(btnExcluir)
                        .addGap(30, 30, 30)
                        .addComponent(btnLimpar)
                        .addContainerGap(37, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNome, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblFornecedor)
                            .addComponent(lblPreco)
                            .addComponent(lblEstoque))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(151, 151, 151)
                                .addComponent(cbFornecedor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(89, 89, 89)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtPreco)
                                    .addComponent(txtNome)
                                    .addComponent(txtEstoque))
                                .addContainerGap())))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNome, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPreco)
                    .addComponent(txtPreco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEstoque)
                    .addComponent(txtEstoque, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFornecedor)
                    .addComponent(cbFornecedor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLimpar)
                    .addComponent(btnExcluir)
                    .addComponent(btnAtualizar)
                    .addComponent(btnSalvar))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(38, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
        try {

        String nome = txtNome.getText().trim();
        double preco = Double.parseDouble(
            txtPreco.getText().replace(",", ".")
        );
        int estoque = Integer.parseInt(txtEstoque.getText());

        int indice = cbFornecedor.getSelectedIndex();

        if (nome.isEmpty() || indice == -1) {
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "Preencha todos os campos!"
            );
            return;
        }

        if (preco <= 0 || estoque < 0) {
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "Preço deve ser maior que zero e estoque não pode ser negativo."
            );
            return;
        }

        PessoaJuridica fornecedor = fornecedores.get(indice);

        Produto produto = new Produto(
            nome,
            preco,
            estoque,
            fornecedor
        );

        if (produtoDAO.inserir(produto)) {

            javax.swing.JOptionPane.showMessageDialog(
                this,
                "Produto cadastrado com sucesso!"
            );

            carregarProdutos();

            txtNome.setText("");
            txtPreco.setText("");
            txtEstoque.setText("");
            cbFornecedor.setSelectedIndex(-1);

        }

    } catch (NumberFormatException e) {

        javax.swing.JOptionPane.showMessageDialog(
            this,
            "Informe um preço e uma quantidade válidos!"
        );

    }
    }//GEN-LAST:event_btnSalvarActionPerformed

    private void btnAtualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtualizarActionPerformed
 int linha = tblProdutos.getSelectedRow();

    if (linha == -1) {
        javax.swing.JOptionPane.showMessageDialog(
            this,
            "Selecione um produto na tabela para atualizar!"
        );
        return;
    }

    try {

        String nome = txtNome.getText().trim();
        double preco = Double.parseDouble(
            txtPreco.getText().replace(",", ".")
        );
        int estoque = Integer.parseInt(txtEstoque.getText());

        int indiceFornecedor = cbFornecedor.getSelectedIndex();

        if (nome.isEmpty() || indiceFornecedor == -1) {
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "Preencha todos os campos!"
            );
            return;
        }

        if (preco <= 0 || estoque < 0) {
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "Preço deve ser maior que zero e estoque não pode ser negativo."
            );
            return;
        }

        Produto produto = produtos.get(linha);

        produto.setNome(nome);
        produto.setPreco(preco);
        produto.setEstoque(estoque);
        produto.setFornecedor(fornecedores.get(indiceFornecedor));

        if (produtoDAO.atualizar(produto)) {

            javax.swing.JOptionPane.showMessageDialog(
                this,
                "Produto atualizado com sucesso!"
            );

            carregarProdutos();
            limparCampos();
        }

    } catch (NumberFormatException e) {

        javax.swing.JOptionPane.showMessageDialog(
            this,
            "Informe um preço e uma quantidade válidos!"
        );
    }
    }//GEN-LAST:event_btnAtualizarActionPerformed
private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {

    int linha = tblProdutos.getSelectedRow();

    if (linha == -1) {
        javax.swing.JOptionPane.showMessageDialog(
            this,
            "Selecione um produto na tabela para excluir!"
        );
        return;
    }

    int resposta = javax.swing.JOptionPane.showConfirmDialog(
        this,
        "Deseja realmente excluir este produto?",
        "Confirmar exclusão",
        javax.swing.JOptionPane.YES_NO_OPTION
    );

    if (resposta == javax.swing.JOptionPane.YES_OPTION) {

        Produto produto = produtos.get(linha);

        if (produtoDAO.excluir(produto)) {

            javax.swing.JOptionPane.showMessageDialog(
                this,
                "Produto excluído com sucesso!"
            );

            carregarProdutos();
            limparCampos();
        }
    }
}
  
private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {
    limparCampos();
}

private void limparCampos() {

    txtNome.setText("");
    txtPreco.setText("");
    txtEstoque.setText("");

    if (cbFornecedor.getItemCount() > 0) {
        cbFornecedor.setSelectedIndex(0);
    }

    tblProdutos.clearSelection();
}

private void selecionarProduto() {

    int linha = tblProdutos.getSelectedRow();

    if (linha != -1 && linha < produtos.size()) {

        Produto produto = produtos.get(linha);

        txtNome.setText(produto.getNome());
        txtPreco.setText(String.valueOf(produto.getPreco()));
        txtEstoque.setText(String.valueOf(produto.getEstoque()));

        if (produto.getFornecedor() != null) {

            for (int i = 0; i < fornecedores.size(); i++) {

                if (fornecedores.get(i).getId().equals(
                    produto.getFornecedor().getId()
                )) {
                    cbFornecedor.setSelectedIndex(i);
                    break;
                }
            }
        }
    }
}
    private void txtNomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNomeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNomeActionPerformed

    private void cbFornecedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbFornecedorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbFornecedorActionPerformed

    private void txtPrecoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPrecoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPrecoActionPerformed

    private void txtEstoqueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEstoqueActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEstoqueActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtualizar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JComboBox<String> cbFornecedor;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblEstoque;
    private javax.swing.JLabel lblFornecedor;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel lblPreco;
    private javax.swing.JTable tblProdutos;
    private javax.swing.JTextField txtEstoque;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtPreco;
    // End of variables declaration//GEN-END:variables
}
