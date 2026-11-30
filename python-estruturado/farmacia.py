# paradigma estruturado
import os

# define cada categoria e seu estoque minimo
CATEGORIAS = [
    {"codigo": 1, "nome": "Venda livre", "quantidade_minima": 10},
    {"codigo": 2, "nome": "Antibiótico", "quantidade_minima": 5},
    {"codigo": 3, "nome": "Controlado", "quantidade_minima": 3},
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

# mostra os dados de um medicametno e o alerta de estoque se tiver abaixo do min
def exibir_medicamento(medicamento):
    cat = buscar_categoria(medicamento["categoria"])
    
    print(f"Código: {medicamento['codigo']} | Nome: {medicamento['nome']} | Categoria: {cat['nome']} | Preço: R$ {medicamento['preco']:.2f} | Quantidade: {medicamento['quantidade']}")
    
    if medicamento["quantidade"] < cat["quantidade_minima"]:
        print(" ⚠ ATENÇÃO: Estoque abaixo do mínimo!")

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
            print("Cadastrar medicamento")
        case 2:
            listar()
        case 3:
            buscar()
        case 4:
            print("Vender medicamento")
        case 5:
            print("Repor medicamento")
        case 0:
            print("Sair")
        case _:
            print("Opção inválida")

    input("\nPressione ENTER para continuar...")