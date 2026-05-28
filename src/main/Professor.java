package main;

import java.util.Date;

// Classe Professor também herda de Usuario
public class Professor extends Usuario {

    // Atributo específico do professor
    private int cargaHoraria;

    public Professor(String nome, long matricula, Date dataNascimento, int cargaHoraria) {

        // Chama o construtor da classe pai
        super(nome, matricula, dataNascimento);

        // Guarda a carga horária
        this.cargaHoraria = cargaHoraria;
    }

    public void exibir() {

        // Mostra dados básicos
        super.exibir();

        // Mostra dado específico
        System.out.println("Carga Horaria: " + cargaHoraria);
    }
}