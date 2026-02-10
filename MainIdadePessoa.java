package atividade10_02;

public class MainIdadePessoa {
    public static void main(String[] args) {
        IdadePessoa pessoa1 = new IdadePessoa("Henry",17);

        System.out.println("Nome: "+pessoa1.getNome());
        System.out.println("Idade: "+pessoa1.getIdade());
        pessoa1.verificarIdade();

        pessoa1.setIdade(19);

        System.out.println("Nome: "+pessoa1.getNome());
        System.out.println("Idade: "+pessoa1.getIdade());
        pessoa1.verificarIdade();




    }
}
