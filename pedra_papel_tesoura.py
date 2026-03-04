
import random

opcoes = ["pedra", "papel", "tesoura"]


while True:
    jogador = input("Digite (pedra, papel, tesoura) ou digite 'sair' para encerrar o programa: ")

    if jogador == 'sair':
        print("Encerrando o programa!")
        break

    if jogador not in opcoes:
        print("Opções inálidas! Tente novamente...")
        continue

    computador = random.choice(opcoes)

    print(f"Computador escolheu: {computador}")

    if jogador == computador:
        print("Deu empate! Jogue novamente")
    elif jogador == "pedra" and computador == "tesoura" or jogador == "papel" and computador == "pedra" or jogador == "pedra" and computador == "tesoura":
        print("Parabéns! Você venceu!")
    else:
        print("Puta queeeeeeol pariu... Você perdeu! tente novamente...")

