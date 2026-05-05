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
public class ListaReproducao {
    // usuarioId funciona para que cada usuario acesse apenas a propria lista de reprodução
    private int id, usuarioId;
    private String nome;
    private ArrayList<Video> videos;

    // criar uma nova lista
    public ListaReproducao(int usuarioId, String nome, ArrayList<Video> videos) {
        this.usuarioId = usuarioId;
        this.nome = nome;
        this.videos = new ArrayList<>();
    }
    //buscar no banco de dados
    public ListaReproducao(int id, int usuarioId, String nome, ArrayList<Video> videos) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.nome = nome;
        this.videos = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public int getUsuarioId() {
        return usuarioId;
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
