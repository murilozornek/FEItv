/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.ArrayList;

/**
 *
 * @author Murilo
 */
public class PlayList {
    // usuarioId funciona para que cada usuario acesse apenas a propria lista de reprodução
    private int id ;
    private String nomeUsuario,nome;
    private ArrayList<Video> videos;

    // criar uma nova playlist
   
    //buscar no banco de dados
    public PlayList(int id,String nomeUsuario, String nome) {
        this.id = id;
        this.nomeUsuario = nomeUsuario;
        this.nome = nome;
        
    }

    public int getId() {
        return id;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

   

    public String getNome() {
        return nome;
    }

    public ArrayList<Video> getVideos() {
        return videos;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public void adicionarVideo(Video v){
        videos.add(v);
    }
    public void removerVideo(Video v){
        videos.remove(v);
    }
    
}
