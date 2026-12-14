package ua.kpi.lab10.task1;

import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Scanner;

public class StringReflectionApp {

    private static void mutateString(String target, String replacement) throws Exception {
        Field valueField = String.class.getDeclaredField("value");
        valueField.setAccessible(true);
        Object internalValue = valueField.get(target);

        if (internalValue instanceof char[]) {
            char[] chars = (char[]) internalValue;
            char[] newChars = replacement.toCharArray();
            int len = Math.min(chars.length, newChars.length);
            Arrays.fill(chars, ' ');
            System.arraycopy(newChars, 0, chars, 0, len);
        } else if (internalValue instanceof byte[]) {
            byte[] bytes = (byte[]) internalValue;
            byte[] newBytes = replacement.getBytes(StandardCharsets.ISO_8859_1);
            int len = Math.min(bytes.length, newBytes.length);
            Arrays.fill(bytes, (byte) ' ');
            System.arraycopy(newBytes, 0, bytes, 0, len);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        String literalStr = "Hello Java World!";
        System.out.println("1) Строковий літерал ДО зміни: " + literalStr);
        try {
            mutateString(literalStr, "Modified Literal!");
            System.out.println("   Строковий літерал ПІСЛЯ зміни: " + literalStr);
        } catch (Exception e) {
            System.err.println("Помилка рефлексії (запустіть з --add-opens java.base/java.lang=ALL-UNNAMED): " + e);
        }

        System.out.print("\n2) Введіть рядок з клавіатури: ");
        String inputStr = new String(scanner.nextLine());
        System.out.print("   Введіть нове значення для заміни: ");
        String replacementStr = scanner.nextLine();

        System.out.println("   Введений рядок ДО зміни: " + inputStr);
        try {
            mutateString(inputStr, replacementStr);
            System.out.println("   Введений рядок ПІСЛЯ зміни: " + inputStr);
        } catch (Exception e) {
            System.err.println("Помилка рефлексії: " + e);
        }
    }
}
