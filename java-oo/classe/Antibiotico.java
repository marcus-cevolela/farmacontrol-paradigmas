// Define o pacote Java ao qual esta classe pertence.
package classe;

// Importa uma classe usada neste arquivo.
import java.util.Scanner;

// HERANCA: Antibiotico herda os atributos e comportamentos comuns de Medicamento.
// Declara a classe que reúne dados e comportamentos relacionados. extends indica que esta classe herda de outra.
public class Antibiotico extends Medicamento {
    /**
     * Cria um antibiotico, categoria que exige receita com CRM valido.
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
     * Solicita o CRM da receita de antibiotico e valida o formato.
     * @param entrada leitor usado para capturar o CRM
     * @return true se o CRM for valido; false quando a venda deve ser bloqueada
     */
    // POLIMORFISMO: fornece a regra de venda propria de antibioticos.
    // Indica que o método seguinte substitui uma implementação herdada.
    @Override
    // Aplica a regra de receita própria da categoria.
    public boolean validarVenda(Scanner entrada) {
        // Exibe uma mensagem ou resultado no console.
        System.out.println(" ATENCAO: Este medicamento exige receita medica.");
        // Lê o CRM com o método herdado de Medicamento; antibiótico não exige CPF.
        Receita receita = new Receita(lerCampo(entrada, "Digite o CRM do medico (somente numeros, ex: 123456 ou 52624926): "));
        // Verifica se o CRM está em um formato aceito.
        if (!receita.crmValido()) {
            // Exibe uma mensagem ou resultado no console.
            System.out.println("CRM invalido.");
            // Exibe uma mensagem ou resultado no console.
            System.out.println("Venda bloqueada: receita obrigatoria.");
            // Devolve o resultado e encerra a execução deste método.
            return false;
        }
        // Exibe uma mensagem ou resultado no console.
        System.out.println("Receita retida na farmacia.");
        // Devolve o resultado e encerra a execução deste método.
        return true;
    }
}
