package Jogo;

public class Tabela {
    int linha;
    int coluna;

    Tabela(int linha, int coluna) {
        this.linha = linha;
        this.coluna = coluna;
    }

    public void desenharTabela(Player[] players, Enemy[] enemies) {
        for (int linha = 0; linha < this.linha; linha++) {
            for (int coluna = 0; coluna < this.coluna; coluna++) {

                String icon = " . ";

                for (Player p : players) {
                    if (linha == p.linha && coluna == p.coluna) {
                        icon = p.desenho;
                        break;
                    }
                }

                for (Enemy e : enemies) {
                    if (linha == e.linha && coluna == e.coluna) {
                        icon = e.desenho;
                        break;
                    }
                }
                System.out.print("[ " + icon + " ]");
            }
            System.out.println();
        }
    }
}


