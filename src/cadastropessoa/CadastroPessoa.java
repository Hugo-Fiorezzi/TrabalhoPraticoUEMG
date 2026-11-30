/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cadastropessoa;

/**
 *
 * @author Professor
 */
public class CadastroPessoa {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Conexao.criarBaseDados(); //antes da tela, que já busca as pessoas no banco
        TelaPrincipal telaPrincipal = new TelaPrincipal();
        telaPrincipal.setSize(600,600);
        telaPrincipal.setVisible(true);
    }
    
}
