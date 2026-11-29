package application;

import java.util.Scanner;
import entities.Cliente;
import services.ClienteService;

public class Program {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		ClienteService service = new ClienteService();
		int opcao;

		do {
			System.out.println("1 - Cadastrar cliente");
			System.out.println("2 - Listar clientes");
			System.out.println("0 - Sair");
			System.out.print("Escolha: ");
			opcao = sc.nextInt();
			sc.nextLine();

			if (opcao == 1) {
				Cliente c = lerCliente(sc);
				service.cadastrar(c);
			} else if (opcao == 2) {
				for (int i = 0; i < service.listar().size(); i++) {
					System.out.println(service.listar().get(i));
				}
			} else if (opcao == 0) {
				System.out.println("Encerrando...");
			} else {
				System.out.println("Opção inválida.");
			}

		} while (opcao != 0);

		sc.close();
	}

	private static Cliente lerCliente(Scanner sc) {
		System.out.print("Nome: ");
		String nome = sc.nextLine();
		System.out.print("CPF: ");
		String cpf = sc.nextLine();
		System.out.print("Email: ");
		String email = sc.nextLine();
		System.out.print("Telefone: ");
		String telefone = sc.nextLine();

		return new Cliente(nome, cpf, email, telefone);

	}

}
