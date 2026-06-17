# Hangmen

Hangmen is a game, that can be played via the command line. The goal is to find out the correct word withhin the first 11 guesses. Otherwise the stick figure will die

---

## Build with
- Java

## Features
- Java classes for reading input from the command line, comparing the letters to the current word and the game logic
- a file with all possible words where one is randomly selected from

## Installation Guide
1. open the hangmen.zip file in IntelliJ
2. modify the run configuration with the relative path to the word.txt file
3. Start the programm with the play button and interact with the game over the command line

## How to Play
1. start the game
2. Guess your fist character
3. Figure out the correct word

## Classes
- **Gallows.java**: class that generated an ASCII art gallow with a stick figure. The gallow is created one character after the other every time the player guesses a wrong character.

- **GameInteraction.java**: class that askes the player for a new character and checks if it's correct or not. Also prints how many guesses are left before the player looses.

- **GameLogic.java**: starts the game, prints the word with the yet missing characters as a underline. Adds the correct characters to the word after they've been guessed. Prints out an error-message if the guess was wrong.

- **Words.java**: class that reads the words from the words.txt file, shuffles them and selects the first one to be the current word.

- **Hangmen.java**: main class that starts the programm and catches errors if the word-filename is wrong, the file does not exist, is empty or currupt.

## Author
Michaela Hofer, 2026


# Uebung
- Exercise[1 Part1](exercise1_part1.md) 
- Exercise[1 Part2](exercise1_part2.md) : description of basic git commands, git status changes
- Exercise[1 Part3](exercise1_part3.md) : short description over a GitHub Project (Focus to-do)
![Exercise1 project-branch](./resources/images/ex1_1.png)
- Exercise[2](exercise2.md)
- Template Log[Template Log](src/main/resources/log4j2.xml.template)

### Author:
- [Michaela Hofer Github](https://github.com/MichaelaHofer1)
- [Campus02](https://www.campus02.at/)

