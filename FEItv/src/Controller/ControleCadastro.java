/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Usuario;
import View.JanelaCadastro;
import dao.Conexao;
import dao.UsuarioDAO;

import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;


/**
 *
 * @author Murilo
 */
public class ControleCadastro {
    private JanelaCadastro tela2;

    public ControleCadastro(JanelaCadastro tela2) {
        this.tela2 = tela2;
    }
    
    public void SalvarUsuario(){
        String nome = tela2.getTxtNome().getText();
        String nome_usuario = tela2.getTxtUsuario().getText();
        String senha = tela2.getTxtSenha().getText();
        Usuario usuario = new Usuario(nome,nome_usuario,senha);
        
        Conexao conexao = new Conexao();
        try{
            Connection conn = conexao.getConnection();
            UsuarioDAO dao = new UsuarioDAO(conn);
            dao.cadastrar(usuario);
            JOptionPane.showMessageDialog(tela2,"Usuario Cadastrado","Aviso",
                                            JOptionPane.INFORMATION_MESSAGE);
            
        }  catch (SQLException e){
               JOptionPane.showMessageDialog(tela2,"Usuario não cadastrado","Eroor",
               JOptionPane.ERROR_MESSAGE );
               e.printStackTrace();
               }
    }
    
}
