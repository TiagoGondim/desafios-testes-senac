# Desafio 05 – Cálculo de idade
# Problema: O sistema deve calcular quantos anos uma pessoa tem.

ano_atual = 2026
ano_nascimento = 2000

idade = ano_atual - ano_nascimento
print("Sua idade é:", idade)

# - Pergunta: O resultado representa corretamente a idade da pessoa?

# - Resposta: Não. O código original apresenta um erro na ordem da subtração (ano_nascimento - ano_atual), o que gera uma idade negativa.