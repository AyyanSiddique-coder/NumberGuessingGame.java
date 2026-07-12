# NumberGuessingGame.java
# Number Guessing Game (Java)

A simple console-based game where the computer picks a random number and you try to guess it. The program tells you whether your guess is too high or too low, and keeps score across multiple rounds.

## How It Works

1. The program picks a random number between **1 and 100**.
2. You type in a guess.
3. The program tells you if your guess is **too high**, **too low**, or **correct**.
4. You keep guessing until you either find the number or run out of attempts.
5. After each round, you can choose to play again. Your score carries over across rounds.

## Features

| Feature | Description |
|---|---|
| Random number generation | Uses Java's `Random` class to pick a number between 1–100 |
| Guess feedback | Tells you "too high" or "too low" after every guess |
| Input validation | Rejects non-numbers and guesses outside the valid range, and re-prompts |
| Limited attempts | You get 7 attempts per round (configurable) |
| Multiple rounds | Play as many rounds as you like |
| Scoring | Fewer attempts = more points. A running total is shown after each round and a final summary at the end |

## Requirements

- Java Development Kit (JDK) 8 or later installed on your computer.
- Check your version with:
  ```
  java -version
  ```

## How to Run

1. Download `NumberGuessingGame.java`.
2. Open a terminal / command prompt in the folder containing the file.
3. Compile the program:
   ```
   javac NumberGuessingGame.java
   ```
4. Run the compiled program:
   ```
   java NumberGuessingGame
   ```

## Example Gameplay

```
=================================
   WELCOME TO GUESS THE NUMBER
=================================

===== Round 1 =====
I'm thinking of a number between 1 and 100. You have 7 attempts.
Enter your guess: 50
Too high! Attempts left: 6
Enter your guess: 25
Too low! Attempts left: 5
Enter your guess: 37
Correct! The number was 37. You got it in 3 attempt(s).
Points earned this round: 50
Current total score: 50
Would you like to play another round? (y/n): n

===== Game Over =====
Rounds played: 1
Rounds won:    1
Final score:   50
Thanks for playing!
```

## Customizing the Game

Open `NumberGuessingGame.java` and adjust these constants near the top of the class:

```java
private static final int MIN_RANGE = 1;      // lowest possible number
private static final int MAX_RANGE = 100;    // highest possible number
private static final int MAX_ATTEMPTS = 7;   // attempts allowed per round
```

Changing these values lets you make the game easier, harder, or cover a different number range.

## Code Structure

- **`main`** – runs the overall game loop (welcome message, rounds, final summary).
- **`playRound`** – handles the guessing logic for a single round.
- **`readValidGuess`** – reads and validates a single guess from the user.
- **`askYesNo`** – handles the "play again?" prompt.
- **`RoundResult`** – a small helper class that stores whether a round was won and how many points it earned.

## Key Concepts Demonstrated

- `Random` class for random number generation
- `Scanner` for reading user input
- `while` loops for repeated guessing and multiple rounds
- `if` / `else` conditionals for guess feedback
- Basic input validation and error handling (`try` / `catch` with `NumberFormatException`)
