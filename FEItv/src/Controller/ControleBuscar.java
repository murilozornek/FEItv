/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Video;
import View.JanelaBuscar;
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
    
}
