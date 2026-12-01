# FarmaControl - Sistema de Estoque para Farmácia
# Paradigma Estruturado (Python)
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

# pede um número inteiro e repete a pergunta até o usuário digitar um valor válido
def ler_inteiro(mensagem):
    while True:
        # tenta converter o texto digitado para inteiro
        try:
            return int(input(mensagem))
        # se não for um inteiro, avisa e pergunta de novo
        except ValueError:
            print("Valor inválido. Digite um número inteiro.")

# pede um número decimal e repete até o valor ser válido
def ler_decimal(mensagem):
    while True:
        # troca a vírgula por ponto e tenta converter para decimal
        try:
            texto = input(mensagem).replace(",", ".")
            return float(texto)
        # se não for um número, avisa e pergunta de novo
        except ValueError:
            print("Valor inválido. Digite um número (ex: 15.50).")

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

# busca o medicamento pelo nome (ignorando maiúsculas/minúsculas e espaços nas pontas) e retorna o dicionario dele
def buscar_por_nome(nome):
    for medicamento in estoque:
        if medicamento["nome"].strip().lower() == nome.strip().lower():
            return medicamento
    return None

# mostra os dados de um medicamento e o alerta de estoque se tiver abaixo do min
def exibir_medicamento(medicamento):
    cat = buscar_categoria(medicamento["categoria"])
    
    print(f"Código: {medicamento['codigo']} | Nome: {medicamento['nome']} | Categoria: {cat['nome']} | Preço: R$ {medicamento['preco']:.2f} | Quantidade: {medicamento['quantidade']}")
    
    if medicamento["quantidade"] < cat["quantidade_minima"]:
        print(" ⚠ ATENÇÃO: Estoque abaixo do mínimo!")

# valida o formato do CRM (somente dígitos) e retorna True se for válido
def validar_crm(crm):
    # o CRM precisa ter só dígitos
    if not crm.isdigit():
        return False

    # formato geral de 4 a 6 dígitos
    if len(crm) >= 4 and len(crm) <= 6:
        return True

    # formato do RJ 8 dígitos começando com 52
    if len(crm) == 8 and crm.startswith("52"):
        return True

    # qualquer outro formato é inválido
    return False

# pede o CRM se a categoria exigir receita e retorna True se a venda pode seguir
def pedir_receita(categoria):
    if categoria["exige_receita"]:
        print(" ⚠ Este medicamento exige receita médica.")
        crm = input("Digite o CRM do médico (somente números, ex: 123456 ou 52624926): ").strip()

        # valida o formato do CRM
        if not validar_crm(crm):
            print("CRM inválido.")
            return False
    return True

# valida o CPF, confere o formato, recusa sequências repetidas e calcula os dois dígitos verificadores. retorna True se o CPF for válido
def validar_cpf(cpf):
    # o CPF precisa ter exatamente 11 números
    if not cpf.isdigit() or len(cpf) != 11:
        return False

    # recusa sequências com todos os dígitos iguais
    if cpf == cpf[0] * 11:
        return False

    # primeiro digito verificador
    soma = 0
    for i in range(9):
        soma += int(cpf[i]) * (10 - i)

    resto = soma % 11
    if resto < 2:
        digito1 = 0
    else:
        digito1 = 11 - resto

    # compara o dígito calculado com o 10º dígito do CPF
    if digito1 != int(cpf[9]):
        return False

    # segundo digito verificador
    soma = 0
    for i in range(10):
        soma += int(cpf[i]) * (11 - i)

    resto = soma % 11
    if resto < 2:
        digito2 = 0
    else:
        digito2 = 11 - resto

    if digito2 != int(cpf[10]):
        return False

    return True

# pede o CPF do paciente se a categoria exigir e retorna True se a venda pode seguir
def pedir_cpf(categoria):
    if categoria["exige_cpf"]:
        print(" ⚠ Este medicamento exige CPF do paciente.")
        cpf = input("Digite o CPF do paciente (somente números): ").strip()

        # valida o formato e os dígitos verificadores do CPF
        if not validar_cpf(cpf):
            print("CPF inválido.")
            return False
    return True

# FUNCOES DO MENU
# cadastra um novo medicamento no estoque
def cadastrar():
    # verifica se o código é positivo
    codigo = ler_inteiro("Digite o código do medicamento: ")
    if codigo <= 0:
        print("Código inválido.")
        return

    # verifica se o código já existe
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
    
    categoria_codigo = ler_inteiro("Digite o código da categoria: ")
    if buscar_categoria(categoria_codigo) is None:
        print("Categoria inválida.")
        return

    # verifica se o preço é maior que zero (escrito assim para recusar também o "nan")
    preco = ler_decimal("Digite o preço do medicamento: ")
    if not preco > 0:
        print("Preço inválido.")
        return

    # verifica se a quantidade é válida
    quantidade = ler_inteiro("Digite a quantidade em estoque: ")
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

# mostra o submenu de busca e procura um medicamento pelo código ou pelo nome
def buscar():
    print("1 - Buscar por código | 2 - Buscar por nome | 0 - Voltar ao menu anterior")
    tipo = ler_inteiro("Opção: ")

    # escolhe o tipo de busca conforme a opção
    match tipo:
        case 0:
            return
        case 1:
            codigo = ler_inteiro("Digite o código do medicamento: ")
            medicamento = buscar_por_codigo(codigo)
        case 2:
            nome = input("Digite o nome do medicamento: ")
            medicamento = buscar_por_nome(nome)
        case _:
            print("Opção inválida.")
            return

    # mostra o resultado da busca
    if medicamento is None:
        print("Medicamento não encontrado.")
    else:
        exibir_medicamento(medicamento)

# vende um medicamento, validando estoque, receita e CPF conforme a categoria
def vender():
    # busca o medicamento pelo código
    codigo = ler_inteiro("Digite o código do medicamento: ")
    medicamento = buscar_por_codigo(codigo)

    if medicamento is None:
        print("Medicamento não encontrado.")
        return

    categoria = buscar_categoria(medicamento["categoria"])

    # verifica se a quantidade é válida e se há estoque suficiente
    quantidade = ler_inteiro("Digite a quantidade a vender: ")
    
    if quantidade <= 0:
        print("Quantidade inválida.")
        return
    
    if quantidade > medicamento["quantidade"]:
        print("Quantidade insuficiente em estoque.")
        return

    # pede receita e CPF conforme a categoria e bloqueia se faltar algum
    if not pedir_receita(categoria) or not pedir_cpf(categoria):
        print("Venda bloqueada: receita obrigatória.")
        return

    # avisa que a receita fica retida
    if categoria["exige_receita"]:
        print("Receita retida na farmácia.")

    # dá baixa no estoque e mostra o total da venda
    medicamento["quantidade"] -= quantidade
    total = quantidade * medicamento["preco"]
    print(f"Venda realizada. Total: R$ {total:.2f}. Estoque atual: {medicamento['quantidade']}")

# repõe unidades no estoque de um medicamento escolhido pelo código
def repor():
    codigo = ler_inteiro("Digite o código do medicamento: ")
    medicamento = buscar_por_codigo(codigo)

    if medicamento is None:
        print("Medicamento não encontrado.")
        return

    quantidade = ler_inteiro("Digite a quantidade a repor: ")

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

    opcao = ler_inteiro("Escolha uma opção: ")

    match opcao:
        case 1:
            print("Medicamentos já cadastrados:")
            listar()
            cadastrar()
        case 2:
            listar()
        case 3:
            buscar()
        case 4:
            print("Escolha o medicamento a vender:")
            listar()
            vender()
        case 5:
            print("Escolha o medicamento a repor:")
            listar()
            repor()
        case 0:
            print("Saindo...")
        case _:
            print("Opção inválida")

    # pausa antes de voltar ao menu, exceto ao sair
    if opcao != 0:
        input("\nPressione ENTER para continuar...")