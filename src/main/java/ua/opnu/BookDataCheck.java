package ua.opnu;

import java.util.Arrays;

public class BookDataCheck {
    public static void main(String[] args) {

        BookData[] books = {
                new BookData("Структури даних",
                        "О. Мельник", 10, 45),

                new BookData("Основи Java",
                        "А. Коваль", 5, 24),

                new BookData("Алгоритми",
                        "І. Бондаренко", 10, 48),

                new BookData("Бази даних",
                        "М. Шевченко", 0, 0)
        };

        Arrays.sort(books);

        for (BookData book : books) {
            System.out.println(book.getTitle()
                    + ", рейтинг: " + book.getRating());
        }
    }
}