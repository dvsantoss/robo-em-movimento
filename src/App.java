import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        // inicialização
        final int TOTAL_LINHAS_SALA = 20;
        final int TOTAL_COLUNAS_SALA = 40;
        final int PASSO_ROBO = 1;

        // instaciando o objeto robo com os valores das constantes
        Robo R1 = new Robo(PASSO_ROBO, TOTAL_LINHAS_SALA, TOTAL_COLUNAS_SALA);
        Sala sala = new Sala(TOTAL_LINHAS_SALA, TOTAL_COLUNAS_SALA);
        
        Scanner scanner = new Scanner(System.in);


        int opcao = -1; // força a entrada no menu

        // laço do menu
        while (opcao != 0) {

            // desenha a matriz com o robo
            sala.desenhar(R1);
            System.out.println(R1.mostrarPosicaoAtual());

            // pede novo comando
            exibirMenu();
            opcao = scanner.nextInt(); // abre o scanner e espera um valor inteiro

            // executa

            switch (opcao) {
                case 1:
                    R1.andarFrente();
                    break;
                case 2:
                    R1.andarTras();
                    break;
                case 3:
                    R1.andarDireita();
                    break;
                case 4:
                    R1.andarEsquerda();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }
        System.out.println("Sistema desligado.");
        scanner.close(); // fecha o scanner
    }

    private static void exibirMenu() {
        System.out.println("\n--- CONTROLES DO ROBÔ ---");
        System.out.println("1 - Andar para Frente (Cima)");
        System.out.println("2 - Andar para Trás (Baixo)");
        System.out.println("3 - Andar para Direita");
        System.out.println("4 - Andar para Esquerda");
        System.out.println("0 - Sair do programa");
        System.out.print("Escolha seu movimento: ");
    }
}