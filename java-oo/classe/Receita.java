package classe;

// guarda os dados da receita e valida o CRM e o CPF
public class Receita {
    // dados privados: de fora só dá pra perguntar se são válidos
    private final String crm;
    private String cpfPaciente = "";

    // a receita começa só com o CRM
    public Receita(String crm) {
        this.crm = crm == null ? "" : crm.trim();
    }

    // o CPF entra depois, só nos controlados
    public void informarCpf(String cpfPaciente) {
        this.cpfPaciente = cpfPaciente == null ? "" : cpfPaciente.trim();
    }

    // CRM: 4 a 6 dígitos, ou 8 dígitos começando com 52 (formato do RJ)
    public boolean crmValido() {
        if (!somenteDigitos(crm)) return false;
        if (crm.length() >= 4 && crm.length() <= 6) return true;
        if (crm.length() == 8 && crm.startsWith("52")) return true;
        return false;
    }

    // CPF: 11 dígitos, sem sequência repetida e com os dois dígitos verificadores certos
    public boolean cpfValido() {
        if (!somenteDigitos(cpfPaciente) || cpfPaciente.length() != 11) return false;
        if (cpfPaciente.equals(String.valueOf(cpfPaciente.charAt(0)).repeat(11))) return false;

        // primeiro dígito verificador: multiplica os 9 primeiros dígitos pelos pesos de 10 a 2
        int soma = 0;
        for (int i = 0; i < 9; i++) {
            soma += (cpfPaciente.charAt(i) - '0') * (10 - i);
        }
        int digito1 = calcularDigito(soma);
        if (digito1 != cpfPaciente.charAt(9) - '0') return false;

        // segundo dígito verificador: multiplica os 10 primeiros dígitos pelos pesos de 11 a 2
        soma = 0;
        for (int i = 0; i < 10; i++) {
            soma += (cpfPaciente.charAt(i) - '0') * (11 - i);
        }
        int digito2 = calcularDigito(soma);
        return digito2 == cpfPaciente.charAt(10) - '0';
    }

    // se o resto for menor que 2 o dígito é 0, senão é 11 - resto
    private int calcularDigito(int soma) {
        int resto = soma % 11;
        return resto < 2 ? 0 : 11 - resto;
    }

    // confere se o texto tem só números
    private boolean somenteDigitos(String texto) {
        if (texto.isEmpty()) return false;
        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) < '0' || texto.charAt(i) > '9') return false;
        }
        return true;
    }
}
