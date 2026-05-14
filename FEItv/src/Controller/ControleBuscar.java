/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.PlayList;
import Model.Video;
import View.JanelaBuscar;
import dao.Conexao;
import dao.PlaylistDAO;
import dao.VideoDAO;


import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;


/**
 *
 * @author Murilo
 */
public class ControleBuscar {
    
    private JanelaBuscar tela5;
 
    

    public ControleBuscar(JanelaBuscar tela5) {
        this.tela5 = tela5;
    }

    
    public void voltar(){
       tela5.dispose();
    }
    public void buscar(){
        String nome  = tela5.getTxt_busca().getText();
        
        Conexao conexao = new Conexao();
     
        try{
           Connection conn = conexao.getConnection();
            VideoDAO dao = new VideoDAO(conn);
            ArrayList<Video> videos = dao.buscar(nome);
            tela5.exibirResultados(videos);
        }catch(SQLException e){
            JOptionPane.showMessageDialog((tela5),"Erro: " + e.getMessage());
            e.printStackTrace();
        }
            
    }
    public void adicionarVideoPlaylist(Video v){
          Conexao conexao = new Conexao();
          
          try{
               Connection conn = conexao.getConnection();
               PlaylistDAO dao = new PlaylistDAO(conn);
               //busca as playlists do usuario
               ArrayList<PlayList> playlists = dao.buscarPlaylist(tela5.getUsuarioLogado().getNome_usuario());
               
               if(playlists.isEmpty()){
                   JOptionPane.showMessageDialog(tela5, "Você não tem playlists criadas");
                   return;
               } 
               //cria uma lista com os nomes das playlists
               ArrayList<String> nomes = new ArrayList<>();
               for(PlayList p : playlists){
                   nomes.add(p.getNome());
               }
               
               String escolha = (String) JOptionPane.showInputDialog(tela5,
                       "Escolha a playlist: ", "Adicionar á playlist", 
                       JOptionPane.QUESTION_MESSAGE, null,nomes.toArray(),nomes.get(0));
               
               if(escolha != null){
                   //encontra o id da playlist escolhida
                   for(PlayList p : playlists){
                       if(p.getNome().equals(escolha)){
                           dao.adicionarVideo(p.getId(), v.getId());
                           JOptionPane.showMessageDialog(tela5, "Vídeo adicionado");
                           tela5.dispose();
                           break;
                       }
                   }
               }
               
              
          } catch (SQLException e){
              JOptionPane.showMessageDialog(tela5, "Erro: " + e.getMessage());
              e.printStackTrace();
          }
    }
    
}
