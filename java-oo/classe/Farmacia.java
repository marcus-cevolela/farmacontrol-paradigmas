// Define o pacote Java ao qual esta classe pertence.
package classe;

// Importa uma classe usada neste arquivo.
import java.util.ArrayList;
// Importa uma classe usada neste arquivo.
import java.util.Scanner;

// Declara a classe que reúne dados e comportamentos relacionados.
public class Farmacia {
    // POLIMORFISMO: a lista guarda diferentes subclasses (VendaLivre,
    // Antibiotico e Controlado) usando o tipo comum Medicamento.
    // Cria uma lista vazia para armazenar medicamentos.
    private final ArrayList<Medicamento> estoque = new ArrayList<>();

    /**
     * Adiciona um objeto de medicamento ao estoque.
     * @param medicamento medicamento que sera armazenado
     */
    // Adiciona o medicamento recebido à lista.
    public void adicionarMedicamento(Medicamento medicamento) {
        // Insere o objeto de medicamento na lista de estoque.
        estoque.add(medicamento);
    // Fecha o bloco de código atual.
    }

    /**
     * Procura um medicamento pelo codigo.
     * @param codigo identificador procurado
     * @return medicamento encontrado ou null quando nao existe
     */
    // Procura um medicamento pelo código ou pelo nome.
    public Medicamento buscar(int codigo) {
        // Percorre os elementos da coleção, um de cada vez.
        for (Medicamento medicamento : estoque) {
            // Verifica uma condição antes de executar o bloco seguinte.
            if (medicamento.getCodigo() == codigo) return medicamento;
        // Fecha o bloco de código atual.
        }
        // Devolve o resultado e encerra a execução deste método.
        return null;
    // Fecha o bloco de código atual.
    }

    /**
     * Procura um medicamento pelo nome, ignorando maiusculas e minusculas.
     * @param nome nome procurado
     * @return medicamento encontrado ou null quando nao existe
     */
    // Procura um medicamento pelo código ou pelo nome.
    public Medicamento buscar(String nome) {
        // Percorre os elementos da coleção, um de cada vez.
        for (Medicamento medicamento : estoque) {
            // Verifica uma condição antes de executar o bloco seguinte.
            if (medicamento.getNome().equalsIgnoreCase(nome.trim())) return medicamento;
        // Fecha o bloco de código atual.
        }
        // Devolve o resultado e encerra a execução deste método.
        return null;
    // Fecha o bloco de código atual.
    }

    /**
     * Le os dados de um novo medicamento e o inclui no estoque.
     * @param entrada leitor de teclado compartilhado pelo menu principal
     */
    // Lê, valida e cadastra um medicamento.
    public void cadastrar(Scanner entrada) {
        // Guarda o identificador do medicamento.
        int codigo = lerInteiro(entrada, "Codigo: ");
        // Verifica uma condição antes de executar o bloco seguinte.
        if (buscar(codigo) != null) {
            // Exibe uma mensagem ou resultado no console.
            System.out.println("Ja existe medicamento com esse codigo.");
            // Encerra este método sem devolver um valor.
            return;
        // Fecha o bloco de código atual.
        }
        // Exibe uma mensagem ou resultado no console.
        System.out.print("Nome: ");
        // Lê a próxima linha digitada no teclado.
        String nome = entrada.nextLine().trim();
        // Exibe uma mensagem ou resultado no console.
        System.out.println("Categoria: 1 - Venda livre | 2 - Antibiotico | 3 - Controlado | 0 - Voltar ao menu anterior");
        // Guarda a categoria escolhida para o cadastro.
        int categoria = lerInteiro(entrada, "Escolha a categoria: ");
        // Verifica uma condição antes de executar o bloco seguinte.
        if (categoria == 0) {
            // Exibe uma mensagem ou resultado no console.
            System.out.println("Cadastro cancelado. Voltando ao menu anterior.");
            // Encerra este método sem devolver um valor.
            return;
        // Fecha o bloco de código atual.
        }
        // Verifica uma condição antes de executar o bloco seguinte.
        if (categoria < 1 || categoria > 3) {
            // Exibe uma mensagem ou resultado no console.
            System.out.println("Categoria invalida.");
            // Encerra este método sem devolver um valor.
            return;
        // Fecha o bloco de código atual.
        }
        // Guarda o preço unitário.
        double preco = lerDouble(entrada, "Preco: R$ ");
        // Guarda a quantidade disponível no estoque.
        int quantidade = lerInteiro(entrada, "Quantidade inicial: ");
        // Verifica uma condição antes de executar o bloco seguinte.
        if (codigo <= 0 || nome.isBlank() || !Double.isFinite(preco) || preco <= 0 || quantidade < 0) {
            // Exibe uma mensagem ou resultado no console.
            System.out.println("Dados invalidos. Codigo deve ser positivo; nome obrigatorio; preco deve ser maior que zero; quantidade nao pode ser negativa.");
            // Encerra este método sem devolver um valor.
            return;
        // Fecha o bloco de código atual.
        }
        // Guarda o medicamento criado ou localizado.
        Medicamento medicamento = switch (categoria) {
            // Ação executada quando o valor selecionado corresponde a este caso.
            case 1 -> new VendaLivre(codigo, nome, preco, quantidade);
            // Ação executada quando o valor selecionado corresponde a este caso.
            case 2 -> new Antibiotico(codigo, nome, preco, quantidade);
            // Ação padrão quando nenhum caso corresponde.
            default -> new Controlado(codigo, nome, preco, quantidade);
        // Encerra a expressão switch que escolhe qual objeto criar.
        };
        // Insere o objeto de medicamento na lista de estoque.
        estoque.add(medicamento);
        // Exibe uma mensagem ou resultado no console.
        System.out.println("Medicamento cadastrado com sucesso.");
    // Fecha o bloco de código atual.
    }

    // Mostra os medicamentos cadastrados ou informa que a lista está vazia.
    public void listar() {
        // Verifica uma condição antes de executar o bloco seguinte.
        if (estoque.isEmpty()) {
            // Exibe uma mensagem ou resultado no console.
            System.out.println("Estoque vazio.");
            // Encerra este método sem devolver um valor.
            return;
        // Fecha o bloco de código atual.
        }
        // Percorre os elementos da coleção, um de cada vez.
        for (Medicamento medicamento : estoque) medicamento.exibir();
    // Fecha o bloco de código atual.
    }

    /**
     * Exibe o submenu de busca e localiza pelo codigo ou pelo nome.
     * @param entrada leitor de teclado compartilhado pelo menu principal
     */
    // Procura um medicamento pelo código ou pelo nome.
    public void buscar(Scanner entrada) {
        // Exibe uma mensagem ou resultado no console.
        System.out.println("1 - Buscar por codigo | 2 - Buscar por nome | 0 - Voltar ao menu anterior");
        // Guarda o critério selecionado para a busca.
        int tipo = lerInteiro(entrada, "Opcao: ");
        // Declara a variável que receberá o medicamento localizado na busca.
        Medicamento medicamento;
        // Verifica uma condição antes de executar o bloco seguinte.
        if (tipo == 0) {
            // Encerra este método sem devolver um valor.
            return;
        // Guarda o critério selecionado para a busca.
        } else if (tipo == 1) {
            // Guarda o medicamento criado ou localizado.
            medicamento = buscar(lerInteiro(entrada, "Codigo: "));
        // Guarda o critério selecionado para a busca.
        } else if (tipo == 2) {
            // Exibe uma mensagem ou resultado no console.
            System.out.print("Nome: ");
            // Lê a próxima linha digitada no teclado.
            medicamento = buscar(entrada.nextLine());
        // Continua a lista de argumentos enviados à chamada iniciada na linha anterior.
        } else {
            // Exibe uma mensagem ou resultado no console.
            System.out.println("Opcao invalida.");
            // Encerra este método sem devolver um valor.
            return;
        // Fecha o bloco de código atual.
        }
        // Verifica uma condição antes de executar o bloco seguinte.
        if (medicamento == null) System.out.println("Medicamento nao encontrado.");
        // Executa o caminho alternativo quando a condição anterior falha.
        else medicamento.exibir();
    // Fecha o bloco de código atual.
    }

    /**
     * Conduz uma venda, aplica a regra de receita e baixa o estoque.
     * @param entrada leitor de teclado compartilhado pelo menu principal
     */
    // Valida e registra a venda, aplicando a regra de receita da categoria.
    public void vender(Scanner entrada) {
        // Guarda o identificador do medicamento.
        int codigo = lerInteiro(entrada, "Codigo do medicamento: ");
        // Guarda o medicamento criado ou localizado.
        Medicamento medicamento = buscar(codigo);
        // Verifica uma condição antes de executar o bloco seguinte.
        if (medicamento == null) {
            // Exibe uma mensagem ou resultado no console.
            System.out.println("Medicamento nao encontrado.");
            // Encerra este método sem devolver um valor.
            return;
        // Fecha o bloco de código atual.
        }
        // Guarda a quantidade de unidades para venda ou reposição.
        int unidades = lerInteiro(entrada, "Quantidade para venda: ");
        // Verifica uma condição antes de executar o bloco seguinte.
        if (unidades <= 0) {
            // Exibe uma mensagem ou resultado no console.
            System.out.println("A quantidade deve ser maior que zero.");
            // Encerra este método sem devolver um valor.
            return;
        // Fecha o bloco de código atual.
        }
        // Verifica uma condição antes de executar o bloco seguinte.
        if (unidades > medicamento.getQuantidade()) {
            // Exibe uma mensagem ou resultado no console.
            System.out.println("Estoque insuficiente.");
            // Encerra este método sem devolver um valor.
            return;
        // Fecha o bloco de código atual.
        }
        // POLIMORFISMO: a implementacao chamada depende do tipo real do objeto;
        // cada categoria aplica sua propria regra de receita.
        // Verifica uma condição antes de executar o bloco seguinte.
        if (!medicamento.validarVenda(entrada)) return;
        // Registra a saída das unidades vendidas no estoque.
        medicamento.baixarEstoque(unidades);
        // Exibe uma mensagem ou resultado no console.
        System.out.printf("Venda liberada. Total: R$ %.2f%n", medicamento.getPreco() * unidades);
    // Fecha o bloco de código atual.
    }

    /**
     * Adiciona unidades ao estoque de um medicamento existente.
     * @param entrada leitor de teclado compartilhado pelo menu principal
     */
    // Localiza o medicamento e aumenta seu estoque.
    public void repor(Scanner entrada) {
        // Guarda o identificador do medicamento.
        int codigo = lerInteiro(entrada, "Codigo do medicamento: ");
        // Guarda o medicamento criado ou localizado.
        Medicamento medicamento = buscar(codigo);
        // Verifica uma condição antes de executar o bloco seguinte.
        if (medicamento == null) {
            // Exibe uma mensagem ou resultado no console.
            System.out.println("Medicamento nao encontrado.");
            // Encerra este método sem devolver um valor.
            return;
        // Fecha o bloco de código atual.
        }
        // Guarda a quantidade de unidades para venda ou reposição.
        int unidades = lerInteiro(entrada, "Quantidade para repor: ");
        // Verifica uma condição antes de executar o bloco seguinte.
        if (!medicamento.reporEstoque(unidades)) {
            // Exibe uma mensagem ou resultado no console.
            System.out.println("A quantidade para reposicao deve ser maior que zero.");
            // Encerra este método sem devolver um valor.
            return;
        // Fecha o bloco de código atual.
        }
        // Exibe uma mensagem ou resultado no console.
        System.out.println("Estoque atualizado.");
    // Fecha o bloco de código atual.
    }

    /**
     * Le um inteiro, repetindo a solicitacao enquanto a entrada for invalida.
     * @param entrada leitor usado para obter o texto
     * @param mensagem instrucao mostrada antes da leitura
     * @return valor inteiro informado
     */
    // Lê um inteiro e repete a pergunta se a entrada for inválida.
    private int lerInteiro(Scanner entrada, String mensagem) {
        // Repete o bloco enquanto a condição for verdadeira.
        while (true) {
            // Exibe uma mensagem ou resultado no console.
            System.out.print(mensagem);
            // erro no catch explica por que o texto nao foi convertido para inteiro.
            // Inicia um trecho cuja possível exceção será tratada abaixo.
            try { return Integer.parseInt(entrada.nextLine().trim()); }
            // Captura o erro indicado e permite tratá-lo sem encerrar o programa.
            catch (NumberFormatException erro) { System.out.println("Digite um numero inteiro valido."); }
        // Fecha o bloco de código atual.
        }
    // Fecha o bloco de código atual.
    }

    /**
     * Le um numero decimal e aceita virgula ou ponto como separador.
     * @param entrada leitor usado para obter o texto
     * @param mensagem instrucao mostrada antes da leitura
     * @return valor decimal informado
     */
    // Lê um preço decimal aceitando vírgula ou ponto.
    private double lerDouble(Scanner entrada, String mensagem) {
        // Repete o bloco enquanto a condição for verdadeira.
        while (true) {
            // Exibe uma mensagem ou resultado no console.
            System.out.print(mensagem);
            // Inicia um trecho cuja possível exceção será tratada abaixo.
            try { return Double.parseDouble(entrada.nextLine().trim().replace(',', '.')); }
            // Captura o erro indicado e permite tratá-lo sem encerrar o programa.
            catch (NumberFormatException erro) { System.out.println("Digite um preco valido."); }
        // Fecha o bloco de código atual.
        }
    // Fecha o bloco de código atual.
    }
// Fecha o bloco de código atual.
}




