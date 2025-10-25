public class Sala {

    // atributos
    private final int totalLinhas;
    private final int totalColunas;
    private char[][] grade; // essa matriz é o mapa

    // construtor
    public Sala(int totalLinhas, int totalColunas) {
        this.totalLinhas = totalLinhas;
        this.totalColunas = totalColunas;

        // criando os listes da matriz
        this.grade = new char[this.totalLinhas][this.totalColunas];
    }

    // metodos

    // desenha a matriz/sala com o robo em sua posiçao atual
    public void desenhar(Robo robo) {

        // preenchendo a matriz com pontos
        for (int i = 0; i < totalLinhas; i++) {
            for (int j = 0; j < totalColunas; j++) {
                grade[i][j] = '.';
            }
        }

        // colocando o robo na matriz
        int linhaDoRobo = robo.getLinha();
        int colunaDoRobo = robo.getColuna();

        // 1 = robo
        grade[linhaDoRobo][colunaDoRobo] = '1';

        // imprimindo a matriz na tela
        System.out.println("\n=== MAPA DA SALA ==="); // "\n" para pular linha
        for (int i = 0; i < totalLinhas; i++) {
            for (int j = 0; j < totalColunas; j++) {
                System.out.print(grade[i][j] + " "); // print para não pular linha
            }
            System.out.println(); // println pula para a próxima linha do mapa
        }
    }

}