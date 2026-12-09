estoque = 10
venda = 10

estoque = estoque - venda

if estoque < 0:
    print("Estoque insuficiente")
else:
    print("Venda realizada!")
    print("Estoque atual:", estoque)

# Esperado: Venda realizada! / Estoque atual: 0