package classe;

import java.util.ArrayList;
import java.util.Scanner;

// guarda a lista de medicamentos e faz as operações do menu
public class Farmacia {
    // lista com objetos das três categorias
    private final ArrayList<Medicamento> estoque = new ArrayList<>();

    // usado no App pra cadastrar os medicamentos iniciais
    public void adicionarMedicamento(Medicamento medicamento) {
        estoque.add(medicamento);
    }

    // busca pelo código e retorna o medicamento (ou null)
    public Medicamento buscar(int codigo) {
        for (Medicamento medicamento : estoque) {
            if (medicamento.getCodigo() == codigo) return medicamento;
        }
        return null;
    }

    // busca pelo nome, ignorando maiúsculas/minúsculas (sobrecarga do buscar)
    public Medicamento buscar(String nome) {
        for (Medicamento medicamento : estoque) {
            if (medicamento.getNome().equalsIgnoreCase(nome.trim())) return medicamento;
        }
        return null;
    }

    // pede os dados de um novo medicamento e valida cada um logo depois de ler
    public void cadastrar(Scanner entrada) {
        int codigo = lerInteiro(entrada, "Digite o codigo do medicamento: ");
        // verifica se o código já existe ou é inválido
        if (buscar(codigo) != null) {
            System.out.println("Codigo ja cadastrado.");
            return;
        }
        if (codigo <= 0) {
            System.out.println("Codigo invalido.");
            return;
        }

        // verifica se o nome é válido
        System.out.print("Digite o nome do medicamento: ");
        String nome = entrada.nextLine().trim();
        if (nome.isEmpty()) {
            System.out.println("Nome invalido.");
            return;
        }

        // verifica se a categoria é válida
        System.out.println("Categorias:");
        System.out.println("1 - Venda livre");
        System.out.println("2 - Antibiotico");
        System.out.println("3 - Controlado");
        int categoria = lerInteiro(entrada, "Digite o codigo da categoria: ");
        if (categoria < 1 || categoria > 3) {
            System.out.println("Categoria invalida.");
            return;
        }

        // verifica se o preço é maior que zero
        double preco = lerDouble(entrada, "Digite o preco do medicamento: ");
        if (!Double.isFinite(preco) || preco <= 0) {
            System.out.println("Preco invalido.");
            return;
        }

        // verifica se a quantidade é válida
        int quantidade = lerInteiro(entrada, "Digite a quantidade em estoque: ");
        if (quantidade < 0) {
            System.out.println("Quantidade invalida.");
            return;
        }
        // cria o objeto da categoria escolhida e adiciona ao estoque
        Medicamento medicamento = switch (categoria) {
            case 1 -> new VendaLivre(codigo, nome, preco, quantidade);
            case 2 -> new Antibiotico(codigo, nome, preco, quantidade);
            default -> new Controlado(codigo, nome, preco, quantidade);
        };
        estoque.add(medicamento);
        System.out.println("Medicamento " + nome + " cadastrado com sucesso.");
    }

    // lista o estoque
    public void listar() {
        if (estoque.isEmpty()) {
            System.out.println("Estoque vazio.");
            return;
        }
        for (Medicamento medicamento : estoque) medicamento.exibir();
    }

    // mostra o submenu de busca e procura pelo código ou pelo nome
    public void buscar(Scanner entrada) {
        System.out.println("1 - Buscar por codigo | 2 - Buscar por nome | 0 - Voltar ao menu anterior");
        int tipo = lerInteiro(entrada, "Opcao: ");
        Medicamento medicamento;
        if (tipo == 0) {
            return;
        } else if (tipo == 1) {
            medicamento = buscar(lerInteiro(entrada, "Codigo: "));
        } else if (tipo == 2) {
            System.out.print("Nome: ");
            medicamento = buscar(entrada.nextLine());
        } else {
            System.out.println("Opcao invalida.");
            return;
        }
        if (medicamento == null) System.out.println("Medicamento nao encontrado.");
        else medicamento.exibir();
    }

    // vende um medicamento, validando estoque e receita conforme a categoria
    public void vender(Scanner entrada) {
        int codigo = lerInteiro(entrada, "Digite o codigo do medicamento: ");
        Medicamento medicamento = buscar(codigo);
        if (medicamento == null) {
            System.out.println("Medicamento nao encontrado.");
            return;
        }
        // verifica se a quantidade é válida e se há estoque suficiente
        int unidades = lerInteiro(entrada, "Digite a quantidade a vender: ");
        if (unidades <= 0) {
            System.out.println("Quantidade invalida.");
            return;
        }
        if (unidades > medicamento.getQuantidade()) {
            System.out.println("Quantidade insuficiente em estoque.");
            return;
        }
        // polimorfismo: cada categoria valida a venda do seu jeito
        if (!medicamento.validarVenda(entrada)) return;
        // dá baixa no estoque e mostra o total da venda
        medicamento.baixarEstoque(unidades);
        System.out.printf("Venda realizada. Total: R$ %.2f. Estoque atual: %d%n",
                medicamento.getPreco() * unidades, medicamento.getQuantidade());
    }

    // repõe unidades no estoque de um medicamento escolhido pelo código
    public void repor(Scanner entrada) {
        int codigo = lerInteiro(entrada, "Digite o codigo do medicamento: ");
        Medicamento medicamento = buscar(codigo);
        if (medicamento == null) {
            System.out.println("Medicamento nao encontrado.");
            return;
        }
        int unidades = lerInteiro(entrada, "Digite a quantidade a repor: ");
        if (!medicamento.reporEstoque(unidades)) {
            System.out.println("Quantidade invalida.");
            return;
        }
        System.out.printf("Repostas %d unidades de %s. Estoque atual: %d%n",
                unidades, medicamento.getNome(), medicamento.getQuantidade());
    }

    // pede um número inteiro e repete até o valor ser válido
    private int lerInteiro(Scanner entrada, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try { return Integer.parseInt(entrada.nextLine().trim()); }
            catch (NumberFormatException erro) { System.out.println("Valor invalido. Digite um numero inteiro."); }
        }
    }

    // pede um número decimal e repete até o valor ser válido; aceita vírgula ou ponto
    private double lerDouble(Scanner entrada, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try { return Double.parseDouble(entrada.nextLine().trim().replace(',', '.')); }
            catch (NumberFormatException erro) { System.out.println("Valor invalido. Digite um numero (ex: 15.50)."); }
        }
    }
}
