/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Pessoa;
import View.JanelaCadastro;

/**
 *
 * @author Murilo
 */
public class ControleCadastro {
    private JanelaCadastro tela2;

    public ControleCadastro(JanelaCadastro tela2) {
        this.tela2 = tela2;
    }
    
    public void SalvarUsuario(){
        String nome = tela2.getTxtNome().getText();
        String nome_usuario = tela2.getTxtUsuario().getText();
        String senha = tela2.getTxtSenha().getText();
        Pessoa usuario = new Pessoa(nome,nome_usuario,senha);
    }
    
}
