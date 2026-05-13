/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.PlayList;
import View.JanelaPlaylist;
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
public class ControlePlaylist {
    
    private JanelaPlaylist tela7;

    public ControlePlaylist(JanelaPlaylist tela7) {
        this.tela7 = tela7;
    }
    
    //carregar playlist do usuario
    public void carregarPlaylist(){
        Conexao conexao = new Conexao();
        try{
            Connection conn = conexao.getConnection();
            PlaylistDAO dao = new PlaylistDAO(conn);
            String nomeUsuario = tela7.getUsuarioLogado().getNome_usuario();
            ArrayList<PlayList> playlists = dao.buscarPlaylist(nomeUsuario);
            tela7.exibirPlaylists(playlists);
        }catch(SQLException e){
            JOptionPane.showMessageDialog(tela7,"Erro: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    //criar nova playlist
    public void criarPlaylist(){
        String nome = JOptionPane.showInputDialog(tela7,"Digite o nome da playlist: ");
        if(nome != null && !nome.isEmpty()){
            Conexao conexao = new Conexao();
            try{
                Connection conn = conexao.getConnection();
                PlaylistDAO dao = new PlaylistDAO(conn);
                String nomeUsuario = tela7.getUsuarioLogado().getNome_usuario();
                dao.criarPlaylist(nome, nomeUsuario);
                JOptionPane.showMessageDialog(tela7, "Playlist criada ");
                carregarPlaylist();
            }catch(SQLException e){
                JOptionPane.showMessageDialog(tela7, "Erro: " + e.getMessage());
                e.printStackTrace();
            }
        
        }
    }
    
    //Excluir playlist
    public void excluirPlalist(int id){
        Conexao conexao = new Conexao();
        try{
            Connection conn = conexao.getConnection();
            PlaylistDAO dao = new PlaylistDAO(conn);
            dao.excluirPlaylist(id);
            JOptionPane.showMessageDialog(tela7, "Playlist excluída");
            carregarPlaylist(); 
        }catch(SQLException e){
            JOptionPane.showMessageDialog(tela7, "Erro: " + e.getMessage());
        }
        
    }
    
    public void voltar(){
        tela7.dispose();
    }
}
