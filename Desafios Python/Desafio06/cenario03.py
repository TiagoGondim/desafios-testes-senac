senha_cadastrada = "python123"
senha_digitada = "Python123"

if senha_digitada == senha_cadastrada:
    print("Acesso permitido")
else:
    print("Senha incorreta")

# - Resposta: Por mais que a senha esteja parecida, o código interpreta o "P" maísculo, como diferente da senha cadastrada.