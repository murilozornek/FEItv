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
        String sql = "SELECT id,titulo,tipo, imagem  FROM \"Videos\" WHERE LOWER (titulo) LIKE LOWER(?)";
        PreparedStatement statement  = conn.prepareStatement(sql);
        
        statement.setString(1,"%" + nome+ "%");
        ResultSet resultado = statement.executeQuery();
        
        while(resultado.next()){
            String tipo = resultado.getString("tipo");
            int id = resultado.getInt("id");
            String titulo = resultado.getString("titulo");
            String imagem = resultado.getString("imagem");
            
            
            if(tipo.equals("Filme")){
                lista.add(new Filme(titulo,"",id,0,0,imagem));
            }else{
                lista.add(new Serie(0,0,titulo,"",id,0,0,imagem));
            }
            
        }
        return lista;
        
    }
  
    

}
