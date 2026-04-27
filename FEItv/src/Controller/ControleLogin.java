/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Pessoa;
import View.JanelaLogin;
import dao.Conexao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class ControleLogin {
    private JanelaLogin tela3;

    public ControleLogin(JanelaLogin tela3) {
        this.tela3 = tela3;
    }
    
    public void loginUsuario(){
        Pessoa pessoa = new Pessoa(null,tela3.getNome)
    }
    
}
