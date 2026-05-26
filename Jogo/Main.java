package Jogo;

public class Main {

    public static void main(String[] args) {

        Player p1 = new Player(2, 2, "💗");
        Player p2 = new Player(1, 1, "💗");
        Player p3 = new Player(0, 0, "💗");

        Enemy ene = new Enemy("😡", 0, 2);

        Player[] listaJogadores = {p1, p2, p3};
        Enemy[] listaEnemies = {ene};

        Tabela t = new Tabela(3, 3);

        t.desenharTabela(listaJogadores, listaEnemies);
    }
}

