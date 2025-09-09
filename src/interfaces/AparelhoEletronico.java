package interfaces;

public interface AparelhoEletronico extends ReprodutorMusical, NavegadorInternet {

	public void ligar(String numero);

	public void atender();

	public void iniciarCorreioVoz();

}
