
package app;

import modelo.Contato;

import java.util.Scanner;

import modelo.Agenda;

public class TesteAgenda {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
          Agenda agenda = new Agenda();
          agenda.carregar();
          int opcao; //gurdar a escolha numerica do usuario
          do {
            System.out.println("1-adicionar 2-listar 3-Buscar 4-editar 5-remover 0-sair");
            opcao = Integer.parseInt(scanner.nextLine());
            switch(opcao){
                case 1 -> {
                    System.out.print("nome: "); String nome = scanner.nextLine().trim();
                    System.out.print("telefone: "); String tell = scanner.nextLine().trim();
                    System.out.print("email: "); String email = scanner.nextLine().trim();
                    agenda.adicionar(new Contato(nome, tell, email));
                    agenda.salvar();
                }
                case 2 -> {
                    agenda.ordenar();
                    for (Contato c : agenda.listarTodos()) System.out.println(c);
                }
                //buscar contato 
                case 3 ->{
                    System.out.print("buscar: "); String buscar = scanner.nextLine().trim();
                    for (Contato c : agenda.buscaParcial(buscar)) System.out.println(c); 
                }
                //editar
                case 4 ->{
                    System.out.print("Editar contato: "); String editarContato = scanner.nextLine().trim();
                    System.out.print("Novo telefone: "); String novoTelefone = scanner.nextLine().trim();
                    System.out.print("Novo email: "); String novoEmail = scanner.nextLine().trim();

                    if (agenda.editar(editarContato, novoTelefone, novoEmail)) {
                        agenda.salvar();
                        System.out.println("O contato foi editado com sucesso!");
                    } else {
                        System.out.println("Contato não encontrado");
                    }

                }
                //remover
                case 5 ->{
                    System.out.print("Qual contato gostaria de remover: "); String removerContato = scanner.nextLine().trim();
                    
                    if (agenda.remover(removerContato)) {
                        agenda.salvar();
                        System.out.println("Contato foi removido.");
                        
                    } else {
                        System.out.println("Contato não encontrado.");
                        
                    }
                }

                case 0 ->{
                    System.out.println("Programa finalizado.");
                }
                
            }

          }while(opcao != 0);

          scanner.close();
    }
    

}
