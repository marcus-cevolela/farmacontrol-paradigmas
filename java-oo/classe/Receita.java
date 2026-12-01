// Define o pacote Java ao qual esta classe pertence.
package classe;

// Declara a classe que reúne dados e comportamentos relacionados.
public class Receita {
    // Guarda o nome do médico informado. final impede que o valor seja substituído.
    private final String medico;
    // Guarda o registro profissional do médico. final impede que o valor seja substituído.
    private final String crm;
    // Guarda o CPF do paciente. final impede que o valor seja substituído.
    private final String cpfPaciente;

    /**
     * Guarda os dados informados para a receita da venda.
     * @param medico nome do medico responsavel
     * @param crm registro profissional do medico
     * @param cpfPaciente CPF do paciente; pode ficar vazio para antibioticos
     */
    // Declara o construtor que recebe e prepara os dados da receita.
    public Receita(String medico, String crm, String cpfPaciente) {
        // Armazena o valor recebido no atributo deste objeto.
        this.medico = medico == null ? "" : medico.trim();
        // Armazena o valor recebido no atributo deste objeto.
        this.crm = crm == null ? "" : crm.trim();
        // Armazena o valor recebido no atributo deste objeto.
        this.cpfPaciente = cpfPaciente == null ? "" : cpfPaciente.trim();
    // Fecha o bloco de código atual.
    }

    // Verifica se o nome do médico e o CRM foram informados.
    public boolean temMedico() { return !medico.isBlank() && !crm.isBlank(); }
    // Verifica se o CPF do paciente foi informado.
    public boolean temCpf() { return !cpfPaciente.isBlank(); }
// Fecha o bloco de código atual.
}
