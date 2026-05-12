/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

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

    public ControleBuscarInfo(JanelaInformacao tela6) {
        this.tela6 = tela6;
    }
    
     public void voltar(){
       tela6.dispose();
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
