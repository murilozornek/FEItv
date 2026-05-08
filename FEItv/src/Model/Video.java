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
    private String titulo,genero,imagem;
    private int id,duracao,ano;
    
    
    public abstract void mostrarInfomacoes();

    public Video(String titulo, String genero, int duracao, int ano) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracao = duracao;
        this.ano = ano;
    }

    // para buscar no banco de dados
    public Video(String titulo, String genero, int id, int duracao, int ano, 
                 String imagem) {
        this.titulo = titulo;
        this.genero = genero;
        this.id = id;
        this.duracao = duracao;
        this.ano = ano;
        this.imagem = imagem;
    }

    public String getImagem() {
        return imagem;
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
