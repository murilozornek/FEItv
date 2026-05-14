/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Video;
import View.JanelaVideosCurtidos;
import dao.Conexao;
import dao.VideoDAO;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
/**
 *
 * @author Murilo
 */
public class ControleVideosCurtidos {
    private JanelaVideosCurtidos curtidos;

    public ControleVideosCurtidos(JanelaVideosCurtidos curtidos) {
        this.curtidos = curtidos;
    }
    
    //carregar vidos curtidos do usuario
    public void carregarVideosCurtidos(){
        Conexao conexao = new Conexao();
        
        try{
            Connection conn = conexao.getConnection();
            VideoDAO dao = new VideoDAO(conn);
            String nomeUsuario = curtidos.getUsuarioLogado().getNome_usuario();
            System.out.println("Usuario Logado: " + nomeUsuario);
            ArrayList<Video> videos = dao.buscarVideosCurtidos(nomeUsuario);
            curtidos.exibirVideos(videos);
            
        }catch(SQLException e){
            JOptionPane.showMessageDialog(curtidos, "Erro: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public void voltar(){
        curtidos.dispose();
    }
}
