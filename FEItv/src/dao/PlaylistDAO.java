/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import Model.Filme;
import Model.Serie;
import Model.PlayList;
import Model.Video;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;


/**
 *
 * @author Murilo
 */
public class PlaylistDAO {
    private Connection conn;

    public PlaylistDAO(Connection conn) {
        this.conn = conn;
    }
    //função para buscar playlists do usuario
    public ArrayList<PlayList> buscarPlaylist(String nomeUsuario) throws SQLException{
        ArrayList<PlayList> lista = new ArrayList<>();
        String sql = "SELECT * FROM playlist WHERE nome_usuario = ?";
        PreparedStatement statement = conn.prepareStatement(sql);
        statement.setString(1,nomeUsuario);
        ResultSet resultado = statement.executeQuery();
        
        while(resultado.next()){
            int id = resultado.getInt("id");
            String nome = resultado.getString("nome");
            lista.add(new PlayList(id,nomeUsuario,nome));
        }
        return lista;
        
    }
    
    
    //função para criar playlist
    public void criarPlaylist(String nome, String nomeUsuario)throws SQLException{
        String sql = "INSERT INTO playlist (nome,nome_usuario) VALUES (?,?)";
        PreparedStatement statement = conn.prepareStatement(sql);
        statement.setString(1,nome);
        statement.setString(2,nomeUsuario);
        statement.execute();
    }
    
    //função para excluir uma playlist
    public void excluirPlaylist(int id) throws SQLException {
        String sql = "DELETE FROM \"playlist\" WHERE id = ?";
        PreparedStatement statement = conn.prepareStatement(sql);
        statement.setInt(1, id);
        statement.execute();
    }
    
    
    //função para adicionar videos
    public void adicionarVideo(int playlistId, int videoId) throws SQLException{
        String sql = "INSERT INTO lista_video(lista_id, video_id) VALUES (?,?)";
        PreparedStatement statement = conn.prepareStatement(sql);
        statement.setInt(1, playlistId);
        statement.setInt(2, videoId);
        statement.execute();
        
    }
    
    //função para remover videos
    public void removerVideos(int playlistId, int videoId) throws SQLException{
        String sql = "DELETE FROM lista_video WHERE lista_id = ? AND video_id = ?";
        PreparedStatement statement = conn.prepareStatement(sql);
        statement.setInt(1, playlistId);
        statement.setInt(2, videoId);
        statement.execute();
    }
    
    // função para buscar videos de uma playlist
    public ArrayList<Video> buscarVideosPlaylist(int playlistId) throws SQLException{
        ArrayList<Video> videos = new ArrayList<>();
        String sql = "SELECT v.id, v.titulo, v.tipo, v.imagem FROM videos v "
                + "JOIN lista_video lv ON v.id = lv.video_id WHERE lv.lista_id =?";
        PreparedStatement statement = conn.prepareStatement(sql);
        statement.setInt(1, playlistId);
        ResultSet resultado = statement.executeQuery();
        
        while(resultado.next()){
            int id = resultado.getInt("id");
            String titulo = resultado.getString("titulo");
            String imagem = resultado.getString("imagem");
            String tipo = resultado.getString("tipo");
            
            if(tipo.equals("Filme")){
                videos.add(new Filme(titulo,"",id,0,0,imagem));
            }else{
                videos.add(new Serie(0,0,titulo,"",id,0,0,imagem));
            }
        }
        return videos;
    }
}
