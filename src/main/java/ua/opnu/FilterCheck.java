package ua.opnu;

import java.util.Arrays;
import java.util.function.Predicate;

public class FilterCheck {

    public static <T> T[] filter(T[] input, Predicate<T> p) {
        T[] result = (T[]) new Object[input.length];

        int counter = 0;
        for (T element : input) {
            if (p.test(element)) {
                result[counter] = element;
                counter++;
            }
        }

        T[] output = Arrays.copyOf(input, counter);

        for (int i = 0; i < counter; i++) {
            output[i] = result[i];
        }

        return output;
    }

    public static void main(String[] args) {

        // Фільтрація масиву цілих чисел
        Integer[] numbers = {-4, 7, 0, 12, -2, 5};

        Predicate<Integer> positive = n -> n > 0;

        Integer[] numberResult = filter(numbers, positive);

        System.out.println("Додатні числа:");
        System.out.println(Arrays.toString(numberResult));

        // Фільтрація масиву рядків
        String[] words = {"Java", "Code", "Maven", "IDE", "Lambda"};

        Predicate<String> longWords = s -> s.length() > 4;

        String[] wordResult = filter(words, longWords);

        System.out.println("\nРядки довжиною більше 4 символів:");
        System.out.println(Arrays.toString(wordResult));
    }
}