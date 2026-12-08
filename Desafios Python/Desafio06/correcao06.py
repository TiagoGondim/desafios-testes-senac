# Desafio 06 – Verificação de senha
# Problema: O sistema deve permitir acesso somente quando a senha digitada for igual à senha cadastrada.

senha_cadastrada = "python123"
senha_digitada = "python123"

if senha_digitada == senha_cadastrada:
    print("Acesso permitido")
else:
    print("Senha incorreta")

# - Pergunta: O sistema está validando corretamente a senha?

# - Resposta: Não. O if usa != no lugar de ==, então a lógica está invertida