estoque = 5
venda = 8

estoque = estoque - venda

if estoque < 0:
    print("Estoque insuficiente")
else:
    print("Venda realizada!")
    print("Estoque atual:", estoque)

# Esperado: Estoque insuficiente