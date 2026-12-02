// FarmaControl - Sistema de Estoque para Farmácia
// Paradigma Orientado a Objetos (Java)

import classe.Antibiotico;
import classe.Controlado;
import classe.Farmacia;
import classe.VendaLivre;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        // cria a farmácia e cadastra os medicamentos iniciais
        Farmacia farmacia = new Farmacia();
        farmacia.adicionarMedicamento(new VendaLivre(1, "Dipirona", 5.00, 20));
        farmacia.adicionarMedicamento(new Antibiotico(2, "Amoxicilina", 25.00, 10));
        farmacia.adicionarMedicamento(new Controlado(3, "Clonazepam", 15.00, 2));

        // menu principal: repete até o usuário escolher 0
        int opcao;
        do {
            limparTela();
            exibirMenu();
            opcao = lerInteiro(entrada, "Escolha uma opcao: ");
            switch (opcao) {
                case 1 -> {
                    System.out.println("Medicamentos ja cadastrados:");
                    farmacia.listar();
                    farmacia.cadastrar(entrada);
                }
                case 2 -> farmacia.listar();
                case 3 -> farmacia.buscar(entrada);
                case 4 -> {
                    System.out.println("Escolha o medicamento a vender:");
                    farmacia.listar();
                    farmacia.vender(entrada);
                }
                case 5 -> {
                    System.out.println("Escolha o medicamento a repor:");
                    farmacia.listar();
                    farmacia.repor(entrada);
                }
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opcao invalida");
            }
            // pausa antes de voltar ao menu, exceto ao sair
            if (opcao != 0) {
                System.out.print("\nPressione ENTER para continuar...");
                entrada.nextLine();
            }
        } while (opcao != 0);
        entrada.close();
    }

    // limpa a tela do terminal no Windows
    private static void limparTela() {
        try {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } catch (java.io.IOException erro) {
        } catch (InterruptedException erro) {
            Thread.currentThread().interrupt();
        }
    }

    // mostra as opções do menu
    private static void exibirMenu() {
        System.out.println();
        System.out.println("=-=-= FarmaControl =-=-=");
        System.out.println("[1] Cadastrar");
        System.out.println("[2] Listar");
        System.out.println("[3] Buscar");
        System.out.println("[4] Vender");
        System.out.println("[5] Repor");
        System.out.println("[0] Sair");
        System.out.println();
    }
    // pede um número inteiro e repete a pergunta até o usuário digitar um valor válido
    private static int lerInteiro(Scanner entrada, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Integer.parseInt(entrada.nextLine().trim());
            } catch (NumberFormatException erro) {
                System.out.println("Valor invalido. Digite um numero inteiro.");
            }
        }
    }
}
