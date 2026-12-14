package ua.kpi.lab10.task2_3;

import ua.kpi.lab10.task2_3.io.ShapeFileManager;
import ua.kpi.lab10.task2_3.model.Circle;
import ua.kpi.lab10.task2_3.model.Rectangle;
import ua.kpi.lab10.task2_3.model.Shape;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;
import java.util.logging.ConsoleHandler;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class ShapeI18nLoggingApp {
    private static final Logger LOGGER = Logger.getLogger(ShapeI18nLoggingApp.class.getName());

    private static void setupLogger() {
        LOGGER.setUseParentHandlers(false);
        LOGGER.setLevel(Level.ALL);

        ConsoleHandler consoleHandler = new ConsoleHandler();
        consoleHandler.setLevel(Level.WARNING);
        consoleHandler.setFormatter(new SimpleFormatter());
        LOGGER.addHandler(consoleHandler);

        try {
            FileHandler fileHandler = new FileHandler("lab10_app.log", true);
            fileHandler.setLevel(Level.FINE);
            fileHandler.setFormatter(new SimpleFormatter());
            LOGGER.addHandler(fileHandler);
        } catch (IOException e) {
            System.err.println("Не вдалося створити файл логів: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        setupLogger();
        LOGGER.fine("Детальний запуск додатку (записується лише у файл, не в консоль).");
        LOGGER.info("Ініціалізація набору фігур (рівень INFO).");

        Shape[] shapes = new Shape[]{
                new Rectangle("Red", 4.0, 5.0),
                new Circle("Blue", 3.0),
                new Rectangle("Green", 6.0, 2.5),
                new Circle("Red", 2.0)
        };

        ShapeFileManager fileManager = new ShapeFileManager();
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        Locale currentLocale = new Locale("uk");
        ResourceBundle bundle = ResourceBundle.getBundle("location.messages", currentLocale);

        while (true) {
            System.out.println("\n" + bundle.getString("menu.title"));
            System.out.println(bundle.getString("menu.show"));
            System.out.println(bundle.getString("menu.total"));
            System.out.println(bundle.getString("menu.sort.area"));
            System.out.println(bundle.getString("menu.sort.color"));
            System.out.println(bundle.getString("menu.search"));
            System.out.println(bundle.getString("menu.save"));
            System.out.println(bundle.getString("menu.load"));
            System.out.println(bundle.getString("menu.lang"));
            System.out.println(bundle.getString("menu.exit"));
            System.out.print(bundle.getString("prompt.choice"));

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
                LOGGER.fine("Користувач обрав пункт меню: " + choice);
            } catch (NumberFormatException e) {
                LOGGER.warning("Некоректне введення пункту меню: " + e.getMessage());
                System.out.println(bundle.getString("err.number"));
                continue;
            }

            switch (choice) {
                case 1:
                    for (Shape s : shapes) {
                        System.out.println(s);
                    }
                    break;
                case 2:
                    double total = Arrays.stream(shapes).mapToDouble(Shape::calcArea).sum();
                    System.out.printf(bundle.getString("msg.total"), total);
                    break;
                case 3:
                    Arrays.sort(shapes, Comparator.comparingDouble(Shape::calcArea));
                    for (Shape s : shapes) {
                        System.out.println(s);
                    }
                    break;
                case 4:
                    Arrays.sort(shapes, Comparator.comparing(Shape::getShapeColor));
                    for (Shape s : shapes) {
                        System.out.println(s);
                    }
                    break;
                case 5:
                    System.out.print(bundle.getString("prompt.color"));
                    String color = scanner.nextLine().trim();
                    boolean found = false;
                    for (Shape s : shapes) {
                        if (s.getShapeColor().equalsIgnoreCase(color)) {
                            System.out.println(s);
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println(bundle.getString("msg.notfound"));
                    }
                    break;
                case 6:
                    System.out.print(bundle.getString("prompt.save"));
                    String savePath = scanner.nextLine().trim();
                    try {
                        fileManager.saveShapes(shapes, savePath);
                        LOGGER.fine("Збережено об'єкти у файл: " + savePath);
                        System.out.println(bundle.getString("msg.saved") + savePath);
                    } catch (IOException e) {
                        LOGGER.severe("Помилка збереження у файл: " + e.getMessage());
                    }
                    break;
                case 7:
                    System.out.print(bundle.getString("prompt.load"));
                    String loadPath = scanner.nextLine().trim();
                    try {
                        shapes = fileManager.loadShapes(loadPath);
                        LOGGER.fine("Зчитано об'єкти з файлу: " + loadPath);
                        System.out.println(bundle.getString("msg.loaded") + shapes.length);
                    } catch (IOException | ClassNotFoundException e) {
                        LOGGER.severe("Помилка читання файлу: " + e.getMessage());
                    }
                    break;
                case 8:
                    System.out.print(bundle.getString("prompt.lang"));
                    String langChoice = scanner.nextLine().trim();
                    currentLocale = "2".equals(langChoice) ? Locale.ENGLISH : new Locale("uk");
                    bundle = ResourceBundle.getBundle("location.messages", currentLocale);
                    LOGGER.fine("Мову інтерфейсу змінено на: " + currentLocale.getLanguage());
                    System.out.println(bundle.getString("msg.lang.changed"));
                    break;
                case 0:
                    LOGGER.fine("Завершення роботи додатку.");
                    System.out.println(bundle.getString("msg.exit"));
                    return;
                default:
                    LOGGER.warning("Обрано неіснуючий пункт меню: " + choice);
                    System.out.println(bundle.getString("err.unknown"));
            }
        }
    }
}
