/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Serie;
import Model.Usuario;
import Model.Video;
import View.JanelaInformacao;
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
public class ControleBuscarInfo {
    private JanelaInformacao tela6;
    private Usuario usuarioLogado;

    public Usuario getUsuarioLogado() {
        return usuarioLogado;
    }

    
    
    public ControleBuscarInfo(JanelaInformacao tela6) {
        this.tela6 = tela6;
    }
    
     public void voltar(){
       tela6.dispose();
       
    }
     public void curtir(){
         Conexao conexao = new Conexao();
         try{
             Connection conn = conexao.getConnection();
             VideoDAO dao = new VideoDAO(conn);
             String nomeUsuario = tela6.getUsuarioLogado().getNome_usuario();
             int videoId = tela6.getVideoAtual().getId();
             
             if(dao.jaCurtiu(nomeUsuario, videoId)){
                 JOptionPane.showMessageDialog(tela6, "Você já curtiu esse vídeo");
             }else{
                 dao.curtir(nomeUsuario, videoId);
                 JOptionPane.showMessageDialog(tela6, "Vídeo curtido");
             }
             
         }catch (SQLException e){
             JOptionPane.showMessageDialog(tela6, "Erro: " + e.getMessage());
             e.printStackTrace();
         }
     }
     
     public void descurtir(){
         Conexao conexao = new Conexao();
         try{
             Connection conn = conexao.getConnection();
             VideoDAO dao = new VideoDAO(conn);
             String nomeUsuario = tela6.getUsuarioLogado().getNome_usuario();
             int videoId =tela6.getVideoAtual().getId();
             
             if(!dao.jaCurtiu(nomeUsuario, videoId)){
                 JOptionPane.showMessageDialog(tela6, "O vídeo ainda nao foi curtido");
             }else {
                 dao.descurtir(nomeUsuario, videoId);
                 JOptionPane.showMessageDialog(tela6, "Curtida removida");
             }
             
         }catch(SQLException e){
             JOptionPane.showMessageDialog(tela6, "Erro: " + e.getMessage());
             e.printStackTrace();
             
         }
     }
         public void carregarStatusSerie(){
             Video video = tela6.getVideoAtual();
             
             if(!(video instanceof Serie)){
                tela6.getLbl_status().setVisible(false);
                return;
                
             }
             Conexao conexao = new Conexao();
             try{
                 Connection conn = conexao.getConnection();
                 VideoDAO dao = new VideoDAO(conn);
                 String nomeUsuario = tela6.getUsuarioLogado().getNome_usuario();
                 int videoId = video.getId();
                 
                 Serie serie = (Serie) video;
                 if(dao.jaCurtiu(nomeUsuario, videoId)){
                     serie.setStatus("Em andamento");
                 } else{
                     serie.setStatus("Não iniciada");
                 }
                 
                 tela6.getLbl_status().setText("Status: " + serie.status());
                 tela6.getLbl_status().setVisible(true);

                 
             
         }catch (SQLException e){
             JOptionPane.showMessageDialog(tela6, "Erro ao carreagar statsu: " + e.getMessage());
             e.printStackTrace();
         }
     }
//     public void buscar(){
//        String nome  = tela6.getTxt_buscarInfo().getText();
//        
//        Conexao conexao = new Conexao();
//     
//        try{
//           Connection conn = conexao.getConnection();
//             VideoDAO dao = new VideoDAO(conn);
//            ArrayList<Video> videos = dao.buscar(nome);
//            tela6.exibirResultados(videos);
//        }catch(SQLException e){
//            JOptionPane.showMessageDialog((tela6),"Erro: " + e.getMessage());
//            e.printStackTrace();
//        }
//            
//    }
    
}
