package ua.opnu;

public class ContainsCheck {

    public static <T extends Comparable<T>, V extends T>
    boolean contains(T[] array, V element) {

        for (T item : array)
            if (item.equals(element))
                return true;

        return false;
    }

    public static void main(String[] args) {

        // Перевірка масиву цілих чисел
        Integer[] numbers = {12, 25, 38, 47, 56};

        System.out.println("Масив цілих чисел:");
        System.out.println(contains(numbers, 25));
        System.out.println(contains(numbers, 30));

        // Перевірка масиву рядків
        String[] words = {"Java", "Python", "HTML", "SQL"};

        System.out.println("\nМасив рядків:");
        System.out.println(contains(words, "Java"));
        System.out.println(contains(words, "JavaScript"));
    }
}