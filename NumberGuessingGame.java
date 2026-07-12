package CEP_TH;
    import java.util.*;
    public class NumberGuessingGame {

        private static final int MIN = 0;
        private static final int MAX = 1000;
        private static final int MAX_GUESSES = 10;
        private static final int MAX_WARNINGS = 1;

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            Random random = new Random();

            int secretNumber = random.nextInt(MAX - MIN + 1) + MIN;
            int guessesLeft = MAX_GUESSES;
            int warnings = MAX_WARNINGS;
            List<Integer> guessedNumbers = new ArrayList<>();
            boolean won = false;

            System.out.println("╔══════════════════════════════════════════╗");
            System.out.println("║     Welcome to the Number Guessing Game! ║");
            System.out.println("╚══════════════════════════════════════════╝");
            System.out.printf("I am thinking of a number between %d and %d%n", MIN, MAX);
            System.out.printf("You have %d warning(s).%n", warnings);

            while (guessesLeft > 0) {
                System.out.println("────────────────────────────────────────────");
                System.out.printf("You have %d guess(es) left.%n", guessesLeft);

                // Display previously guessed numbers
                System.out.print("Guessed numbers: ");
                if (guessedNumbers.isEmpty()) {
                    System.out.println("(none)");
                } else {
                    for (int i = 0; i < guessedNumbers.size(); i++) {
                        System.out.print(guessedNumbers.get(i));
                        if (i < guessedNumbers.size() - 1) System.out.print(", ");
                    }
                    System.out.println();
                }

                System.out.print("Please guess a number: ");
                String input = scanner.nextLine().trim();

                // Validate: must be a valid integer
                if (!isValidInteger(input)) {
                    System.out.printf("Oops! '%s' is not a valid number.%n", input);
                    if (warnings > 0) {
                        warnings--;
                        System.out.printf("Warning! You now have %d warning(s) left.%n", warnings);
                    } else {
                        guessesLeft--;
                        System.out.println("No warnings left — you lose a guess!");
                    }
                    continue;
                }

                int guess = Integer.parseInt(input);

                // Validate: within range
                if (guess < MIN || guess > MAX) {
                    System.out.printf("Oops! Please guess a number between %d and %d.%n", MIN, MAX);
                    if (warnings > 0) {
                        warnings--;
                        System.out.printf("Warning! You now have %d warning(s) left.%n", warnings);
                    } else {
                        guessesLeft--;
                        System.out.println("No warnings left — you lose a guess!");
                    }
                    continue;
                }

                // Validate: not a repeated guess
                if (guessedNumbers.contains(guess)) {
                    System.out.printf("Oops! You already guessed %d.%n", guess);
                    if (warnings > 0) {
                        warnings--;
                        System.out.printf("Warning! You now have %d warning(s) left.%n", warnings);
                    } else {
                        guessesLeft--;
                        System.out.println("No warnings left — you lose a guess!");
                    }
                    continue;
                }

                // Valid guess — record it
                guessedNumbers.add(guess);
                guessesLeft--;

                if (guess == secretNumber) {
                    won = true;
                    break;
                } else if (guess > secretNumber) {
                    System.out.println("Your guess is too HIGH. Try lower!");
                } else {
                    System.out.println("Your guess is too LOW. Try higher!");
                }
            }

            System.out.println("════════════════════════════════════════════");
            if (won) {
                int score = guessesLeft * 10;
                System.out.println("🎉 Hurray!!!! You guessed the correct number: " + secretNumber);
                System.out.printf("You finished with %d guess(es) remaining. Score: %d%n", guessesLeft, score);
            } else {
                System.out.println("💀 Game over! You ran out of guesses.");
                System.out.println("The secret number was: " + secretNumber);
            }

            scanner.close();
        }

        private static boolean isValidInteger(String s) {
            if (s == null || s.isEmpty()) return false;
            try {
                Integer.parseInt(s);
                return true;
            } catch (NumberFormatException e) {
                return false;
            }
        }
    }

