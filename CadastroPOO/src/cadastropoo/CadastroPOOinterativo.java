/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cadastropoo;

import java.io.IOException;
import java.util.Scanner;
import model.PessoaFisica;
import model.PessoaFisicaRepo;
import model.PessoaJuridica;
import model.PessoaJuridicaRepo;

public class CadastroPOOinterativo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PessoaFisicaRepo repoFisica = new PessoaFisicaRepo();
        PessoaJuridicaRepo repoJuridica = new PessoaJuridicaRepo();
        int opcao;

        do {
            System.out.println("\n=====================================");
            System.out.println("1 - Incluir Pessoa");
            System.out.println("2 - Alterar Pessoa");
            System.out.println("3 - Excluir Pessoa");
            System.out.println("4 - Buscar pelo Id");
            System.out.println("5 - Exibir Todos");
            System.out.println("6 - Persistir Dados");
            System.out.println("7 - Recuperar Dados");
            System.out.println("0 - Finalizar Programa");
            System.out.println("=====================================");
            System.out.print("Escolha uma opcao: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    String tipo1 = scanner.nextLine().toUpperCase();
                    if (tipo1.equals("F")) {
                        System.out.println("Digite o id da pessoa:");
                        int idIncluirF = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Insira os dados...");
                        System.out.print("Nome: ");
                        String nome = scanner.nextLine();
                        System.out.print("CPF: ");
                        String cpf = scanner.nextLine();
                        System.out.print("Idade: ");
                        int idade = scanner.nextInt();
                        
                        repoFisica.inserir(new PessoaFisica(idIncluirF, nome, cpf, idade));
                    } else if (tipo1.equals("J")) {
                        System.out.println("Digite o id da pessoa:");
                        int idIncluirJ = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Insira os dados...");
                        System.out.print("Nome: ");
                        String nome = scanner.nextLine();
                        System.out.print("CNPJ: ");
                        String cnpj = scanner.nextLine();
                        
                        repoJuridica.inserir(new PessoaJuridica(idIncluirJ, nome, cnpj));
                    } else {
                        System.out.println("Tipo invalido.");
                    }
                    break;

                case 2:
                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    String tipo2 = scanner.nextLine().toUpperCase();
                    if (tipo2.equals("F")) {
                        System.out.println("Digite o id da pessoa:");
                        int idAlterarF = scanner.nextInt();
                        scanner.nextLine();
                        PessoaFisica pf = repoFisica.obter(idAlterarF);
                        if (pf != null) {
                            pf.exibir();
                            System.out.println("Insira os dados...");
                            System.out.print("Nome: ");
                            String nome = scanner.nextLine();
                            System.out.print("CPF: ");
                            String cpf = scanner.nextLine();
                            System.out.print("Idade: ");
                            int idade = scanner.nextInt();
                            
                            repoFisica.alterar(new PessoaFisica(idAlterarF, nome, cpf, idade));
                        } else {
                            System.out.println("Pessoa nao encontrada.");
                        }
                    } else if (tipo2.equals("J")) {
                        System.out.println("Digite o id da pessoa:");
                        int idAlterarJ = scanner.nextInt();
                        scanner.nextLine();
                        PessoaJuridica pj = repoJuridica.obter(idAlterarJ);
                        if (pj != null) {
                            pj.exibir();
                            System.out.println("Insira os dados...");
                            System.out.print("Nome: ");
                            String nome = scanner.nextLine();
                            System.out.print("CNPJ: ");
                            String cnpj = scanner.nextLine();
                            
                            repoJuridica.alterar(new PessoaJuridica(idAlterarJ, nome, cnpj));
                        } else {
                            System.out.println("Pessoa nao encontrada.");
                        }
                    } else {
                        System.out.println("Tipo invalido.");
                    }
                    break;

                case 3:
                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    String tipo3 = scanner.nextLine().toUpperCase();
                    System.out.println("Digite o id da pessoa:");
                    int idExcluir = scanner.nextInt();
                    scanner.nextLine();
                    if (tipo3.equals("F")) {
                        repoFisica.excluir(idExcluir);
                    } else if (tipo3.equals("J")) {
                        repoJuridica.excluir(idExcluir);
                    } else {
                        System.out.println("Tipo invalido.");
                    }
                    break;

                case 4:
                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    String tipo4 = scanner.nextLine().toUpperCase();
                    System.out.println("Digite o id da pessoa:");
                    int idBuscar = scanner.nextInt();
                    scanner.nextLine();
                    if (tipo4.equals("F")) {
                        PessoaFisica pf = repoFisica.obter(idBuscar);
                        if (pf != null) pf.exibir();
                        else System.out.println("Pessoa nao encontrada.");
                    } else if (tipo4.equals("J")) {
                        PessoaJuridica pj = repoJuridica.obter(idBuscar);
                        if (pj != null) pj.exibir();
                        else System.out.println("Pessoa nao encontrada.");
                    } else {
                        System.out.println("Tipo invalido.");
                    }
                    break;

                case 5:
                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    String tipo5 = scanner.nextLine().toUpperCase();
                    if (tipo5.equals("F")) {
                        for (PessoaFisica pf : repoFisica.obterTodos()) {
                            pf.exibir();
                        }
                    } else if (tipo5.equals("J")) {
                        for (PessoaJuridica pj : repoJuridica.obterTodos()) {
                            pj.exibir();
                        }
                    } else {
                        System.out.println("Tipo invalido.");
                    }
                    break;

                case 6:
                    System.out.print("Digite o prefixo dos arquivos: ");
                    String prefixoSalvar = scanner.nextLine();
                    try {
                        repoFisica.persistir(prefixoSalvar + ".fisica.bin");
                        repoJuridica.persistir(prefixoSalvar + ".juridica.bin");
                        System.out.println("Dados salvos com sucesso.");
                    } catch (IOException e) {
                        System.err.println("Erro ao persistir: " + e.getMessage());
                    }
                    break;

                case 7:
                    System.out.print("Digite o prefixo dos arquivos: ");
                    String prefixoRecuperar = scanner.nextLine();
                    try {
                        repoFisica.recuperar(prefixoRecuperar + ".fisica.bin");
                        repoJuridica.recuperar(prefixoRecuperar + ".juridica.bin");
                        System.out.println("Dados recuperados com sucesso.");
                    } catch (IOException | ClassNotFoundException e) {
                        System.err.println("Erro ao recuperar: " + e.getMessage());
                    }
                    break;

                case 0:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcao invalida.");
                    break;
            }
        } while (opcao != 0);

        scanner.close();
    }
}