package br.com.douglas.desafioAluraJava007.main;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		MensagemBoasVindas("Praticando Java: laços for e while");
		MenuDeOpcoes();
		
	}

	public static void MensagemBoasVindas(String titulo) {
		try {
			LimparTerminal();
		} catch (IOException | InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println(
			      "╭━━━╮╱╱╱╱╱╱╱╱╱╱╱╱╱╭╮╱╱╱╱╱╭╮╱╱╱╱╱╱╱╱╱╱╱╭╮╱╱╱╭━━━┳╮╱╱╱╱╱╱╱╱╭╮\n"
				+ "┃╭━╮┃╱╱╱╱╱╱╱╱╱╱╱╱╱┃┃╱╱╱╱╱┃┃╱╱╱╱╱╱╱╱╱╱╱┃┃╱╱╱┃╭━╮┃┃╱╱╱╱╱╱╱╱┃┃\n"
				+ "┃┃╱╰╋╮╭┳━┳━━┳━━╮╭━╯┣━━╮╱╱┃┣━━┳╮╭┳━━╮╭━╯┣━━╮┃┃╱┃┃┃╭╮╭┳━┳━━┫┃\n"
				+ "┃┃╱╭┫┃┃┃╭┫━━┫╭╮┃┃╭╮┃┃━┫╭╮┃┃╭╮┃╰╯┃╭╮┃┃╭╮┃╭╮┃┃╰━╯┃┃┃┃┃┃╭┫╭╮┣╯\n"
				+ "┃╰━╯┃╰╯┃┃┣━━┃╰╯┃┃╰╯┃┃━┫┃╰╯┃╭╮┣╮╭┫╭╮┃┃╰╯┃╭╮┃┃╭━╮┃╰┫╰╯┃┃┃╭╮┣╮\n"
				+ "╰━━━┻━━┻╯╰━━┻━━╯╰━━┻━━╯╰━━┻╯╰╯╰╯╰╯╰╯╰━━┻╯╰╯╰╯╱╰┻━┻━━┻╯╰╯╰┻╯");
		System.out.println("\n" + titulo);
		
	}
	
	public static void LimparTerminal() throws IOException, InterruptedException{
		new ProcessBuilder("clear").inheritIO().start().waitFor();
	}
	
	public static void VoltarAoMenu() {
		
		Scanner leitura = new Scanner(System.in);
		System.out.print("\nDigite uma tecla para voltar ao menu...");
		leitura.nextLine();
		main(new String[] {});
	}

	public static void MenuDeOpcoes() {
		
		int exercicio = 0;

		do {
			System.out.println("\nSelecione um exercico abaixo:\n");

			System.out.println("1.  Contagem de Degraus");
			System.out.println("2.  Soma de Números");
			System.out.println("3.  Soma dos Números Pares");
			System.out.println("4.  Calculadora de Fatorial");
			System.out.println("5.  Encontre o Maior Número");
			System.out.println("6.  Monitorando Tentativa de Senhas");
			System.out.println("7.  Pedindo Um Nome Válido");
			System.out.println("8.  Contando Números Positivos e Negativos");
			System.out.println("9.  Pulando números que terminam em 5");
			System.out.println("10. Sistema de controle de acesso a convidados");
			
			
			System.out.println("\n0.  Encerrar o Programa");
			
			System.out.print("\nOpção Desejada: ");
			Scanner leitura = new Scanner(System.in);
			exercicio = leitura.nextInt();

			switch (exercicio) {
			case 0:
				break;
			case 1:
				ContagemDeDegrau();
				break;
			case 2:
				SomaDeNumeros();
				break;
			case 3:
				SomaDosNumerosPares();
				break;
			case 4:
				CalculadoraDeFatorial();
				break;
			case 5:
				EncontreMaiorNumero();
				break;
			case 6:
				MonitorandoTentativaDeSenhas();
				break;
			case 7:
				PedindoUmNomeValido();
				break;
			case 8:
				ContandoNumerosPositivosENegativos();
				break;
			case 9:
				PulandoNumerosQueTerminaComCinco();
				break;
			case 10:
				SistemaDeControleDeAcessoAConvidados();
				break;
			default:
				System.out.println("Opção invalida tente novamente!");
				try {
					Thread.sleep(2000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		} while (exercicio < 0 || exercicio > 10);
	}
	
	
	
	// Contagem de Degrau
	public static void ContagemDeDegrau() {
		
		MensagemBoasVindas("EXERCICIO: Contagem de Degrau");
		
		Scanner leitura = new Scanner(System.in);
		System.out.print("\nDigite a qunatidade de degraus: ");
		int quantidadeDegraus = leitura.nextInt();

		for (int i = 1; i <= quantidadeDegraus; i++) {
			System.out.println("Subindo o degrau " + i);
		}

		System.out.println("\nVocê chegou ao topo!");
		
		VoltarAoMenu();
		
	}

	// Soma de Números
	public static void SomaDeNumeros() {
		
		MensagemBoasVindas("EXERCICIO: Soma de Números");
		
		int[] valores = { 0, 0, 0, 0, 0 };
		
		Scanner leitura = new Scanner(System.in);
		System.out.println("\nDigite 5 valores inteiros");
		System.out.println("Digite o primeiro valor: ");
		valores[0] = leitura.nextInt();
		System.out.println("Digite o segundo valor: ");
		valores[1] = leitura.nextInt();
		System.out.println("Digite o terceiro valor: ");
		valores[2] = leitura.nextInt();
		System.out.println("Digite o quarto valor: ");
		valores[3] = leitura.nextInt();
		System.out.println("Digite o quinto valor: ");
		valores[4] = leitura.nextInt();

		int valorTotal = 0;
		for (int valor : valores) {
			valorTotal += valor;
		}

		System.out.println("\nA soma total das receitas é: " + valorTotal);

		VoltarAoMenu();
		
	}

	// Soma dos Números Pares
	public static void SomaDosNumerosPares() {
		
		MensagemBoasVindas("EXERCICIO: Soma dos Números Pares");
		
		int soma = 0;
		
		Scanner leitura = new Scanner(System.in);
		
		System.out.print("\nDigite um número inteiro inicial: ");
		int inicio = leitura.nextInt();
		System.out.print("\nDigite um número inteiro final: ");
		int fim = leitura.nextInt();
		
		for (int i = inicio ; i <= fim; i++ ) {
			if (i % 2 == 0) {
				soma += i;
			}
		}
		System.out.println("\nA soma dos números pares de "+inicio+" a "+fim+" é: " + soma);
		
		VoltarAoMenu();
		
	}

	// Calculadora de Fatorial
	public static void CalculadoraDeFatorial() {
		
		MensagemBoasVindas("EXERCICIO: Calculadora de Fatorial");
		
		Scanner leitura = new Scanner(System.in);
		
		System.out.print("\nDigite o número que deseja calcular o fatorial: ");
		int numero = leitura.nextInt();
		
		int fatorial = 1;
		for (int i = 2; i <= numero; i++) {
			fatorial = fatorial * i;
		}
		System.out.println("\nO fatorial de " + numero + " é: " + fatorial);
		
		VoltarAoMenu();
		
	}

	// Encontre o Maior Número
	public static void EncontreMaiorNumero() {
		
		MensagemBoasVindas("EXERCICIO: Encontre o Maior Número");
		
		Scanner leitura = new Scanner(System.in);
		
		System.out.print("\nDigite os números separados por espaço: ");
		String valoresDigitados = leitura.next();
		
		String[] numerosStr = valoresDigitados.split(" ");
		int maior = Integer.MIN_VALUE;

		for (String numStr : numerosStr) {
			int num = Integer.parseInt(numStr);
			if (num > maior) {
				maior = num;
			}
		}

		System.out.println("\nO maior número é: " + maior);
		
		VoltarAoMenu();
		
	}
	
	// Monitorando Tentativa de Senhas
	public static void MonitorandoTentativaDeSenhas() {
		
		MensagemBoasVindas("EXERCICIO: Monitorando Tentativa de Senhas");
		
		String senhaCorreta = "1234";
		int quantidadeTentativas = 3;
		
		
		for ( int tentativas = 1 ; tentativas <= quantidadeTentativas ; tentativas++ ) {
			int tentativasRestante = quantidadeTentativas - tentativas;
			
			System.out.print("Tentativa " + tentativas +"/" + quantidadeTentativas + " Digite a senha: ");
			
			Scanner leitura = new Scanner(System.in);
			
			String senha = leitura.next();
			
			if( senhaCorreta.equals(senha) ) {
				System.out.println("Senha correta! Acesso concedido!");
				break;
			} else if ( tentativasRestante > 0) {
				System.out.println("Senha incorreta. você tem " + tentativasRestante + " tentativas restantes.");
			} else {
				System.out.println("Conta bloqueada temporariamente.");
				break;
			}
		}
		
		VoltarAoMenu();
		
	}
	
	// Pedindo Um Nome Válido
	public static void PedindoUmNomeValido() {
		
		MensagemBoasVindas("EXERCICIO: Pedindo Um Nome Válido");
		
		String tentativa;
		
		do {
			
			System.out.print("Digite um nome: ");
			Scanner leitura = new Scanner(System.in);
			tentativa = leitura.next();
			
			if( tentativa.length()<3 ) {
				System.out.println("\nNome inválido. Digite novamente.");
			}
		} while (tentativa.length()<3); 
		
		System.out.println("Nome \"" + tentativa + "\" cadastrado com sucesso!");
		
		VoltarAoMenu();
		
	}
	
	// Contando Números Positivos e Negativos
	public static void ContandoNumerosPositivosENegativos() {
		
		MensagemBoasVindas("EXERCICIO: Contando Números Positivos e Negativos");
		
		String tentativa;
		
		Scanner leitura = new Scanner(System.in);
		
		double numerosPositivos = 0;
		double numerosNegativos = 0;
		
		do {
			
			System.out.print("\nDigite um numero (ou 'fim' para encerrar) :");
			tentativa = leitura.next();
			
			try {
				double numero = Double.parseDouble(tentativa);
				if(numero>0) {
					numerosPositivos += numero;
				} else {
					numerosNegativos += numero;
				}
			
			} catch (NumberFormatException e) {
				
			}
			
		} while (!tentativa.equals("fim"));
		
		System.out.print("\nSoma dos numeros positivos: " + numerosPositivos);
		System.out.print("\nSoma dos numeros negativos: " + numerosNegativos);
		
		VoltarAoMenu();
		
	}
	
	// Pulando números que terminam em 5
	public static void PulandoNumerosQueTerminaComCinco() {
		
		MensagemBoasVindas("EXERCICIO: Pulando números que terminam em 5");
		
		Scanner leitura = new Scanner(System.in);
		
		System.out.print("Digite até que número inteiro deseja contar: ");
		int numero = leitura.nextInt();
		
		for( int i=1 ; i <= numero ; i++ ) {
			if( i % 10 != 5 ) {
				System.out.print(i + " ");
			}
		}
		
		VoltarAoMenu();
		
	}
	
	// Sistema de controle de acesso a convidados
	public static void SistemaDeControleDeAcessoAConvidados() {
		
		MensagemBoasVindas("EXERCICIO: Sistema de controle de acesso a convidados");
		
		List<String> listaNomes = new ArrayList<>();
		
		String opcaoDesejada = "";
		
		Scanner leitura = new Scanner(System.in);
		
		do {
			System.out.println("\nDigite o nome do convidado (ou 'ver' para visualizar a lista, 'sair' para terminar): "); ;
			opcaoDesejada = leitura.next();
			if( opcaoDesejada.equals("ver") ) {
				System.out.println("\n" + listaNomes);
			} else {
				listaNomes.add(opcaoDesejada);
			}
		} while ( !opcaoDesejada.equals("sair") );
		
		VoltarAoMenu();
		
	}
	
	
}
