package app;

import model.Stone;
import repository.StoneRepository;
import service.NecklaceService;

import java.nio.file.Path;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Scanner;

public final class App {
    private static final DecimalFormat PRICE_FORMAT = new DecimalFormat("#0.00");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            StoneRepository repository = new StoneRepository(
                    Path.of("src", "data", "stones.csv")
            );
            List<Stone> stones = repository.loadStones();
            NecklaceService service = new NecklaceService();

            System.out.println("Система ДРАГОЦЕННЫЕ КАМНИ");

            boolean work = true;
            while (work) {
                try {
                    System.out.print("Введите желаемый вес ожерелья в каратах: ");
                    int weight = Integer.parseInt(scanner.nextLine());

                    List<Stone> necklace = service.selectNecklaceMaxValue(stones, weight);

                    if (necklace.isEmpty()) {
                        System.out.println("Невозможно подобрать ожерелье на заданный вес.");
                    } else {
                        System.out.println("Ожерелье подобрано:");
                        necklace.forEach(s -> System.out.println(s.toString()));

                        int totalWeight = necklace.stream()
                                .mapToInt(Stone::getWeight)
                                .sum();

                        double totalPrice = necklace.stream()
                                .mapToDouble(Stone::getPrice)
                                .sum();

                        System.out.println("Суммарный вес: " + totalWeight + " карат");
                        System.out.println("Общая стоимость: " + PRICE_FORMAT.format(totalPrice));

                        System.out.println();
                        System.out.println("Сортировка по ценности:");
                        service.sortByPriceDesc(necklace)
                                .forEach(s -> System.out.println(s.toString()));

                        System.out.println();
                        System.out.println("Сортировка по весу:");
                        service.sortByWeightAsc(necklace)
                                .forEach(s -> System.out.println(s.toString()));

                        System.out.println();
                        System.out.print("Выполнить фильтрацию по прозрачности? (да/нет): ");
                        String answer = scanner.nextLine().trim().toLowerCase();

                        if ("да".equals(answer)) {
                            System.out.print("Введите минимальную прозрачность: ");
                            double min = Double.parseDouble(scanner.nextLine());
                            System.out.print("Введите максимальную прозрачность: ");
                            double max = Double.parseDouble(scanner.nextLine());

                            List<Stone> filtered = service.findByTransparencyRange(necklace, min, max);
                            if (filtered.isEmpty()) {
                                System.out.println("Камни с заданной прозрачностью не найдены.");
                            } else {
                                System.out.println("Камни в заданном диапазоне прозрачности:");
                                filtered.forEach(s -> System.out.println(s.toString()));
                            }
                        }
                    }

                    System.out.println();
                    System.out.println("1. Подобрать ещё одно ожерелье");
                    System.out.println("0. Завершить работу");
                    System.out.print("Выберите действие: ");

                    if (!"1".equals(scanner.nextLine())) {
                        work = false;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Ошибка ввода. Ожидается числовое значение.");
                }
            }
            System.out.println("Работа программы завершена.");
            break;
        }
    }
}
