package app;

import models.Iphone;

public class App {

	public static void main(String[] args) {
		Iphone iphone = new Iphone();

		// Aparelho eletrônico
		iphone.ligar("85912345678");
		iphone.atender();
		iphone.iniciarCorreioVoz();

		// Reprodutor musical
		System.out.println();
		iphone.selecionarMusica("Hino do Brasil");
		iphone.tocar();
		iphone.pausar();

		// Navegador internet
		System.out.println();
		iphone.exibirPagina("www.google.com");
		iphone.atualizarPagina();
		iphone.adicionarNovaAba();

	}

}
