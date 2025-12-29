import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        String userInput = getValidString();

        System.out.println("\nВаш рядок прийнято: \"" + userInput + "\"");

        System.out.println("Оберіть дію:");
        System.out.println("2 - Перевернути весь рядок");
        System.out.println("3 - Перевернути кожне слово окремо (порядок слів зберігається)");
        System.out.print("Ваш вибір: ");

        String choice = scanner.nextLine();

        if (choice.equals("2")) {
            System.out.println("\nРезультат: " + reverseString(userInput));
        } else if (choice.equals("3")) {
            System.out.println("\nРезультат: " + reverseWords(userInput));
        } else {
            System.out.println("\nНевірний вибір. Перезапустіть програму.");
        }
    }

    public static String getValidString() {
        while (true) {
            System.out.println("Введіть рядок (мінімум 2 слова, кожне слово мінімум 3 літери):");
            String input = scanner.nextLine().trim();

            String[] words = input.split("\\s+");

            if (words.length < 2) {
                System.out.println(">>> Помилка: Рядок має містити хоча б 2 слова. Спробуйте ще раз.\n");
                continue;
            }

            boolean allWordsValid = true;
            for (String word : words) {
                if (word.length() < 3) {
                    allWordsValid = false;
                    break;
                }
            }

            if (!allWordsValid) {
                System.out.println(">>> Помилка: Кожне слово має бути не менше 3 символів. Спробуйте ще раз.\n");
                continue;
            }

            return input;
        }
    }

    public static String reverseString(String input) {
        return new StringBuilder(input).reverse().toString();
    }

    public static String reverseWords(String input) {
        String[] words = input.split(" ");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String reversedWord = new StringBuilder(words[i]).reverse().toString();
            result.append(reversedWord);

            if (i < words.length - 1) {
                result.append(" ");
            }
        }
        return result.toString();
    }
}