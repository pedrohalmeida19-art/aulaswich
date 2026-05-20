package aula9;

import java.util.Scanner;

public class zodiaco {
	
	
	    public static void main(String[] args) {

	        Scanner ler = new Scanner(System.in);

	        System.out.print("Digite o dia: ");
	        int dia = ler.nextInt();

	        System.out.print("Digite o mês: ");
	        int mes = ler.nextInt();

	        String signo = "";

	        switch (mes) {

	            case 1:
	                if (dia >= 1 && dia <= 19) {
	                    signo = "Capricórnio";
	                } else if (dia >= 20 && dia <= 31) {
	                    signo = "Aquário";
	                }
	                break;

	            case 2:
	                if (dia >= 1 && dia <= 18) {
	                    signo = "Aquário";
	                } else if (dia >= 19 && dia <= 29) {
	                    signo = "Peixes";
	                }
	                break;

	            case 3:
	                if (dia >= 1 && dia <= 20) {
	                    signo = "Peixes";
	                } else if (dia >= 21 && dia <= 31) {
	                    signo = "Áries";
	                }
	                break;

	            case 4:
	                if (dia >= 1 && dia <= 19) {
	                    signo = "Áries";
	                } else if (dia >= 20 && dia <= 30) {
	                    signo = "Touro";
	                }
	                break;

	            case 5:
	                if (dia >= 1 && dia <= 20) {
	                    signo = "Touro";
	                } else if (dia >= 21 && dia <= 31) {
	                    signo = "Gêmeos";
	                }
	                break;

	            case 6:
	                if (dia >= 1 && dia <= 20) {
	                    signo = "Gêmeos";
	                } else if (dia >= 21 && dia <= 30) {
	                    signo = "Câncer";
	                }
	                break;

	            case 7:
	                if (dia >= 1 && dia <= 22) {
	                    signo = "Câncer";
	                } else if (dia >= 23 && dia <= 31) {
	                    signo = "Leão";
	                }
	                break;

	            case 8:
	                if (dia >= 1 && dia <= 22) {
	                    signo = "Leão";
	                } else if (dia >= 23 && dia <= 31) {
	                    signo = "Virgem";
	                }
	                break;

	            case 9:
	                if (dia >= 1 && dia <= 22) {
	                    signo = "Virgem";
	                } else if (dia >= 23 && dia <= 30) {
	                    signo = "Libra";
	                }
	                break;

	            case 10:
	                if (dia >= 1 && dia <= 22) {
	                    signo = "Libra";
	                } else if (dia >= 23 && dia <= 31) {
	                    signo = "Escorpião";
	                }
	                break;

	            case 11:
	                if (dia >= 1 && dia <= 21) {
	                    signo = "Escorpião";
	                } else if (dia >= 22 && dia <= 30) {
	                    signo = "Sagitário";
	                }
	                break;

	            case 12:
	                if (dia >= 1 && dia <= 21) {
	                    signo = "Sagitário";
	                } else if (dia >= 22 && dia <= 31) {
	                    signo = "Capricórnio";
	                }
	                break;

	            default:
	                signo = "Mês inválido";
	        }

	        if (signo.equals("")) {
	            System.out.println("Data inválida!");
	        } else {
	            System.out.println("Seu signo é: " + signo);
	        }

	        
	    }
	}


