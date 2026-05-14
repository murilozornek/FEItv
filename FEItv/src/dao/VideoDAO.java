/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * 
 * @author Murilo
 */
import Model.Filme;
import Model.Serie;
import Model.Video;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;

public class VideoDAO {
    private Connection conn;

    public VideoDAO(Connection conn) {
        this.conn = conn;
    }

    public ArrayList<Video> buscar(String nome) throws SQLException {
        ArrayList<Video> lista = new ArrayList<>();
        String sql = "SELECT v.id,v.titulo,v.genero,v.tipo,v.duracao_minutos,"
                + "v.ano, v.imagem, s.temporadas, s.episodios  FROM videos v "
                + "LEFT JOIN serie s ON v.id = s.id WHERE LOWER (titulo) LIKE LOWER(?)";
        PreparedStatement statement  = conn.prepareStatement(sql);
        
        statement.setString(1,"%" + nome+ "%");
        ResultSet resultado = statement.executeQuery();
        
        while(resultado.next()){
            String tipo = resultado.getString("tipo");
            int id = resultado.getInt("id");
            String titulo = resultado.getString("titulo");
            String genero = resultado.getString("genero");
            int duracao = resultado.getInt("duracao_minutos");
            int ano = resultado.getInt("ano");
            String imagem = resultado.getString("imagem");
            
            
            
            if(tipo.equals("Filme")){
                lista.add(new Filme(titulo,genero,id,duracao,ano,imagem));
            }else{
                int temporadas = resultado.getInt("temporadas");
                int episodios = resultado.getInt("episodios");
                
                lista.add(new Serie(temporadas,episodios,titulo,genero,id,duracao,ano,imagem));
            }
            
        }
        return lista;
        
    }
    public void curtir(String nomeUsuario, int videoId) throws SQLException{
        String sql = "INSERT INTO curtida (nome_usuario, video_id) VALUES(?,?)";
        PreparedStatement statement = conn.prepareStatement(sql);
        statement.setString(1,nomeUsuario);
        statement.setInt(2, videoId);
        statement.execute();
        
    }
    public void descurtir(String nomeUsuario,int videoId) throws SQLException{
        String sql = "DELETE FROM curtida WHERE nome_usuario = ? AND video_id = ?";
        PreparedStatement statement = conn.prepareStatement(sql);
        statement.setString(1,nomeUsuario );
        statement.setInt(2, videoId);
        statement.execute();
        
    }  
    
    public boolean jaCurtiu(String nomeUsuario,int videoId) throws SQLException {
        String sql = "SELECT * FROM curtida WHERE nome_usuario = ? AND video_id = ?";
        PreparedStatement statement = conn.prepareStatement(sql);
        statement.setString(1,nomeUsuario);
        statement.setInt(2,videoId);
        ResultSet resultado = statement.executeQuery();
        
        return resultado.next();
    }
    
    public ArrayList<Video> buscarVideosCurtidos(String nomeUsuario) throws SQLException {
        ArrayList<Video> lista = new ArrayList<>();
        String sql = "SELECT v.id,v.titulo,v.genero,v.tipo,v.duracao_minutos,"
                + "v.ano, v.imagem, s.temporadas, s.episodios  FROM videos v "
                + "LEFT JOIN serie s ON v.id = s.id "
                + "INNER JOIN curtida c on v.id = c.video_id "
                + "WHERE LOWER(c.nome_usuario) = LOWER(?)";
        PreparedStatement statement  = conn.prepareStatement(sql);
        
        statement.setString(1,nomeUsuario);
        ResultSet resultado = statement.executeQuery();
        
        while(resultado.next()){
            String tipo = resultado.getString("tipo");
            int id = resultado.getInt("id");
            String titulo = resultado.getString("titulo");
            String genero = resultado.getString("genero");
            int duracao = resultado.getInt("duracao_minutos");
            int ano = resultado.getInt("ano");
            String imagem = resultado.getString("imagem");
            
            
            
            if(tipo.equals("Filme")){
                lista.add(new Filme(titulo,genero,id,duracao,ano,imagem));
            }else{
                int temporadas = resultado.getInt("temporadas");
                int episodios = resultado.getInt("episodios");
                
                lista.add(new Serie(temporadas,episodios,titulo,genero,id,duracao,ano,imagem));
            }
            
        }
        return lista;
        
    }

}
