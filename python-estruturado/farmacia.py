# paradigma estruturado
import os

# define cada categoria, seu estoque min e o que precisa na venda
CATEGORIAS = [
    {"codigo": 1, "nome": "Venda livre", "quantidade_minima": 10, "exige_receita": False, "exige_cpf": False},
    {"codigo": 2, "nome": "Antibiótico", "quantidade_minima": 5, "exige_receita": True, "exige_cpf": False},
    {"codigo": 3, "nome": "Controlado", "quantidade_minima": 3, "exige_receita": True, "exige_cpf": True},
]

# define o estoque inicial de medicamentos
estoque = [
    {"codigo": 1, "nome": "Dipirona", "categoria": 1, "preco": 5.00, "quantidade": 20},
    {"codigo": 2, "nome": "Amoxicilina", "categoria": 2, "preco": 25.00, "quantidade": 10},
    {"codigo": 3, "nome": "Clonazepam", "categoria": 3, "preco": 15.00, "quantidade": 2},
]

# busca a categoria pelo codigo e retorna o dicionario dela
def buscar_categoria(codigo):
    for categoria in CATEGORIAS:
        if categoria["codigo"] == codigo:
            return categoria
    return None

# busca o medicamento pelo codigo e retorna o dicionario dele
def buscar_por_codigo(codigo):
    for medicamento in estoque:
        if medicamento["codigo"] == codigo:
            return medicamento
    return None

# mostra os dados de um medicamento e o alerta de estoque se tiver abaixo do min
def exibir_medicamento(medicamento):
    cat = buscar_categoria(medicamento["categoria"])
    
    print(f"Código: {medicamento['codigo']} | Nome: {medicamento['nome']} | Categoria: {cat['nome']} | Preço: R$ {medicamento['preco']:.2f} | Quantidade: {medicamento['quantidade']}")
    
    if medicamento["quantidade"] < cat["quantidade_minima"]:
        print(" ⚠ ATENÇÃO: Estoque abaixo do mínimo!")

# cadastra um novo medicamento no estoque
def cadastrar():
    # verifica se o código já existe
    codigo = int(input("Digite o código do medicamento: "))
    if buscar_por_codigo(codigo) is not None:
        print("Código já cadastrado.")
        return

    # verifica se o nome é válido
    nome = input("Digite o nome do medicamento: ").strip()
    if nome == "":
        print("Nome inválido.")
        return

    # verifica se a categoria é válida
    print("Categorias:")
    for categoria in CATEGORIAS:
        print(f"{categoria['codigo']} - {categoria['nome']}")
    
    categoria_codigo = int(input("Digite o código da categoria: "))
    if buscar_categoria(categoria_codigo) is None:
        print("Categoria inválida.")
        return

    # verifica se o preço é válido
    preco = float(input("Digite o preço do medicamento: "))
    if preco <= 0.0:
        print("Preço inválido.")
        return

    # verifica se a quantidade é válida
    quantidade = int(input("Digite a quantidade em estoque: "))
    if quantidade < 0:
        print("Quantidade inválida.")
        return

    # cria o dicionário do novo medicamento e adiciona ao estoque
    novo_medicamento = {
        "codigo": codigo,
        "nome": nome,
        "categoria": categoria_codigo,
        "preco": preco,
        "quantidade": quantidade
    }

    estoque.append(novo_medicamento)
    print(f"Medicamento {nome} cadastrado com sucesso.")

# lista o estoque
def listar():
    # verifica se o estoque está vazio
    if len(estoque) == 0:
        print("Estoque vazio.")
        return

    # percorre cada item do estoque 
    for medicamento in estoque:
        exibir_medicamento(medicamento)

# busca um medicamento pelo código e exibe seus dados
def buscar():
    codigo = int(input("Digite o código do medicamento: "))
    medicamento = buscar_por_codigo(codigo)

    if medicamento is None:
        print("Medicamento não encontrado.")
    else:
        exibir_medicamento(medicamento)

# repõe unidades no estoque de um medicamento escolhido pelo código
def repor():
    codigo = int(input("Digite o código do medicamento: "))
    medicamento = buscar_por_codigo(codigo)

    if medicamento is None:
        print("Medicamento não encontrado.")
        return

    quantidade = int(input("Digite a quantidade a repor: "))

    if quantidade <= 0:
        print("Quantidade inválida.")
        return
    
    medicamento["quantidade"] += quantidade
    print(f"Repostas {quantidade} unidades de {medicamento['nome']}. Estoque atual: {medicamento['quantidade']}")

# PROGRAMA PRINCIPAL
opcao = -1

while opcao != 0:
    os.system("cls")

    print("""
=-=-= FarmaControl =-=-=
[1] Cadastrar
[2] Listar
[3] Buscar
[4] Vender
[5] Repor
[0] Sair
        """)

    opcao = int(input("Escolha uma opção: "))

    match opcao:
        case 1:
            cadastrar()
        case 2:
            listar()
        case 3:
            buscar()
        case 4:
            print("Vender medicamento")
        case 5:
            repor()
        case 0:
            print("Sair")
        case _:
            print("Opção inválida")

    input("\nPressione ENTER para continuar...")