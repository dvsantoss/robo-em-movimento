public class Robo {
    private int linha; // posição atual do robô (coordenadas)
    private int coluna; //posição atual do robô (coordenadas)
    private int passo; // quantos em quantos pontos o robô se locomove a cada vez
    private final int MAX_LINHAS;
    private final int MAX_COLUNAS;

    // construtor
    public Robo(int passo, int MAX_LINHAS, int MAX_COLUNAS) {
        this.linha = 0;
        this.coluna = 0;
        this.passo = passo;
        this.MAX_LINHAS = MAX_LINHAS;
        this.MAX_COLUNAS = MAX_COLUNAS;
    }

    // metodos de movimentaçao do robo
    public String mostrarPosicaoAtual() {
        return ("Posição atual do robô: linha: (" + this.linha + ", coluna: " + this.coluna + ")");
    }

    public void andarFrente() {
        
        int proximaLinha = this.linha - this.passo;

        if(proximaLinha < 0) {
            this.linha = 0;
        }else {
            this.linha = proximaLinha;
        }
    }

    public void andarTras() {
        int proximaLinha = this.linha + this.passo;
        int limiteLinha = this.MAX_LINHAS - 1;

        if(proximaLinha > limiteLinha) {
            this.linha = limiteLinha;
        }else {
            this.linha = proximaLinha;
        }
    }

    public void andarDireita() {
        int proximaColuna = this.coluna + this.passo;
        int limiteColuna = this.MAX_COLUNAS - 1;

        if(proximaColuna > limiteColuna) {
            this.coluna = limiteColuna;
        }else {
            this.coluna = proximaColuna;
        }
    }

    public void andarEsquerda() {
        int proximaColuna = this.coluna - this.passo;

        if(proximaColuna < 0) {
            this.coluna = 0;
        }else {
            this.coluna = proximaColuna;
        }
    }

    // getters e setters
    
    public int getLinha() {
        return linha;
    }

    public int getColuna() {
        return coluna;
    }

/*
    public void setColuna(int coluna) {
        this.coluna = coluna;
    }
    
    não faz sentido pois o robô não deve ter sua posição alterada diretamente
    
    public void setLinha(int linha) {
        this.linha = linha;
    }
 */
    
    public int getPasso() {
        return passo;
    }

    public void setPasso(int passo) {
        this.passo = passo;
    }

}
