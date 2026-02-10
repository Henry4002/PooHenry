package atividade10_02;

import java.util.Scanner;
import java.util.Set;

public class MainLivro {
    static void main(String[] args) {
        Livro l1 = new Livro();
        Scanner input = new Scanner(System.in);
        System.out.println("Digite o nome do livro: ");
        String nome = input.nextLine();

        System.out.println("Digite o nome do autor: ");
        String autor = input.nextLine();

        l1.setAutor(autor);
        l1.setTitulo(nome);

        l1.exibirDetalhes();

    }
}
