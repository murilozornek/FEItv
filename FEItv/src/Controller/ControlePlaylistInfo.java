/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.PlayList;
import Model.Video;
import View.JanelaBuscar;
import View.JanelaPlaylistInfo;
import dao.Conexao;
import dao.PlaylistDAO;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author Murilo
 */
public class ControlePlaylistInfo {
    private JanelaPlaylistInfo tela8;
    private PlayList playlist;

    public ControlePlaylistInfo(JanelaPlaylistInfo tela8, PlayList playlist) {
        this.tela8 = tela8;
        this.playlist = playlist;
    }
    
    
    //carregar videos da playlist
    public void carregarVideos(){
        Conexao conexao = new Conexao();
        try{
            Connection conn = conexao.getConnection();
            PlaylistDAO dao = new PlaylistDAO(conn);
            ArrayList<Video> videos = dao.buscarVideosPlaylist(playlist.getId());
            tela8.exibirVideos(videos);
        }catch(SQLException e ){
            JOptionPane.showMessageDialog(tela8, "Erro: " + e.getMessage());
            e.printStackTrace();
        }
        
    }
    //excluir playlist
    public void excluirPlaylist(){
        int confirma = JOptionPane.showConfirmDialog(tela8, "Deseja excluir a playlist"
                        + playlist.getNome()+ "?");
        if (confirma == JOptionPane.YES_OPTION) {
            Conexao conexao = new Conexao();
            try{
                Connection conn = conexao.getConnection();
                PlaylistDAO dao = new PlaylistDAO(conn);
                dao.excluirPlaylist(playlist.getId());
                JOptionPane.showMessageDialog(tela8, "Playlist excluida");
                tela8.dispose();
                
            }catch(SQLException e){
                JOptionPane.showMessageDialog(tela8, "Erro: " + e.getMessage());
                e.printStackTrace();
            }
            
        }
    }
    public void adicionarVideoPlaylist(){
        JanelaBuscar janela = new JanelaBuscar(tela8.getUsuarioLogado(),playlist.getId());
        
        // carrega os videos quando a janela de busca por fechada
        janela.addWindowListener( new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e){
                carregarVideos();
            }
        });
        janela.setVisible(true);
        
    }
    public void removerVideo(){
        Video v = tela8.getVideoSelecionado();
        if(v == null){
            JOptionPane.showMessageDialog(tela8, "Selecione um Vídeo primeiro");
            return;
            
        }
        Conexao conexao = new Conexao();
        try{
             Connection conn = conexao.getConnection();
             PlaylistDAO dao = new PlaylistDAO(conn);
             dao.removerVideos(playlist.getId(), v.getId());
             JOptionPane.showMessageDialog(tela8, "Vídeo removido");
             carregarVideos();

        } catch (SQLException e){
            JOptionPane.showMessageDialog(tela8, "Erro: " + e.getMessage());
            e.printStackTrace();
        }
          
    }
    public void voltar(){
        tela8.dispose();
    }
    
    
}
