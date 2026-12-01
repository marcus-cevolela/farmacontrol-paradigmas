# 💊 FarmaControl

Sistema de controle de estoque e vendas para farmácia, desenvolvido **duas vezes**: uma em **Python**, no paradigma **estruturado**, e outra em **Java**, no paradigma **orientado a objetos**. As duas versões têm as mesmas funcionalidades, regras e validações, o que permite comparar os paradigmas lado a lado.

Trabalho da **Avaliação A4** da disciplina **Paradigmas de Linguagens de Programação**.

---

## ✨ Funcionalidades

| Opção | O que faz |
|---|---|
| **1 – Cadastrar** | Cadastra um medicamento, validando cada campo (código único, nome, categoria, preço e quantidade) |
| **2 – Listar** | Lista o estoque com alerta de estoque baixo por categoria |
| **3 – Buscar** | Busca um medicamento por **código** ou por **nome** |
| **4 – Vender** | Confere o estoque e exige receita e CPF conforme a categoria |
| **5 – Repor** | Adiciona unidades ao estoque |
| **0 – Sair** | Encerra o programa |

Antes de cadastrar, vender ou repor, o sistema mostra a lista de medicamentos para facilitar a escolha do código. Entradas inválidas (letras no lugar de números, preço com vírgula) são tratadas sem fechar o programa.

## 📋 Regras de negócio

As categorias e regras foram definidas com base na rotina de uma farmácia real.

| Categoria | Exemplo | Na venda | Alerta de estoque |
|---|---|---|---|
| **Venda livre** | Dipirona | Vende direto | abaixo de 10 un. |
| **Antibiótico** | Amoxicilina | Exige **CRM** do médico; a receita fica retida | abaixo de 5 un. |
| **Controlado** | Clonazepam | Exige **CRM** e **CPF** do paciente; a receita fica retida | abaixo de 3 un. |

**Validações**
- **CRM:** somente números, com **4 a 6 dígitos** (formato geral) ou **8 dígitos começando com `52`** (formato do Rio de Janeiro: prefixo 52 + número + dígito verificador).
- **CPF:** 11 dígitos, sem sequências repetidas (ex.: `11111111111`) e com os **dois dígitos verificadores** conferidos.
- Preço maior que zero, quantidade não negativa e venda limitada ao estoque disponível.

O sistema já inicia com três medicamentos cadastrados:

| Código | Medicamento | Categoria | Preço | Estoque |
|---|---|---|---|---|
| 1 | Dipirona | Venda livre | R$ 5,00 | 20 |
| 2 | Amoxicilina | Antibiótico | R$ 25,00 | 10 |
| 3 | Clonazepam | Controlado | R$ 15,00 | 2 |

## 📁 Estrutura do repositório

```
farmacontrol-paradigmas/
├── python-estruturado/
│   └── farmacia.py          # versão estruturada: dados, funções e menu
└── java-oo/
    ├── App.java             # menu e inicialização
    ├── executar.ps1         # script que compila e executa no Windows
    └── classe/
        ├── Medicamento.java # classe abstrata (base)
        ├── VendaLivre.java  # extends Medicamento
        ├── Antibiotico.java # extends Medicamento
        ├── Controlado.java  # extends Medicamento
        ├── Receita.java     # validação de CRM e CPF
        └── Farmacia.java    # estoque e operações
```

## ▶️ Como executar

### Python (paradigma estruturado)
Requer **Python 3.10 ou superior** (por causa do `match/case`).

```bash
cd python-estruturado
python farmacia.py
```

### Java (paradigma orientado a objetos)
Requer **JDK 17 ou superior**.

```bash
cd java-oo
javac -encoding UTF-8 -d out App.java classe/*.java
java -cp out App
```

No Windows, também dá para compilar e executar com o script:

```powershell
cd java-oo
powershell -NoProfile -ExecutionPolicy Bypass -File .\executar.ps1
```

> As mensagens da versão Java são escritas sem acento, porque o terminal do Windows costuma exibir acentos incorretamente em programas Java.

## 🧪 Dados para teste

| Situação | Valor |
|---|---|
| CRM válido (geral) | `123456` |
| CRM válido (RJ) | `52624926` |
| CRM inválido | `12a45` |
| CPF válido | `52998224725` |
| CPF inválido (dígito verificador) | `52998224726` |

> Os números acima são **fictícios** e servem apenas para testes. Não use dados de pessoas reais.

## 🧩 Paradigmas aplicados

### Estruturado (Python)
- **Sem classes:** dados em listas e dicionários, comportamento em funções
- **Sequência, seleção e repetição:** `match/case` e `if`; `while` e `for`
- **Modularização:** uma função por tarefa, com parâmetros e retorno (`buscar_por_codigo`, `validar_cpf`, `vender`...)
- **Constante `CATEGORIAS`:** centraliza o nome, o estoque mínimo e o que cada categoria exige na venda

### Orientado a objetos (Java)
- **Abstração:** `Medicamento` é uma classe abstrata
- **Encapsulamento:** atributos `private`; o estoque só muda por métodos; a `Receita` expõe apenas `crmValido()` e `cpfValido()`
- **Herança:** `VendaLivre`, `Antibiotico` e `Controlado` estendem `Medicamento` e reaproveitam o método `protected lerCampo()`
- **Polimorfismo:** cada categoria implementa `validarVenda()` e `getEstoqueMinimo()`; a `Farmacia` chama esses métodos sem precisar saber a categoria. Também há sobrecarga em `buscar(int)`, `buscar(String)` e `buscar(Scanner)`

### Comparação

| Aspecto | Python estruturado | Java orientado a objetos |
|---|---|---|
| Organização | Funções separadas dos dados | Dados e comportamento juntos nas classes |
| Regra da receita | Consulta a tabela `CATEGORIAS` | Cada subclasse valida a própria venda |
| Nova categoria | Nova linha em `CATEGORIAS` | Nova subclasse de `Medicamento` |
| Proteção dos dados | A lista pode ser alterada por qualquer função | Atributos privados, alterados só por métodos |

## 📝 Padrão de commits

Os commits seguem o [Conventional Commits](https://www.conventionalcommits.org/pt-br/), no formato `tipo(escopo): descrição`. O escopo indica a versão alterada (`python` ou `java`).

```
feat(python): adiciona busca por nome
fix(python): corrige mensagem de estoque vazio
chore(java): organiza classes no pacote classe
```

## 👥 Equipe

| Nome | GitHub |
|---|---|
| Marcus Cevolela | [@marcus-cevolela](https://github.com/marcus-cevolela) |
| Pedro Henrique | [@pedrohenrique-ly](https://github.com/pedrohenrique-ly) |
| Enzo Bentzen | [@enzobentzen](https://github.com/enzobentzen) |
| Marlon Ramos | [@marlonramos-ai](https://github.com/marlonramos-ai) |

**Disciplina:** Paradigmas de Linguagens de Programação
**Professor(a):** Flávio Viola