package aula9;

import java.util.Scanner;



	public class calculadorainteligente {

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        double num1, num2, resultado = 0;
	        int opcao;

	        System.out.println("=== CALCULADORA INTELIGENTE ===");

	        
	        System.out.print("Digite o primeiro valor: ");
	        num1 = scanner.nextDouble();

	        System.out.print("Digite o segundo valor: ");
	        num2 = scanner.nextDouble();

	      
	        System.out.println("\nEscolha a operação:");
	        System.out.println("1 - Soma (+)");
	        System.out.println("2 - Subtração (-)");
	        System.out.println("3 - Multiplicação (*)");
	        System.out.println("4 - Divisão (/)");

	        System.out.print("Opção: ");
	        opcao = scanner.nextInt();

	       
	        switch (opcao) {
	            case 1:
	                resultado = num1 + num2;
	                System.out.println("Resultado: " + resultado);
	                break;

	            case 2:
	                resultado = num1 - num2;
	                System.out.println("Resultado: " + resultado);
	                break;

	            case 3:
	                resultado = num1 * num2;
	                System.out.println("Resultado: " + resultado);
	                break;

	            case 4:
	                if (num2 != 0) {
	                    resultado = num1 / num2;
	                    System.out.println("Resultado: " + resultado);
	                } else {
	                    System.out.println("Erro: divisão por zero!");
	                }
	                break;

	            default:
	                System.out.println("Opção inválida!");
	        }

	        scanner.close();
	    }
	}