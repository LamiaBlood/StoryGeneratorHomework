import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Создаём четыре списка
        ArrayList<String> characters = new ArrayList<>();
        ArrayList<String> actions = new ArrayList<>();
        ArrayList<String> places = new ArrayList<>();
        ArrayList<String> stories = new ArrayList<>();

        // Начальные персонажи
        characters.add("Гном");
        characters.add("Принцесса");
        characters.add("Робот");

        // Начальные действия
        actions.add("танцует");
        actions.add("летает");
        actions.add("сражается");

        // Начальные места
        places.add("в лесу");
        places.add("на кухне");
        places.add("в космосе");

        // Создаём объекты для ввода и случайного выбора
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Добро пожаловать в Генератор случайных историй!");
        System.out.println("У нас есть персонажи (" + characters.size()
                + " шт.), действия (" + actions.size()
                + " шт.), места (" + places.size() + " шт.).");

        // Главное меню программы
        while (true) {
            System.out.println("\nВыберите пункт:");
            System.out.println("1 - Добавить персонажа");
            System.out.println("2 - Добавить действие");
            System.out.println("3 - Добавить место");
            System.out.println("4 - Сгенерировать историю");
            System.out.println("5 - Посмотреть все истории");
            System.out.println("6 - Выход");

            System.out.print("Ваш выбор: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    System.out.print("Введите персонажа: ");
                    String character = scanner.nextLine().trim();

                    if (!character.isEmpty()) {
                        characters.add(character);
                        System.out.println("Персонаж добавлен!");
                    } else {
                        System.out.println("Нельзя добавить пустое имя!");
                    }
                    break;

                case "2":
                    System.out.print("Введите действие: ");
                    String action = scanner.nextLine().trim();

                    if (!action.isEmpty()) {
                        actions.add(action);
                        System.out.println("Действие добавлено!");
                    } else {
                        System.out.println("Нельзя добавить пустое действие!");
                    }
                    break;

                case "3":
                    System.out.print("Введите место: ");
                    String place = scanner.nextLine().trim();

                    if (!place.isEmpty()) {
                        places.add(place);
                        System.out.println("Место добавлено!");
                    } else {
                        System.out.println("Нельзя добавить пустое место!");
                    }
                    break;

                case "4":
                    // Случайно выбираем персонажа
                    String randomCharacter = characters.get(
                            random.nextInt(characters.size())
                    );

                    // Случайно выбираем действие
                    String randomAction = actions.get(
                            random.nextInt(actions.size())
                    );

                    // Случайно выбираем место
                    String randomPlace = places.get(
                            random.nextInt(places.size())
                    );

                    // Формируем историю
                    String story = randomCharacter + " "
                            + randomAction + " " + randomPlace;

                    // Сохраняем историю
                    stories.add(story);

                    System.out.println("Сгенерированная история: " + story);
                    break;

                case "5":
                    if (stories.isEmpty()) {
                        System.out.println("Историй пока нет!");
                    } else {
                        System.out.println("Истории:");

                        for (int i = 0; i < stories.size(); i++) {
                            System.out.println((i + 1) + ") " + stories.get(i));
                        }
                    }
                    break;

                case "6":
                    System.out.println("Программа завершена.");
                    scanner.close();
                    return;

                default:
                    System.out.println("Неверный пункт меню! Попробуйте снова.");
                    break;
            }
        }
    }
}
