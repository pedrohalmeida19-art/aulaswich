package aula9;

import java.util.Scanner;

public class Estaçãodoano {

    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = ler.nextLine();

        System.out.print("Digite o número do mês (1 a 12): ");
        int mes = ler.nextInt();

        String estacao;
        String nomeMes = "";

        switch (mes) {

            case 1:
                nomeMes = "Janeiro";
                estacao = "Verão";
                break;

            case 2:
                nomeMes = "Fevereiro";
                estacao = "Verão";
                break;

            case 3:
                nomeMes = "Março";
                estacao = "Outono";
                break;

            case 4:
                nomeMes = "Abril";
                estacao = "Outono";
                break;

            case 5:
                nomeMes = "Maio";
                estacao = "Outono";
                break;

            case 6:
                nomeMes = "Junho";
                estacao = "Inverno";
                break;

            case 7:
                nomeMes = "Julho";
                estacao = "Inverno";
                break;

            case 8:
                nomeMes = "Agosto";
                estacao = "Inverno";
                break;

            case 9:
                nomeMes = "Setembro";
                estacao = "Primavera";
                break;

            case 10:
                nomeMes = "Outubro";
                estacao = "Primavera";
                break;

            case 11:
                nomeMes = "Novembro";
                estacao = "Primavera";
                break;

            case 12:
                nomeMes = "Dezembro";
                estacao = "Verão";
                break;

            default:
                estacao = "Mês inválido";
        }

        if (mes >= 1 && mes <= 12) {

            System.out.println("\nOlá, " + nome + "!");
            System.out.println("O mês de " + nomeMes +
                    " corresponde à estação: " + estacao + ".");

        } else {

            System.out.println("\nNúmero de mês inválido!");
        }

        
    }
}