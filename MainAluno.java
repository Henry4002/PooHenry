package atividade10_02;

import java.util.Scanner;

public class MainAluno {
    static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        Scanner input = new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        String aluno1N = input.nextLine();
        aluno1.setNome(aluno1N);

        aluno1.mediaNotas();
    }
}
