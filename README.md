# Projeto Robô em Movimento

Este projeto demonstra conceitos fundamentais de Programação Orientada a Objetos em Java, incluindo encapsulamento, construtores, métodos, controle de acesso e interação entre objetos através de um simulador de robô em movimento.

## Estrutura do Projeto

```
robo-em-movimento/
├── src/                    # Código fonte Java
│   ├── App.java           # Classe principal com menu interativo
│   ├── Robo.java          # Classe que representa o robô
│   └── Sala.java          # Classe que representa o ambiente
├── bin/                    # Arquivos compilados (.class)
└── lib/                    # Bibliotecas externas
```

## Hierarquia de Classes

```
App (classe principal)
├── Robo (classe independente)
└── Sala (classe independente)
```

## Conceitos Demonstrados

- **Encapsulamento**: Atributos privados com métodos públicos para acesso controlado
- **Construtores**: Inicialização de objetos com parâmetros específicos
- **Métodos**: Comportamentos específicos para movimentação e visualização
- **Controle de Acesso**: Uso de modificadores `private`, `public` e `final`
- **Interação entre Objetos**: Robo e Sala trabalham em conjunto
- **Validação de Limites**: Controle de movimento dentro dos limites da sala
- **Interface de Usuário**: Menu interativo para controle do robô

## Como Executar

1. Compile os arquivos Java:
```bash
javac -d bin src/*.java
```

2. Execute a classe principal:
```bash
java -cp bin App
```

## Funcionalidades Implementadas

- **Movimentação do Robô**: 
  - Andar para frente (cima)
  - Andar para trás (baixo)
  - Andar para direita
  - Andar para esquerda
- **Visualização**: Mapa da sala com posição atual do robô
- **Controle de Limites**: Robô não pode sair dos limites da sala
- **Menu Interativo**: Interface de usuário para controle do robô
- **Exibição de Posição**: Mostra coordenadas atuais do robô

## Características Técnicas

- **Dimensões da Sala**: 20 linhas x 40 colunas (configurável)
- **Passo do Robô**: 1 posição por movimento (configurável)
- **Posição Inicial**: (0,0) - canto superior esquerdo
- **Representação Visual**: '.' para espaços vazios, '1' para o robô
