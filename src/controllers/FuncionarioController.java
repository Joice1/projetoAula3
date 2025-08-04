package controllers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import entities.Funcionario;

public class FuncionarioController {

	public void cadastrarFuncionario() {

		System.out.println("\nCadastro de Funcionário");

		var funcionario = new Funcionario();
		var scanner = new Scanner(System.in);

		funcionario.setEndereco(new entities.Endereco());

		funcionario.setId(java.util.UUID.randomUUID());

		funcionario.getEndereco().setId(java.util.UUID.randomUUID());

		System.out.println("Digite o nome do funcionário:");
		funcionario.setNome(scanner.nextLine());

		System.out.println("Digite o CPF do funcionário:");
		funcionario.setCpf(scanner.nextLine());

		System.out.print("Digite a data de admissão do funcionário (dd/mm/yyyy):");
		var input = scanner.nextLine();
		var dataAdmissao = LocalDate.parse(input, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		funcionario.setDataAdmissao(dataAdmissao);
		
		System.out.println("Entre com a logradouro do endereço:");
		funcionario.getEndereco().setLogradouro(scanner.nextLine());
		System.out.println("Entre com o número do endereço:");
		funcionario.getEndereco().setNumero(scanner.nextLine());
		System.out.println("Entre com o complemento do endereço:");
		funcionario.getEndereco().setComplemento(scanner.nextLine());
		System.out.println("Entre com o bairro do endereço:");
		funcionario.getEndereco().setBairro(scanner.nextLine());
		System.out.println("Entre com a cidade do endereço:");
		funcionario.getEndereco().setCidade(scanner.nextLine());
		System.out.println("Entre com o estado do endereço:");
		funcionario.getEndereco().setEstado(scanner.nextLine());
		System.out.println("Entre com o CEP do endereço:");
		funcionario.getEndereco().setCep(scanner.nextLine());

		var funcionarioRepository = new repositories.FuncionarioRepository();
		funcionarioRepository.inserir(funcionario);

		scanner.close();
	}
}
