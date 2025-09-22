package br.senai.sp.jandira.avaliatorio.model;

import java.util.Scanner;

public class AvaliatorioDoAluno {

    String nome;
    double nota1;
    double nota2;
    double nota3;
    double nota4;
    double mediaFinal;
    String situacao;

    public void obterDados() {

        Scanner leitor = new Scanner(System.in);

        System.out.println("Iniciando a avaliação!");
        System.out.println("*******************************");

        System.out.println("Primeiro, digite seu nome: ");
        nome = leitor.nextLine();

        System.out.println("Agora, digite a primeira nota: ");
        nota1 = leitor.nextDouble();

        System.out.println("Certo, agora digite a segunda nota: ");
        nota2 = leitor.nextDouble();

        System.out.println("Continuando, coloque a terceira nota: ");
        nota3 = leitor.nextDouble();

        System.out.println("Por fim, a quarta nota: ");
        nota4 = leitor.nextDouble();

        calcularMedia();
    }

    public void calcularMedia(){
        double media = nota1 + nota2 + nota3 + nota4;
        mediaFinal = media / 4;

        if (mediaFinal >= 5){
            situacao = "aprovação";
        } else if (mediaFinal < 3.0) {
            situacao = "reprovação";
        } else {
            situacao = "recuperação";
        }

    exibirResultados();

    }

    public void exibirResultados(){
        String mediaDecimal = String.format("%.2f", mediaFinal);
        System.out.println("*******************************");
        System.out.println("Nome do aluno(a): " + nome);
        System.out.println("Primeira nota: " + nota1);
        System.out.println("Segunda nota: " + nota2);
        System.out.println("Terceira nota: " + nota3);
        System.out.println("Quarta nota: " + nota4);
        System.out.println("*******************************");
        System.out.println("Média do aluno(a): " + mediaDecimal);
        System.out.println("O(a) aluno(a) " + nome + " está em " + situacao + "(a)");

    }
}


