# Sistema de Estoque para Farmacia - Java/POO

Implementacao orientada a objetos da proposta da disciplina. Cada medicamento e um objeto; as classes `VendaLivre`, `Antibiotico` e `Controlado` herdam de `Medicamento` e implementam suas regras de validacao da venda. Os parametros dos metodos e construtores estao explicados em comentarios Javadoc no codigo.

## Estrutura

- `App.java`: inicializacao e menu principal.
- `classe/Medicamento.java`: classe base, atributos encapsulados e operacoes de estoque.
- `classe/VendaLivre.java`, `classe/Antibiotico.java` e `classe/Controlado.java`: categorias e regras polimorficas.
- `classe/Receita.java`: dados e validacao dos campos obrigatorios.
- `classe/Farmacia.java`: cadastro, busca, listagem, venda e reposicao.

## Requisitos

JDK 17 ou superior e extensao Extension Pack for Java no VS Code.

## Compilar e executar

Abra `proposta-projeto-farmacia.code-workspace` (na pasta principal da Área de Trabalho) no VS Code. Esse arquivo abre diretamente a pasta Java, onde ficam `App.java`, `classe/` e a configuracao de execucao.

Para compilar e executar pelo terminal, dentro desta pasta, use:

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File .\executar.ps1
```

O script usa um JDK do sistema quando existe; caso contrario, localiza o JDK que vem com a extensao Java do VS Code. A compilacao gera os arquivos em `out/`.

No menu principal, escolha `0` para sair. No submenu de busca, escolha `0` para voltar ao menu anterior. No cadastro, cada campo e validado logo depois de ser digitado; se algum for invalido, o cadastro e cancelado e o programa volta ao menu. O estoque inicia com Dipirona (codigo 1, R$ 5,00, 20 unidades), Amoxicilina (codigo 2, R$ 25,00, 10 unidades) e Clonazepam (codigo 3, R$ 15,00, 2 unidades).

## Regras implementadas

- Venda livre: libera sem receita; alerta abaixo de 10 unidades.
- Antibiotico: exige CRM valido; receita e retida; alerta abaixo de 5 unidades.
- Controlado: exige CRM valido e CPF valido do paciente (o CPF so e pedido se o CRM for valido); receita e retida; alerta abaixo de 3 unidades.
- CRM (somente numeros): de 4 a 6 digitos (formato geral) ou exatamente 8 digitos comecando com `52` (formato do RJ: prefixo 52 + 5 digitos do numero + 1 digito verificador). Apenas o formato e validado; o digito verificador do CRM nao e conferido.
- CPF (somente numeros): exatamente 11 digitos, sem sequencias repetidas (ex: `11111111111`) e com os dois digitos verificadores corretos.
- Preco deve ser maior que zero; quantidade nao pode ser negativa; a venda precisa ter quantidade positiva e nao pode exceder o estoque.

## Verificacao

Os cenarios pedidos na proposta e o retorno dos submenus foram executados. O registro da saida esta em `evidencias-testes.txt`, e o resumo fica em `registro-verificacao.txt`. Para os prints pedidos no trabalho, rode o programa no terminal do VS Code e capture as telas da compilacao e das etapas de teste. A configuracao de execucao do VS Code fica em `.vscode/launch.json`.
