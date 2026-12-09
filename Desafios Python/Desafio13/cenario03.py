estoque = 100
venda = 25

estoque = estoque - venda

if estoque < 0:
    print("Estoque insuficiente")
else:
    print("Venda realizada!")
    print("Estoque atual:", estoque)
# Esperado: Venda realizada! / Estoque atual: 75