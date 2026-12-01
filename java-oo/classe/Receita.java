// Define o pacote Java ao qual esta classe pertence.
package classe;

// ENCAPSULAMENTO: os dados da receita ficam privados; quem usa a classe
// so consulta crmValido() e cpfValido(), sem acessar os atributos diretamente.
// Declara a classe que reúne dados e comportamentos relacionados.
public class Receita {
    // Guarda o registro profissional do médico. final impede que o valor seja substituído.
    private final String crm;
    // Guarda o CPF do paciente. Começa vazio e só é preenchido quando a categoria exige CPF.
    private String cpfPaciente = "";

    /**
     * Cria a receita com o CRM do medico. O CPF do paciente e informado
     * depois, com informarCpf(), apenas pelas categorias que o exigem.
     * @param crm registro profissional do medico, somente numeros
     */
    // Declara o construtor que recebe e prepara os dados da receita.
    public Receita(String crm) {
        // Armazena o valor recebido no atributo deste objeto.
        this.crm = crm == null ? "" : crm.trim();
    // Fecha o bloco de código atual.
    }

    /**
     * Registra o CPF do paciente na receita.
     * @param cpfPaciente CPF do paciente, somente numeros
     */
    // ENCAPSULAMENTO: o CPF só entra na receita por este método.
    public void informarCpf(String cpfPaciente) {
        // Armazena o valor recebido no atributo deste objeto.
        this.cpfPaciente = cpfPaciente == null ? "" : cpfPaciente.trim();
    // Fecha o bloco de código atual.
    }

    /**
     * Valida o formato do CRM (somente digitos). Aceita dois formatos:
     * geral (outros estados), de 4 a 6 digitos, ex: 123456; e Rio de Janeiro,
     * exatamente 8 digitos comecando com "52" (prefixo 52 do RJ + 5 digitos do
     * numero + 1 digito verificador), ex: 52624926. O digito verificador do CRM
     * nao e conferido, porque o calculo nao e publico.
     * @return true quando o CRM esta em um dos formatos aceitos
     */
    // Verifica se o CRM está no formato geral ou no formato do RJ.
    public boolean crmValido() {
        // O CRM precisa ter só dígitos.
        if (!somenteDigitos(crm)) return false;
        // Formato geral: de 4 a 6 dígitos.
        if (crm.length() >= 4 && crm.length() <= 6) return true;
        // Formato do RJ: 8 dígitos começando com 52.
        if (crm.length() == 8 && crm.startsWith("52")) return true;
        // Qualquer outro formato é inválido.
        return false;
    // Fecha o bloco de código atual.
    }

    /**
     * Valida o CPF: exige 11 digitos, recusa sequencias repetidas
     * (ex: 11111111111) e confere os dois digitos verificadores.
     * @return true quando o CPF e valido
     */
    // Verifica o formato e os dígitos verificadores do CPF.
    public boolean cpfValido() {
        // O CPF precisa ter exatamente 11 números.
        if (!somenteDigitos(cpfPaciente) || cpfPaciente.length() != 11) return false;
        // Recusa sequências com todos os dígitos iguais.
        if (cpfPaciente.equals(String.valueOf(cpfPaciente.charAt(0)).repeat(11))) return false;

        // Primeiro dígito verificador: multiplica os 9 primeiros dígitos
        // pelos pesos 10, 9, ..., 2 e soma tudo.
        int soma = 0;
        // Percorre os 9 primeiros dígitos do CPF.
        for (int i = 0; i < 9; i++) {
            // Converte o caractere em número e acumula o produto pelo peso.
            soma += (cpfPaciente.charAt(i) - '0') * (10 - i);
        // Fecha o bloco de código atual.
        }
        // Calcula o dígito a partir do resto da divisão por 11.
        int digito1 = calcularDigito(soma);
        // Compara o dígito calculado com o 10º dígito do CPF.
        if (digito1 != cpfPaciente.charAt(9) - '0') return false;

        // Segundo dígito verificador: multiplica os 10 primeiros dígitos
        // (já com o primeiro verificador) pelos pesos 11, 10, ..., 2 e soma tudo.
        soma = 0;
        // Percorre os 10 primeiros dígitos do CPF.
        for (int i = 0; i < 10; i++) {
            // Converte o caractere em número e acumula o produto pelo peso.
            soma += (cpfPaciente.charAt(i) - '0') * (11 - i);
        // Fecha o bloco de código atual.
        }
        // Calcula o dígito a partir do resto da divisão por 11.
        int digito2 = calcularDigito(soma);
        // Compara o dígito calculado com o 11º dígito do CPF.
        return digito2 == cpfPaciente.charAt(10) - '0';
    // Fecha o bloco de código atual.
    }

    /**
     * Calcula um digito verificador do CPF a partir da soma ponderada.
     * @param soma soma dos digitos multiplicados pelos pesos
     * @return 0 quando o resto da divisao por 11 e menor que 2; senao, 11 - resto
     */
    // Aplica a regra do resto da divisão por 11 usada no CPF.
    private int calcularDigito(int soma) {
        // Guarda o resto da divisão da soma por 11.
        int resto = soma % 11;
        // Devolve 0 se o resto for menor que 2; senão, 11 - resto.
        return resto < 2 ? 0 : 11 - resto;
    // Fecha o bloco de código atual.
    }

    /**
     * Verifica se o texto tem pelo menos um caractere e so contem digitos.
     * @param texto valor que sera conferido
     * @return true quando todos os caracteres sao digitos de 0 a 9
     */
    // Confere se o texto não está vazio e tem apenas dígitos.
    private boolean somenteDigitos(String texto) {
        // Texto vazio não é considerado numérico.
        if (texto.isEmpty()) return false;
        // Percorre cada caractere do texto.
        for (int i = 0; i < texto.length(); i++) {
            // Verifica se o caractere está fora do intervalo de 0 a 9.
            if (texto.charAt(i) < '0' || texto.charAt(i) > '9') return false;
        // Fecha o bloco de código atual.
        }
        // Devolve o resultado e encerra a execução deste método.
        return true;
    // Fecha o bloco de código atual.
    }
// Fecha o bloco de código atual.
}
