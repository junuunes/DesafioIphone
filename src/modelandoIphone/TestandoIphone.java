package modelandoIphone;

import iphone.Iphone;
import navegador.NavegadorNaInternet;
import reprodutorM.ReprodutorMusical;
import telefone.AparelhoTelefonico;

public class TestandoIphone {
    public static void main(String[] args) {
        Iphone iphone = new Iphone();

        AparelhoTelefonico aparelhoTelefonico = iphone;
        ReprodutorMusical reprodutorMusical = iphone;
        NavegadorNaInternet navegadorNaInternet = iphone;


        aparelhoTelefonico.ligar();
        aparelhoTelefonico.atender();
        aparelhoTelefonico.iniciarCorreioVoz();

        reprodutorMusical.tocar();
        reprodutorMusical.pausar();
        reprodutorMusical.selecionarMusica();

        navegadorNaInternet.exibirPagina();
        navegadorNaInternet.adicionarNovaAba();
        navegadorNaInternet.atualizarPagina();

    }

}
