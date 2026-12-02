package classe;

import java.util.Scanner;

// antibiótico: pede o CRM e a receita fica retida
public class Antibiotico extends Medicamento {
    // repassa os dados pro construtor da classe mãe
    public Antibiotico(int codigo, String nome, double preco, int quantidade) {
        super(codigo, nome, preco, quantidade);
    }

    // sobrescreve os métodos abstratos de Medicamento
    @Override public String getCategoria() { return "Antibiotico"; }
    @Override public int getEstoqueMinimo() { return 5; }

    // pede o CRM e retorna true se a venda pode seguir
    @Override
    public boolean validarVenda(Scanner entrada) {
        System.out.println(" ATENCAO: Este medicamento exige receita medica.");
        Receita receita = new Receita(lerCampo(entrada, "Digite o CRM do medico (somente numeros, ex: 123456 ou 52624926): "));
        if (!receita.crmValido()) {
            System.out.println("CRM invalido.");
            System.out.println("Venda bloqueada: receita obrigatoria.");
            return false;
        }
        System.out.println("Receita retida na farmacia.");
        return true;
    }
}
