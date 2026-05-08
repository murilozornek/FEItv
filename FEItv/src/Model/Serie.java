/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Murilo
 */
public class Serie extends Video{
    private int episodio, temporadas;

    public Serie(int episodio, int temporadas, String titulo, String genero, 
                 int duracao, int ano) {
        super(titulo, genero, duracao, ano);
        this.episodio = episodio;
        this.temporadas = temporadas;
    }
    // para buscar no banco de dados
    public Serie(int episodio, int temporadas, String titulo, String genero,
                 int id, int duracao, int ano, String imagem) {
        super(titulo, genero, id, duracao, ano, imagem);
        this.episodio = episodio;
        this.temporadas = temporadas;
    }

    public int getEpisodio() {
        return episodio;
    }

    public int getTemporadas() {
        return temporadas;
    }

  

    @Override
    public void mostrarInfomacoes() {
        System.out.println("Serie: " + getTitulo());
        System.out.println("Gênero :" + getGenero());
        System.out.println("Duração: " + getDuracao() + "minutos");
        System.out.println("Temporadas: " + temporadas);
        System.out.println("Episodios: "+ episodio);
    }
    
    
    
}
