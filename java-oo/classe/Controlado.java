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
     * @param preco preco unitario, maior que zero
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
     * Solicita e valida o CRM e, se ele for valido, o CPF do paciente.
     * @param entrada leitor usado para capturar os dados da receita
     * @return true se CRM e CPF forem validos; false quando a venda deve ser bloqueada
     */
    // POLIMORFISMO: implementa a validacao especifica de controlados;
    // a Farmacia chama este metodo sem precisar conhecer a classe concreta.
    // Indica que o método seguinte substitui uma implementação herdada.
    @Override
    // Aplica a regra de receita própria da categoria.
    public boolean validarVenda(Scanner entrada) {
        // Exibe uma mensagem ou resultado no console.
        System.out.println(" ATENCAO: Este medicamento exige receita medica.");
        // Cria a receita uma única vez, com o CRM lido pelo método herdado de Medicamento.
        Receita receita = new Receita(lerCampo(entrada, "Digite o CRM do medico (somente numeros, ex: 123456 ou 52624926): "));
        // Verifica o CRM antes de pedir o CPF; se for inválido, o CPF nem é solicitado.
        if (!receita.crmValido()) {
            // Exibe uma mensagem ou resultado no console.
            System.out.println("CRM invalido.");
            // Exibe uma mensagem ou resultado no console.
            System.out.println("Venda bloqueada: receita obrigatoria.");
            // Devolve o resultado e encerra a execução deste método.
            return false;
        // Fecha o bloco de código atual.
        }
        // Exibe uma mensagem ou resultado no console.
        System.out.println(" ATENCAO: Este medicamento exige CPF do paciente.");
        // Com o CRM válido, lê o CPF e o registra na mesma receita.
        receita.informarCpf(lerCampo(entrada, "Digite o CPF do paciente (somente numeros): "));
        // Verifica o formato e os dígitos verificadores do CPF.
        if (!receita.cpfValido()) {
            // Exibe uma mensagem ou resultado no console.
            System.out.println("CPF invalido.");
            // Exibe uma mensagem ou resultado no console.
            System.out.println("Venda bloqueada: receita obrigatoria.");
            // Devolve o resultado e encerra a execução deste método.
            return false;
        // Fecha o bloco de código atual.
        }
        // Exibe uma mensagem ou resultado no console.
        System.out.println("Receita retida na farmacia.");
        // Devolve o resultado e encerra a execução deste método.
        return true;
    // Fecha o bloco de código atual.
    }
// Fecha o bloco de código atual.
}
