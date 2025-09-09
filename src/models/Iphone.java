package models;

import interfaces.AparelhoEletronico;

public class Iphone implements AparelhoEletronico {

	@Override
	public void tocar() {
		System.out.println("Tocando música no reprodutor musical");

	}

	@Override
	public void pausar() {
		System.out.println("Pausando música no reprodutor musical");

	}

	@Override
	public void selecionarMusica(String musica) {
		System.out.println("Música selecionada " + musica + " no reprodutor musical");

	}

	@Override
	public void exibirPagina(String url) {
		System.out.println("Abrindo página " + url + " no navegador");

	}

	@Override
	public void adicionarNovaAba() {
		System.out.println("Adicionando nova aba no navegador");

	}

	@Override
	public void atualizarPagina() {
		System.out.println("Atualizando página do navegador");

	}

	@Override
	public void ligar(String numero) {
		System.out.println("Ligando para o número " + numero);

	}

	@Override
	public void atender() {
		System.out.println("Ligação atendida");

	}

	@Override
	public void iniciarCorreioVoz() {
		System.out.println("Iniciando correio de voz...");

	}

}
