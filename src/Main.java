//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    Musica minhaMusica = new Musica();
    minhaMusica.artista = "Bohemian Rhapsody";
    minhaMusica.titulo = "Queen";
    minhaMusica.duracaoEmSegundos = 355;

    System.out.println("Tocando agora: " + minhaMusica.titulo);
    System.out.println("Artista: " + minhaMusica.artista);

    Carro meuCarro = new Carro();
    meuCarro.marca = "Ford";
    meuCarro.modelo = "Mustang";
    meuCarro.ano = 1969;


    }
}