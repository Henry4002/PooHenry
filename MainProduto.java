package atividade10_02;
import java.util.Scanner;

public class MainProduto {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        Produto p1 = new Produto("RTX 4060", 2200);

        System.out.println("Nome: "+p1.getNome());
        System.out.println("Preço: "+p1.getPreco());

        System.out.print("Insira o valor de desconto: ");
            double perc = teclado.nextDouble();
            if(p1.aplicarDesconto(perc)){
                System.out.println("Novo preço do produto: "+p1.getPreco());
            }
            else{
                System.out.println("Insira um valor válido.");
            }
    }
}
