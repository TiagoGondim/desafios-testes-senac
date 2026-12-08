
precos = [50, 51, 49]
quantidade = 0

for preco in precos:
    if preco > 50:
        quantidade += 1

print("Produtos acima de R$ 50,00:", quantidade)

# - Resposta:s 1 (só o de 51 conta, o de 50 não é "maior que 50")
