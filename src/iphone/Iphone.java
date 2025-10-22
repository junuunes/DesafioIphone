package iphone;

import navegador.NavegadorNaInternet;
import reprodutorM.ReprodutorMusical;
import telefone.AparelhoTelefonico;

public class Iphone implements AparelhoTelefonico, ReprodutorMusical, NavegadorNaInternet {
    public void ligar() {
        System.out.println("LIGANDO NO IPHONE!");
    }
    public void atender(){
        System.out.println("ATENDENDO NO IPHONE!");
    }

    public void iniciarCorreioVoz() {
        System.out.println("INICIANDO CORREIO DE VOZ NO IPHONE...");
    }

    public void tocar() {
        System.out.println("TOCANDO MÚSICA NO IPHONE!");
    }

    public void pausar(){
        System.out.println("PAUSANDO MÚSICA NO IPHONE!");
    }

    public void selecionarMusica(){
        System.out.println("SELECIONANDO MÚSICA NO IPHONE!");
    }
    public void exibirPagina() {
        System.out.println("EXIBINDO PÁGINA NO IPHONE...");
    }

    public void adicionarNovaAba() {
        System.out.println("ADICIONANDO NOVA ABA NO IPHONE!");
    }

    public void atualizarPagina() {
        System.out.println("ATUALIZANDO PÁGINA NO IPHONE...");
    }

}
