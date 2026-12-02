package classe;

import java.util.Scanner;

// venda livre: vende direto, sem pedir receita
public class VendaLivre extends Medicamento {
    // repassa os dados pro construtor da classe mãe
    public VendaLivre(int codigo, String nome, double preco, int quantidade) {
        super(codigo, nome, preco, quantidade);
    }

    // sobrescreve os métodos abstratos de Medicamento
    @Override public String getCategoria() { return "Venda livre"; }
    @Override public int getEstoqueMinimo() { return 10; }
    @Override public boolean validarVenda(Scanner entrada) { return true; }
}
