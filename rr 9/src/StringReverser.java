import java.util.Scanner;

public class StringReverser {

    static Scanner scanner = new Scanner(System.in);

    /**
     * Получает вводимую строку от пользователя с валидацией
     * Требования:
     * - минимум 2 слова
     * - каждое слово минимум из 3 символов
     */
    public static String getUserInput() {
        String input;

        while (true) {
            System.out.print("Введите строку (минимум 2 слова, каждое минимум 3 символа): ");
            input = scanner.nextLine().trim();

            // Проверяем, что строка не пуста
            if (input.isEmpty()) {
                System.out.println("Ошибка: строка не может быть пустой!");
                continue;
            }

            // Разделяем на слова
            String[] words = input.split("\\s+");

            // Проверяем количество слов
            if (words.length < 2) {
                System.out.println("Ошибка: введите минимум 2 слова!");
                continue;
            }

            // Проверяем длину каждого слова
            boolean isValid = true;
            for (String word : words) {
                if (word.length() < 3) {
                    System.out.println("Ошибка: каждое слово должно содержать минимум 3 символа!");
                    isValid = false;
                    break;
                }
            }

            if (isValid) {
                return input;
            }
        }
    }

    /**
     * Полностью переворачивает строку
     */
    public static String reverseString(String input) {
        String result = "";
        for (int i = input.length() - 1; i >= 0; i--) {
            result += input.charAt(i);
        }
        return result;
    }

    /**
     * Переворачивает каждое слово отдельно, сохраняя порядок слов
     */
    public static String reverseWords(String input) {
        String[] words = input.split("\\s+");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            String reversedWord = "";
            for (int j = words[i].length() - 1; j >= 0; j--) {
                reversedWord += words[i].charAt(j);
            }
            result += reversedWord;

            if (i < words.length - 1) {
                result += " ";
            }
        }

        return result;
    }

    /**
     * Главный метод программы
     */
    public static void main(String[] args) {
        // Получаем входные данные
        String userInput = getUserInput();
        System.out.println("Вы ввели: " + userInput);

        // Предлагаем выбор
        System.out.println("\nВыберите действие:");
        System.out.println("1 - Полностью перевернуть строку");
        System.out.println("2 - Перевернуть каждое слово отдельно");
        System.out.print("Ваш выбор (1 или 2): ");

        String choice = scanner.nextLine().trim();

        if (choice.equals("1")) {
            String reversed = reverseString(userInput);
            System.out.println("Результат: " + reversed);
        } else if (choice.equals("2")) {
            String reversedWords = reverseWords(userInput);
            System.out.println("Результат: " + reversedWords);
        } else {
            System.out.println("Ошибка: некорректный выбор!");
        }

        scanner.close();
    }
}

