package classe;

// classe mãe de todas as categorias
// é abstrata: não dá pra criar um Medicamento direto, só VendaLivre, Antibiotico ou Controlado
public abstract class Medicamento {
    // atributos privados (encapsulamento): só mudam pelos métodos da classe
    private final int codigo;
    private final String nome;
    private final double preco;
    private int quantidade;

    // construtor: valida os dados antes de criar o objeto
    public Medicamento(int codigo, String nome, double preco, int quantidade) {
        if (codigo <= 0) throw new IllegalArgumentException("O codigo deve ser positivo.");
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("O nome e obrigatorio.");
        if (!Double.isFinite(preco) || preco <= 0) throw new IllegalArgumentException("O preco deve ser finito e maior que zero.");
        if (quantidade < 0) throw new IllegalArgumentException("A quantidade nao pode ser negativa.");
        this.codigo = codigo;
        this.nome = nome.trim();
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // getters para ler os dados de fora da classe
    public int getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public int getQuantidade() { return quantidade; }

    // cada categoria implementa estes métodos do seu jeito (polimorfismo)
    public abstract String getCategoria();
    public abstract int getEstoqueMinimo();
    public abstract boolean validarVenda(java.util.Scanner entrada);

    // lê um texto do teclado; é protected pra as categorias filhas reaproveitarem
    protected String lerCampo(java.util.Scanner entrada, String mensagem) {
        System.out.print(mensagem);
        return entrada.nextLine().trim();
    }

    // tira unidades do estoque; retorna false se a quantidade for inválida
    public boolean baixarEstoque(int unidades) {
        if (unidades <= 0 || unidades > quantidade) return false;
        quantidade -= unidades;
        return true;
    }

    // soma unidades ao estoque; retorna false se a quantidade for inválida
    public boolean reporEstoque(int unidades) {
        if (unidades <= 0) return false;
        quantidade += unidades;
        return true;
    }

    // mostra os dados do medicamento e o alerta se estiver abaixo do mínimo
    public void exibir() {
        System.out.printf("Codigo: %d | Nome: %s | Categoria: %s | Preco: R$ %.2f | Quantidade: %d%n",
                codigo, nome, getCategoria(), preco, quantidade);
        if (quantidade < getEstoqueMinimo()) {
            System.out.println(" ATENCAO: Estoque abaixo do minimo!");
        }
    }
}
