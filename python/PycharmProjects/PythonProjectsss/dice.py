import random

while True:
    choice = input('roll the dice (y/n): ').lower()
    if choice == 'y':
        dice1 = random.randint(1, 6)
        dice2 = random.randint(1, 6)
        print(f'you rolled {dice1} and {dice2}')
    elif choice == 'n':
        print('Bye!')
        break
    else:
        print("Invalid Values!!!")
