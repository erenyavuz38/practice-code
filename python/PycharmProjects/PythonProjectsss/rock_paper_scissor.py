import random

ROCK = 'r'
SCISSOR = 's'
PAPER = 'p'
emojis = {ROCK:'🪨', SCISSOR: '✂️', PAPER: '📃' }
choices = tuple(emojis.keys())

def get_user_choice():
    while True:
        user_choice = input("Rock, paper, or scissor? (r/p/s)  : ").lower()
        if user_choice in choices:
            return user_choice
        else:
            print("Invalid Choice!!!")

def display_choice(choice):
    if choice == ROCK: