package kata2;

import java.text.Normalizer;

public class PalindromeChecker {

    public static void main(String[] args) {
        String[] texts = {
                "Anita lava la tina",
                "Dábale arroz a la zorra el abad",
                "La ruta natural",
                "A man, a plan, a canal: Panama",
                "Never odd or even",
                "Was it a car or a cat I saw?",
                "?¡#$%&!!¡¿",
                "123 454 321",
                "  "
        };

        for (String text : texts) {
            boolean result = isPalindrome(text);

            if (result) {
                System.out.println("\"" + text + "\" is a palindrome.");
            } else {
                System.out.println("\"" + text + "\" is not a palindrome.");
            }
        }
    }

    public static boolean isPalindrome(String text) {
        if (text == null) {
            return false;
        }

        String normalizedText = normalizeText(text);

        if (normalizedText.isEmpty()) {
            return false;
        }

        int left = 0;
        int right = normalizedText.length() - 1;

        while (left < right) {
            if (normalizedText.charAt(left) != normalizedText.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static String normalizeText(String text) {
        String textWithoutAccents = Normalizer
                .normalize(text, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");

        return textWithoutAccents
                .toLowerCase()
                .replaceAll("[^a-z0-9]", "");
    }
}