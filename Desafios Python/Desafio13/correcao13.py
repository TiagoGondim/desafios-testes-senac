# Desafio 13 – Controle de estoque
# Problema: O sistema deveria diminuir o estoque após uma venda.

estoque = 10
venda = 4

estoque = estoque - venda

if estoque < 0:
    print("Estoque insuficiente")
else:
    print("Venda realizada!")
    print("Estoque atual:", estoque)

# - Pergunta: (se o professor tiver uma pergunta nesse desafio, cola aqui)

# - Resposta: A linha estoque = estoque + venda soma a venda ao estoque, e o certo é subtrair.