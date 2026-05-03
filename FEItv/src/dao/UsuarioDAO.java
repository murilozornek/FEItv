/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import Model.Usuario;
import java.sql.ResultSet;

public class UsuarioDAO {
    private Connection  conn;

    public UsuarioDAO(Connection conn) {
        this.conn = conn;
    }
    
    
    public void cadastrar(Usuario pessoa)throws SQLException {
        String sql = "insert into usuario(nome,nome_usuario,senha) values (?,?,?)";
        PreparedStatement statement = conn.prepareStatement(sql);
        
        statement.setString(1,pessoa.getNome());
        statement.setString(2,pessoa.getNome_usuario());
        statement.setString(3,pessoa.getSenha());
        
        statement.execute();
        conn.close();
    }
    public ResultSet consultar(Usuario pessoa) throws SQLException{
        String sql = "SELECT * FROM usuario WHERE nome_usuario = ? AND senha = ?";
        PreparedStatement statement = conn.prepareStatement(sql);
        
        statement.setString(1,pessoa.getNome_usuario());
        statement.setString(2,pessoa.getSenha());
        statement.execute();
        ResultSet resultado = statement.getResultSet();
        conn.close();
        return resultado;
        
        
    }
    
    
}
