/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Usuario;
import View.JanelaInicial;
import View.JanelaLogado;
import View.JanelaLogin;
import dao.Conexao;
import dao.UsuarioDAO;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class ControleLogin {
    private JanelaLogin tela3;


    public ControleLogin(JanelaLogin tela3) {
        this.tela3 = tela3;
     
        
    }
    
    public void loginUsuario() {
        Usuario pessoa = new Usuario(null,tela3.getTxtNomeUsuario().getText(),tela3.getTxtSenhaUsuario().getText());
        Conexao conexao = new Conexao();
        
        try{
            Connection conn = conexao.getConnection();
            UsuarioDAO dao = new UsuarioDAO(conn);
            ResultSet resultado = dao.consultar(pessoa);
            if(resultado.next()){
                JOptionPane.showMessageDialog(tela3, "Login efetuado com sucesso",
                        "Aviso", JOptionPane.INFORMATION_MESSAGE);
                String nome = resultado.getString("nome");
                String nome_usuario = resultado.getString("nome_usuario");
                String senha = resultado.getString("senha");
                JanelaLogado tela4 = new JanelaLogado(new Usuario(nome,nome_usuario,senha));
                tela4.setVisible(true);
                tela3.setVisible(false);
                
                
            }else{
                JOptionPane.showMessageDialog(tela3, "Login nao efetuado","Error",
                                                JOptionPane.ERROR_MESSAGE);
            }
        }catch(SQLException e){
            JOptionPane.showMessageDialog(tela3, "Erro de conexão","Erro",
                                            JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
}
