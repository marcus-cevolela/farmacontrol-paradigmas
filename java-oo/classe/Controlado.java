// Define o pacote Java ao qual esta classe pertence.
package classe;

// Importa uma classe usada neste arquivo.
import java.util.Scanner;

// HERANCA: Controlado e uma especializacao de Medicamento.
// Declara a classe que reúne dados e comportamentos relacionados. extends indica que esta classe herda de outra.
public class Controlado extends Medicamento {
    /**
     * Cria um medicamento controlado, categoria que exige dados completos da receita.
     * @param codigo identificador unico e positivo
     * @param nome nome do medicamento
     * @param preco preco unitario, nao negativo
     * @param quantidade unidades disponiveis no estoque
     */
    // Declara o construtor, que recebe os dados necessários para criar e inicializar o objeto.
    public Controlado(int codigo, String nome, double preco, int quantidade) {
        // Chama o construtor da classe-base para inicializar os dados herdados.
        super(codigo, nome, preco, quantidade);
    // Fecha o bloco de código atual.
    }

    // Indica que o método seguinte substitui uma implementação herdada.
    @Override public String getCategoria() { return "Controlado"; }
    // Indica que o método seguinte substitui uma implementação herdada.
    @Override public int getEstoqueMinimo() { return 3; }

    /**
     * Solicita e valida medico, CRM e CPF do paciente.
     * @param entrada leitor usado para capturar os dados da receita
     * @return true se medico, CRM e CPF foram informados
     */
    // POLIMORFISMO: implementa a validacao especifica de controlados;
    // a Farmacia chama este metodo sem precisar conhecer a classe concreta.
    // Indica que o método seguinte substitui uma implementação herdada.
    @Override
    // Aplica a regra de receita própria da categoria.
    public boolean validarVenda(Scanner entrada) {
        // Objeto com os dados usados para conferir a receita.
        Receita receita = new Receita(lerCampo(entrada, "Nome do medico: "),
                // Lê outro dado da receita, neste caso o CRM ou o CPF.
                lerCampo(entrada, "CRM: "), lerCampo(entrada, "CPF do paciente: "));
        // Verifica uma condição antes de executar o bloco seguinte.
        if (!receita.temMedico() || !receita.temCpf()) {
            // Exibe uma mensagem ou resultado no console.
            System.out.println("Venda bloqueada: receita obrigatoria.");
            // Devolve o resultado e encerra a execução deste método.
            return false;
        // Fecha o bloco de código atual.
        }
        // Exibe uma mensagem ou resultado no console.
        System.out.println("Receita conferida e retida.");
        // Devolve o resultado e encerra a execução deste método.
        return true;
    // Fecha o bloco de código atual.
    }

    /**
     * Le um campo textual da receita.
     * @param entrada leitor de teclado compartilhado com o menu
     * @param mensagem instrucao exibida para o campo
     * @return texto digitado sem espacos nas extremidades
     */
    // Solicita e lê um campo de texto da receita.
    private String lerCampo(Scanner entrada, String mensagem) {
        // Exibe uma mensagem ou resultado no console.
        System.out.print(mensagem);
        // Devolve o resultado e encerra a execução deste método.
        return entrada.nextLine().trim();
    // Fecha o bloco de código atual.
    }
// Fecha o bloco de código atual.
}
