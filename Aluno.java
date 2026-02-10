package atividade10_02;

import java.util.Scanner;

public class Aluno {
    private String nome;
    private double notas;

    public double getNotas() {
        return notas;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setNotas(double notas) {
        this.notas = notas;
    }

    public String getNome() {
        return nome;
    }

    public void mediaNotas() {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite sua primeira nota:");
        double nota1 = input.nextDouble();
        System.out.println("Digite sua segunda nota:");
        double nota2 = input.nextDouble();
        System.out.println("Digite sua terceira nota:");
        double nota3 = input.nextDouble();

        double mediaN = (nota1+nota2+nota3)/3;

        System.out.println("A média do aluno: "+nome+"\nDas 3 provas é: "+mediaN);
    }
}
