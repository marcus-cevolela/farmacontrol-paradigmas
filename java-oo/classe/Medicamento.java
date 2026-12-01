// Define o pacote Java ao qual esta classe pertence.
package classe;

// ABSTRACAO: representa o conceito geral de medicamento. Como e abstrata,
// define o que todos os medicamentos compartilham sem poder ser instanciada diretamente.
// ENCAPSULAMENTO: os dados ficam privados e so sao acessados por metodos controlados.
// Declara a classe que reúne dados e comportamentos relacionados.
public abstract class Medicamento {
    // Atributos privados protegem o estado interno de alteracoes diretas externas.
    // Guarda o identificador do medicamento. final impede que o valor seja substituído.
    private final int codigo;
    // Guarda o nome do medicamento. final impede que o valor seja substituído.
    private final String nome;
    // Guarda o preço unitário. final impede que o valor seja substituído.
    private final double preco;
    // Guarda a quantidade disponível no estoque.
    private int quantidade;

    /**
     * Cria um medicamento validando seus dados iniciais.
     * @param codigo identificador unico e positivo do medicamento
     * @param nome nome apresentado nas operacoes do estoque
     * @param preco preco unitario, finito e maior que zero
     * @param quantidade unidades disponiveis no inicio, nao negativa
     */
    // Declara o construtor, que recebe os dados necessários para criar e inicializar o objeto.
    public Medicamento(int codigo, String nome, double preco, int quantidade) {
        // Verifica uma condição antes de executar o bloco seguinte.
        if (codigo <= 0) throw new IllegalArgumentException("O codigo deve ser positivo.");
        // Verifica uma condição antes de executar o bloco seguinte.
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("O nome e obrigatorio.");
        // Verifica uma condição antes de executar o bloco seguinte.
        if (!Double.isFinite(preco) || preco <= 0) throw new IllegalArgumentException("O preco deve ser finito e maior que zero.");
        // Verifica uma condição antes de executar o bloco seguinte.
        if (quantidade < 0) throw new IllegalArgumentException("A quantidade nao pode ser negativa.");
        // Armazena o valor recebido no atributo deste objeto.
        this.codigo = codigo;
        // Armazena o valor recebido no atributo deste objeto.
        this.nome = nome.trim();
        // Armazena o valor recebido no atributo deste objeto.
        this.preco = preco;
        // Armazena o valor recebido no atributo deste objeto.
        this.quantidade = quantidade;
    // Fecha o bloco de código atual.
    }

    // Devolve o código do medicamento.
    public int getCodigo() { return codigo; }
    // Devolve o nome do medicamento.
    public String getNome() { return nome; }
    // Devolve o preço unitário.
    public double getPreco() { return preco; }
    // Devolve a quantidade disponível no estoque.
    public int getQuantidade() { return quantidade; }

    // ABSTRACAO: cada categoria concreta deve fornecer sua propria categoria,
    // estoque minimo e regra de validacao da venda.
    // Devolve o nome da categoria específica.
    public abstract String getCategoria();
    // Devolve o limite mínimo de estoque da categoria.
    public abstract int getEstoqueMinimo();
    /**
     * Valida os requisitos de receita definidos pela categoria concreta.
     * @param entrada leitor usado para receber os dados da receita
     * @return true quando a venda pode continuar; false quando deve ser bloqueada
     */
    // Aplica a regra de receita própria da categoria.
    public abstract boolean validarVenda(java.util.Scanner entrada);

    /**
     * Le um campo textual da receita. Fica na classe-base para ser
     * reaproveitado por heranca pelas categorias que pedem receita.
     * @param entrada leitor de teclado compartilhado com o menu
     * @param mensagem instrucao exibida para o campo
     * @return texto digitado sem espacos nas extremidades
     */
    // HERANCA: metodo protected, visivel apenas para as subclasses.
    // Solicita e lê um campo de texto da receita.
    protected String lerCampo(java.util.Scanner entrada, String mensagem) {
        // Exibe uma mensagem ou resultado no console.
        System.out.print(mensagem);
        // Devolve o resultado e encerra a execução deste método.
        return entrada.nextLine().trim();
    // Fecha o bloco de código atual.
    }

    /**
     * Retira unidades do estoque quando ha quantidade suficiente.
     * @param unidades quantidade que sera retirada; deve ser positiva
     * @return true quando a baixa foi realizada
     */
    // Retira unidades se a quantidade for positiva e estiver disponível.
    public boolean baixarEstoque(int unidades) {
        // Verifica uma condição antes de executar o bloco seguinte.
        if (unidades <= 0 || unidades > quantidade) return false;
        // Atribui ou atualiza um valor usado pelo programa.
        quantidade -= unidades;
        // Devolve o resultado e encerra a execução deste método.
        return true;
    // Fecha o bloco de código atual.
    }

    /**
     * Acrescenta unidades ao estoque.
     * @param unidades quantidade que sera adicionada; deve ser positiva
     * @return true quando a reposicao foi realizada
     */
    // Acrescenta unidades ao estoque se a quantidade for positiva.
    public boolean reporEstoque(int unidades) {
        // Verifica uma condição antes de executar o bloco seguinte.
        if (unidades <= 0) return false;
        // Atribui ou atualiza um valor usado pelo programa.
        quantidade += unidades;
        // Devolve o resultado e encerra a execução deste método.
        return true;
    // Fecha o bloco de código atual.
    }

    // Mostra os dados do medicamento e, na linha de baixo, o alerta de estoque baixo.
    public void exibir() {
        // Exibe uma mensagem ou resultado no console.
        System.out.printf("Codigo: %d | Nome: %s | Categoria: %s | Preco: R$ %.2f | Quantidade: %d%n",
                // Continua a lista de argumentos enviados à chamada iniciada na linha anterior.
                codigo, nome, getCategoria(), preco, quantidade);
        // POLIMORFISMO: getEstoqueMinimo() devolve o limite da categoria concreta.
        // Verifica uma condição antes de executar o bloco seguinte.
        if (quantidade < getEstoqueMinimo()) {
            // Exibe uma mensagem ou resultado no console.
            System.out.println(" ATENCAO: Estoque abaixo do minimo!");
        // Fecha o bloco de código atual.
        }
    // Fecha o bloco de código atual.
    }
// Fecha o bloco de código atual.
}

