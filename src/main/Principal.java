package main;

import java.util.Scanner;
import java.util.Date;

public class Principal {

    public static void main(String[] args) {

        // Scanner serve para ler o que o usuário digita no teclado
        Scanner sc = new Scanner(System.in);

        // Vetor (lista simples) para guardar até 5 usuários
        Usuario[] usuarios = new Usuario[5];

        // Essa variável guarda quantos usuários já foram cadastrados
        int qtd = 0;

        // Essa variável guarda a opção do menu
        int op = 0;

        // DO WHILE  repete o menu até o usuário escolher sair (5)
        do {

            // Mostra o menu na tela
            System.out.println("\nInforme uma opção:");
            System.out.println("1 - Cadastrar Usuario");
            System.out.println("2 - Editar Usuario");
            System.out.println("3 - Listar Usuario");
            System.out.println("4 - Remover Usuario");
            System.out.println("5 - Sair");

            // Lê o número digitado
            op = sc.nextInt();
            
            // OPÇÃO 1 CADASTRAR USUÁRIO
            
            if (op == 1) {

                // Verifica se ainda tem espaço no vetor
                if (qtd < 5) {

                    // Pergunta se é aluno ou professor
                    System.out.println("Digite 1 para Aluno ou 2 para Professor:");
                    int tipo = sc.nextInt();

                    // Lê o nome
                    System.out.println("Nome:");
                    String nome = sc.next();

                    // Lê a matrícula
                    System.out.println("Matricula:");
                    long mat = sc.nextLong();

                    // Lê o ano de nascimento
                    System.out.println("Ano de nascimento:");
                    int ano = sc.nextInt();

                    // Cria uma data simples
                    // (Java usa ano começando de 1900)
                    @SuppressWarnings("deprecation")
					Date data = new Date(ano - 1900, 0, 1);

                    // Se for aluno
                    if (tipo == 1) {

                        // Lê o CRE
                        System.out.println("CRE:");
                        double cre = sc.nextDouble();

                        // Cria um objeto Aluno e guarda no vetor
                        usuarios[qtd] = new Aluno(nome, mat, data, cre);
                    }

                    // Se for professor
                    if (tipo == 2) {

                        // Lê a carga horária
                        System.out.println("Carga Horaria:");
                        int ch = sc.nextInt();

                        // Cria um objeto Professor
                        usuarios[qtd] = new Professor(nome, mat, data, ch);
                    }

                    // Aumenta a quantidade de usuários cadastrados
                    qtd++;
                }
            }
            
            // OPÇÃO 2  EDITAR
            
            if (op == 2) {

                // Pede a matrícula do usuário
                System.out.println("Digite a matricula:");
                long mat = sc.nextLong();

                // Percorre o vetor
                for (int i = 0; i < qtd; i++) {

                    // Verifica se encontrou o usuário
                    if (usuarios[i] != null && usuarios[i].getMatricula() == mat) {

                        // Pede novo nome
                        System.out.println("Novo nome:");
                        String novoNome = sc.next();

                        // Atualiza o nome
                        usuarios[i].setNome(novoNome);
                    }
                }
            }
            
            // OPÇÃO 3  LISTAR
            
            if (op == 3) {

                // Percorre todos os usuários
                for (int i = 0; i < qtd; i++) {

                    // Verifica se não é vazio
                    if (usuarios[i] != null) {

                        // Mostra os dados
                        usuarios[i].exibir();

                        System.out.println("-------------------");
                    }
                }
            }

            // OPÇÃO 4  REMOVER
            
            if (op == 4) {

                // Pede a matrícula
                System.out.println("Digite a matricula:");
                long mat = sc.nextLong();

                for (int i = 0; i < qtd; i++) {

                    // Se encontrar
                    if (usuarios[i] != null && usuarios[i].getMatricula() == mat) {

                        // Remove colocando null
                        usuarios[i] = null;

                        System.out.println("Usuario removido");
                    }
                }
            }

        } while (op != 5);

        // Mensagem final
        System.out.println("Programa encerrado.");

        // Fecha o scanner
        sc.close();
    }
}