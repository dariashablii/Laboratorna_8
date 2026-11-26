package ua.opnu;

public class TupleCheck {
    public static void main(String[] args) {

        // Перевірка кортежу з двох елементів
        GenericTwoTuple<String, Integer> twoTuple =
                new GenericTwoTuple<>("Java", 95);

        System.out.println("Кортеж з двох елементів:");
        System.out.println(twoTuple);
        System.out.println("Дисципліна: " + twoTuple.first);
        System.out.println("Оцінка: " + twoTuple.second);

        // Перевірка кортежу з трьох елементів
        GenericThreeTuple<String, Integer, Boolean> threeTuple =
                new GenericThreeTuple<>("Python", 87, true);

        System.out.println("\nКортеж з трьох елементів:");
        System.out.println(threeTuple);
        System.out.println("Дисципліна: " + threeTuple.tuple.first);
        System.out.println("Оцінка: " + threeTuple.tuple.second);
        System.out.println("Зараховано: " + threeTuple.three);
    }
}