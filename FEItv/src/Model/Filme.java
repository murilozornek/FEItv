/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Murilo
 */
public class Filme extends Video {

    public Filme(String titulo, String genero, int duracao, int ano) {
        super(titulo, genero, duracao, ano);
    }
    // para buscar no banco de dadps
    public Filme(String titulo, String genero, int id, int duracao, int ano,
                 String imagem) {
        super(titulo, genero, id, duracao, ano, imagem);
    }

  

    @Override
    public void mostrarInfomacoes() {
        System.out.println("Filme: "+ getTitulo());
        System.out.println("Gênero: "+  getGenero());
        System.out.println("Duração: "+ getDuracao() + "minutos");
        System.out.println("Ano: "+ getAno());
        
    }

    
   
    
    
}
