// Define o pacote Java ao qual esta classe pertence.
package classe;

// Importa uma classe usada neste arquivo.
import java.util.Scanner;

// HERANCA: Antibiotico herda os atributos e comportamentos comuns de Medicamento.
// Declara a classe que reúne dados e comportamentos relacionados. extends indica que esta classe herda de outra.
public class Antibiotico extends Medicamento {
    /**
     * Cria um antibiotico, categoria que exige nome do medico e CRM.
     * @param codigo uso de código único para identificar o medicamento
     * @param nome nome do medicamento
     * @param preco preco unitario
     * @param quantidade unidades disponiveis no estoque
     */
    // Declara o construtor, que recebe os dados necessários para criar e inicializar o objeto.
    public Antibiotico(int codigo, String nome, double preco, int quantidade) {
        // Chama o construtor da classe-base para inicializar os dados herdados
        super(codigo, nome, preco, quantidade);
    }

    // Indica que o método seguinte substitui uma implementação herdada.
    @Override public String getCategoria() { return "Antibiotico"; }
    // Indica que o método seguinte substitui uma implementação herdada.
    @Override public int getEstoqueMinimo() { return 5; }

    /**
     * Solicita e valida os dados obrigatorios da receita de antibiotico.
     * @param entrada leitor usado para capturar medico e CRM
     * @return true se medico e CRM foram informados
     */
    // POLIMORFISMO: fornece a regra de venda propria de antibioticos.
    // Indica que o método seguinte substitui uma implementação herdada.
    @Override
    // Aplica a regra de receita própria da categoria.
    public boolean validarVenda(Scanner entrada) {
        Receita receita = new Receita(lerCampo(entrada, "Nome do medico: "),
                lerCampo(entrada, "CRM: "), "");
        if (!receita.temMedico()) {
            System.out.println("Venda bloqueada: receita obrigatoria.");
            return false;
        }
        // Exibe uma mensagem ou resultado no console.
        System.out.println("Receita conferida e retida.");
        return true;
    }

    /**
     * Le um campo textual da receita.
     * @param entrada leitor de teclado compartilhado com o menu
     * @param mensagem instrucao exibida para o campo
     * @return texto digitado sem espacos nas extremidades
     */
    // Solicita e lê um campo de texto da receita.
    private String lerCampo(Scanner entrada, String mensagem) {
        System.out.print(mensagem);
        return entrada.nextLine().trim();
    }
}
