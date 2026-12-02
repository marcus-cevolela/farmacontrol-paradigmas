package classe;

import java.util.Scanner;

// controlado: pede CRM e CPF do paciente, e a receita fica retida
public class Controlado extends Medicamento {
    // repassa os dados pro construtor da classe mãe
    public Controlado(int codigo, String nome, double preco, int quantidade) {
        super(codigo, nome, preco, quantidade);
    }

    // sobrescreve os métodos abstratos de Medicamento
    @Override public String getCategoria() { return "Controlado"; }
    @Override public int getEstoqueMinimo() { return 3; }

    // pede o CRM primeiro e só pede o CPF se o CRM for válido
    @Override
    public boolean validarVenda(Scanner entrada) {
        System.out.println(" ATENCAO: Este medicamento exige receita medica.");
        Receita receita = new Receita(lerCampo(entrada, "Digite o CRM do medico (somente numeros, ex: 123456 ou 52624926): "));
        if (!receita.crmValido()) {
            System.out.println("CRM invalido.");
            System.out.println("Venda bloqueada: receita obrigatoria.");
            return false;
        }
        System.out.println(" ATENCAO: Este medicamento exige CPF do paciente.");
        receita.informarCpf(lerCampo(entrada, "Digite o CPF do paciente (somente numeros): "));
        if (!receita.cpfValido()) {
            System.out.println("CPF invalido.");
            System.out.println("Venda bloqueada: receita obrigatoria.");
            return false;
        }
        System.out.println("Receita retida na farmacia.");
        return true;
    }
}
