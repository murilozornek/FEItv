/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Murilo
 */
public class Serie extends Video implements Situacao{
    private int episodio, temporadas;
    private String status;

    public Serie(int episodio, int temporadas, String titulo, String genero, 
                 int duracao, int ano) {
        super(titulo, genero, duracao, ano);
        this.episodio = episodio;
        this.temporadas = temporadas;
        this.status = "Não iniciada";
    }
    // para buscar no banco de dados
    public Serie(int episodio, int temporadas, String titulo, String genero,
                 int id, int duracao, int ano, String imagem) {
        super(titulo, genero, id, duracao, ano, imagem);
        this.episodio = episodio;
        this.temporadas = temporadas;
        this.status = "Não iniciada";
    }

    public int getEpisodio() {
        return episodio;
    }

    public int getTemporadas() {
        return temporadas;
    }

    
  public void setStatus(String status){
      this.status  = status;
  }

    @Override
    public void mostrarInfomacoes() {
        System.out.println("Serie: " + getTitulo());
        System.out.println("Gênero :" + getGenero());
        System.out.println("Duração: " + getDuracao() + "minutos");
        System.out.println("Temporadas: " + temporadas);
        System.out.println("Episodios: "+ episodio);
        System.out.println("Status: " + status());
    }
    
    @Override
    public String status(){
        return status;
        
    }
    
}
