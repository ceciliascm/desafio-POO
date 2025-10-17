package desafio1_gft;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Main {
	 public static void main(String[] args) {
		 
		 	 Scanner scanner = new Scanner(System.in);
		 	 ArrayList<Imovel> imoveis = new ArrayList<>();
		 	 ArrayList<Imovel> imoveisAlugados = new ArrayList<>();
		 	
		 	 Proprietario p = new Proprietario("João Silva", "11989898989", "44444444");
		 	 Casa c = new Casa("Rua das flores", 233, false, 2200, p);
		     Apartamento ap = new Apartamento("Rua Constantino", 387, true, 1200, p, 1200);
		     imoveis.add(c);
		     imoveis.add(ap);
		     c.setProprietario(p);
		     ap.setProprietario(p);
		 	
		 	
		 	 int opcao;

		 	 do {
		            System.out.println("\n--- Sistema de Imóveis ---");
		            System.out.println("1 - Cadastrar Casa");
		            System.out.println("2 - Cadastrar Apartamento");
		            System.out.println("3 - Deletar imóvel");
		            System.out.println("4 - Alugar imóvel");
		            System.out.println("5 - Disponibilizar imóvel");
		            System.out.println("6 - Calcular aluguel de um imóvel");
		            System.out.println("7 - Listar imóveis");
		            System.out.println("0 - Sair");
		            System.out.print("Escolha uma opção: ");
		            opcao = scanner.nextInt();
		            scanner.nextLine(); // Consumir o enter

		            switch (opcao) {
		                case 1 -> { // Cadastrar Casa
		                    System.out.print("Endereço da casa: ");
		                    String endereco = scanner.nextLine();
		                    System.out.print("Número da casa: ");
		                    int numero = scanner.nextInt();
		                    System.out.print("Valor do aluguel: ");
		                    int aluguel = scanner.nextInt();
		                    scanner.nextLine(); // consumir enter
		                    System.out.print("Nome do proprietário: ");
		                    String nome = scanner.nextLine();
		                    System.out.print("Telefone do proprietário: ");
		                    String telefone = scanner.nextLine();
		                    System.out.print("CPF do proprietário: ");
		                    String cpf = scanner.nextLine();

		                    Proprietario p1 = new Proprietario(nome, telefone, cpf);
		                    imoveis.add(new Casa(endereco, numero, false, aluguel, p));
		                    System.out.println("Casa cadastrada com sucesso!");
		                }

		                case 2 -> { // Cadastrar Apartamento
		                    System.out.print("Endereço do apartamento: ");
		                    String endereco = scanner.nextLine();
		                    System.out.print("Número do apartamento: ");
		                    int numero = scanner.nextInt();
		                    System.out.print("Valor do aluguel: ");
		                    int aluguel = scanner.nextInt();
		                    System.out.print("Valor do condomínio: ");
		                    int condominio = scanner.nextInt();
		                    scanner.nextLine(); // consumir enter
		                    System.out.print("Nome do proprietário: ");
		                    String nome = scanner.nextLine();
		                    System.out.print("Telefone do proprietário: ");
		                    String telefone = scanner.nextLine();
		                    System.out.print("CPF do proprietário: ");
		                    String cpf = scanner.nextLine();

		                    Proprietario p1 = new Proprietario(nome, telefone, cpf);
		                    imoveis.add(new Apartamento(endereco, numero, false, aluguel, p, condominio));
		                    System.out.println("Apartamento cadastrado com sucesso!");
		                }

		                case 3 -> { // Deletar imóvel
		                    if (imoveis.isEmpty()) {
		                        System.out.println("Nenhum imóvel cadastrado.");
		                        break;
		                    }
		                    System.out.print("Digite o índice do imóvel a deletar (0 a " + (imoveis.size() - 1) + "): ");
		                    int idx = scanner.nextInt();
		                    scanner.nextLine();
		                    if (idx >= 0 && idx < imoveis.size()) {
		                        imoveis.remove(idx);
		                        System.out.println("Imóvel deletado com sucesso!");
		                    } else {
		                        System.out.println("Índice inválido!");
		                    }
		                }

		                case 4 -> { // Alugar imóvel
		                    System.out.print("Digite o índice do imóvel para alugar: ");
		                    int idx = scanner.nextInt();
		                    scanner.nextLine();
		                    if (idx >= 0 && idx < imoveis.size()) {
		                        imoveis.get(idx).alugar();
		                        System.out.println("Imóvel alugado!");
		                    } else {
		                        System.out.println("Índice inválido!");
		                    }
		                }

		                case 5 -> { // Disponibilizar imóvel
		                    System.out.print("Digite o índice do imóvel para disponibilizar: ");
		                    int idx = scanner.nextInt();
		                    scanner.nextLine();
		                    if (idx >= 0 && idx < imoveis.size()) {
		                        imoveis.get(idx).disponibilizar();
		                        System.out.println("Imóvel disponibilizado!");
		                    } else {
		                        System.out.println("Índice inválido!");
		                    }
		                }

		                case 6 -> { // Calcular aluguel
		                    System.out.print("Digite o índice do imóvel: ");
		                    int idx = scanner.nextInt();
		                    scanner.nextLine();
		                    if (idx >= 0 && idx < imoveis.size()) {
		                        System.out.print("Digite o número de meses: ");
		                        int meses = scanner.nextInt();
		                        scanner.nextLine();
		                        int total = imoveis.get(idx).calcularAluguel(meses);
		                        System.out.println("O valor total do aluguel é: R$ " + total);
		                    } else {
		                        System.out.println("Índice inválido!");
		                    }
		                }

		                case 7 -> { // Listar imóveis
		                	if (imoveis.isEmpty()) {
		                		 System.out.println("\nNão há nenhum imóvel cadastrado.");
		                	} else {
			                    System.out.println("\nLista de imóveis:");
			                    for (int i = 0; i < imoveis.size(); i++) {
			                        Imovel im = imoveis.get(i);
			                        System.out.println(i + " - " + im.mensagemAlugado());
			                        System.out.println("   Contato: " + im.contatoProprietario());
			                        System.out.println("   Endereço: " + im.endereco + ", Número: " + im.numero);
			                    }
		                	}
		                }

		                case 0 -> System.out.println("Saindo... \n");

		                default -> System.out.println("Opção inválida!");
		            }

		        } while (opcao != 0);
		 	 
		 	 System.out.println("Lista de móveis alugados: \n");
		 	 for (int i = 0; i < imoveis.size(); i++) {
		 		 if(imoveis.get(i).estaAlugado() == true) {
		 			 imoveisAlugados.add(imoveis.get(i));
		 			 System.out.println(imoveis.get(i));
		 			 System.out.println("");
		 		 }
			}
		 	 
		 	
		 	 
		 	

	    }
	 }
