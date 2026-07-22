package KATA1;

public class FizzBuzz {
    public static void main(String[] args) {
        int counter = 1;

        while (counter < 101) {
            if (counter % (3 * 5) == 0) {
                System.out.println("FizzBuzz");
            } else if (counter % 3 == 0) {
                System.out.println("Fizz");
            } else if (counter % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(counter);
            }
            counter++;
        }
    }
}