package main;

import java.util.Date;

// Essa é a classe base (ou seja, é a classe "pai")
// Aluno e Professor vão usar ela como base
public class Usuario {

    // Atributos privados (só podem ser acessados pelos métodos)
    private String nome;          // guarda o nome da pessoa
    private long matricula;       // guarda a matrícula (número grande)
    private Date dataNascimento;  // guarda a data de nascimento

    // Construtor → usado quando criamos um usuário novo
    public Usuario(String nome, long matricula, Date dataNascimento) {
        // Aqui estamos pegando os valores que vieram da Main
        // e guardando dentro do objeto
        this.nome = nome;
        this.matricula = matricula;
        this.dataNascimento = dataNascimento;
    }

    // Método para pegar o nome
    public String getNome() {
        return nome;
    }

    // Método para alterar o nome
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Método para pegar a matrícula
    public long getMatricula() {
        return matricula;
    }

    // Método para mostrar os dados do usuário
    public void exibir() {
        System.out.println("Nome: " + nome);
        System.out.println("Matricula: " + matricula);
        System.out.println("Data de Nascimento: " + dataNascimento);
    }
}