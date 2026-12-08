# Desafio 08 – Contagem de produtos
# Problema: O sistema deve contar quantos produtos custam mais de R$ 50.

precos = [25, 60, 80, 40, 100, 35]
quantidade = 0

for preco in precos:
    if preco > 50:
        quantidade += 1

print("Produtos acima de R$ 50,00:", quantidade)

# - Pergunta: O programa está contando os produtos ou acumulando seus valores?

# - Resposta: Está acumulando os valores. A linha quantidade = quantidade + preco soma o preço de cada produto acima de 50.