// Define o pacote Java ao qual esta classe pertence.
package classe;

// Importa uma classe usada neste arquivo.
import java.util.Scanner;

// HERANCA: VendaLivre recebe de Medicamento os dados e operacoes comuns,
// especializando apenas as regras proprias desta categoria.
// Declara a classe que reúne dados e comportamentos relacionados. extends indica que esta classe herda de outra.
public class VendaLivre extends Medicamento {
    /**
     * Cria um medicamento que pode ser vendido sem receita.
     * @param codigo identificador unico e positivo
     * @param nome nome do medicamento
     * @param preco preco unitario, nao negativo
     * @param quantidade unidades disponiveis no estoque
     */
    // Declara o construtor, que recebe os dados necessários para criar e inicializar o objeto.
    public VendaLivre(int codigo, String nome, double preco, int quantidade) {
        // Chama o construtor da classe-base para inicializar os dados herdados.
        super(codigo, nome, preco, quantidade);
    // Fecha o bloco de código atual.
    }

    // POLIMORFISMO: estas sobrescritas sao executadas quando Farmacia usa
    // a referencia Medicamento para um objeto VendaLivre.
    // Indica que o método seguinte substitui uma implementação herdada.
    @Override public String getCategoria() { return "Venda livre"; }
    // Indica que o método seguinte substitui uma implementação herdada.
    @Override public int getEstoqueMinimo() { return 10; }
    /**
     * Libera a venda livre sem solicitar receita.
     * @param entrada leitor do teclado; nao e consumido nesta categoria
     * @return sempre true, pois a categoria nao exige receita
     */
    // Indica que o método seguinte substitui uma implementação herdada.
    @Override public boolean validarVenda(Scanner entrada) { return true; }
// Fecha o bloco de código atual.
}
