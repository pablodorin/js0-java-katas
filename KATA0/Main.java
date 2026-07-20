public class Main {
    public static void main(String[] args) {

        System.out.println("FIVE Vowels:");
        System.out.println("TEST 1  = " + countVowels("Education"));
        System.out.println("TEST 2  = " + countVowels("Sequoia"));
        System.out.println("TEST 3  = " + countVowels("Facetious"));
        System.out.println("TEST 4  = " + countVowels("Abstemious"));

        System.out.println("TEST 5  = " + countVowels("Audio"));

        System.out.println("TEST 6  = " + countVowels("Orange"));

        System.out.println("TEST 7  = " + countVowels("Planet"));

        System.out.println("TEST 8  = " + countVowels("Spring"));

        System.out.println("ZERO Vowels:");

        System.out.println("TEST 9  = " + countVowels("Rhytm"));
        System.out.println("TEST 10 = " + countVowels("Crypt"));

    }

    public static int countVowels(String text) {
        int count = 0;

        text = text.toLowerCase();

        for (int i = 0; i < text.length(); i++) {
            char letter = text.charAt(i);

            if (letter == 'a'
                    || letter == 'e'
                    || letter == 'i'
                    || letter == 'o'
                    || letter == 'u') {
                count++;
            }
        }

        return count;
    }
}