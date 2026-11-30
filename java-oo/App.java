import classe.Antibiotico;
import classe.Controlado;
import classe.Farmacia;
import classe.VendaLivre;
import java.util.Scanner;

// Declara a classe que reúne dados e comportamentos relacionados.
public class App {
    /**
     * Inicia o sistema e prepara os medicamentos de exemplo.
     * @param args argumentos opcionais da linha de comando; nao sao usados pelo programa
     */
    // Inicia o programa, prepara os objetos e conduz o menu principal.
    public static void main(String[] args) {
        // Cria um leitor ligado à entrada do teclado.
        Scanner entrada = new Scanner(System.in);
        Farmacia farmacia = new Farmacia();
        farmacia.adicionarMedicamento(new VendaLivre(1, "Dipirona", 5.00, 20));
        farmacia.adicionarMedicamento(new Antibiotico(2, "Amoxicilina", 25.00, 10));
        farmacia.adicionarMedicamento(new Controlado(3, "Clonazepam", 15.00, 2));

        // Declara a variável local que guardará a opção escolhida no menu.
        int opcao;
        // Inicia um bloco que será executado ao menos uma vez.
        do {
            // Chama o método que mostra as opções do programa.
            exibirMenu();
            // Guarda a opção selecionada no menu.
            opcao = lerInteiro(entrada, "Escolha uma opcao: ");
            // Seleciona uma ação conforme o valor recebido.
            switch (opcao) {
                case 1 -> farmacia.cadastrar(entrada);
                case 2 -> farmacia.listar();
                case 3 -> farmacia.buscar(entrada);
                case 4 -> farmacia.vender(entrada);
                case 5 -> farmacia.repor(entrada);
                case 0 -> System.out.println("Obrigado por utilizar, programa encerrado.");
                default -> System.out.println("Opcao invalida.");
            }
            // Verifica uma condição antes de executar o bloco seguinte.
            if (opcao != 0) {
                // Exibe uma mensagem ou resultado no console.
                System.out.print("\nPressione ENTER para continuar...");
                entrada.nextLine();
            }
        } while (opcao != 0);
        entrada.close();
    }

    // Mostra no console as opções disponíveis.
    private static void exibirMenu() {
        System.out.println("\n=== SISTEMA DE ESTOQUE DA FARMACIA ===");
        System.out.println("1 - Cadastrar medicamento");
        System.out.println("2 - Listar medicamentos");
        System.out.println("3 - Buscar medicamento");
        System.out.println("4 - Vender medicamento");
        System.out.println("5 - Repor estoque");
        System.out.println("0 - Sair");
    }
    /**
     * Le um numero inteiro, repetindo a pergunta ate receber um valor valido.
     * @param entrada leitor associado ao teclado
     * @param mensagem texto exibido antes da leitura
     * @return numero inteiro informado
     */
    // Lê um inteiro e repete a pergunta se a entrada for inválida.
    private static int lerInteiro(Scanner entrada, String mensagem) {
        // Repete o bloco enquanto a condição for verdadeira.
        while (true) {
            System.out.print(mensagem);
            try {
                return Integer.parseInt(entrada.nextLine().trim());
            } catch (NumberFormatException erro) {
                System.out.println("Digite um numero inteiro valido.");
            }
        }
    }
}
