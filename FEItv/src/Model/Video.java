/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Murilo
 */
public abstract class Video {
    private String titulo,genero;
    private int id,duracao,ano;
    
    public abstract void mostrarInfomacoes();

    public Video(String titulo, String genero, int duracao, int ano) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracao = duracao;
        this.ano = ano;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getGenero() {
        return genero;
    }

    public int getId() {
        return id;
    }

    public int getDuracao() {
        return duracao;
    }

    public int getAno() {
        return ano;
    }

   
    
    
    
}
