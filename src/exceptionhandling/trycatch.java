package exceptionhandling;
public class trycatch {

    public static void main(String[] args) {

        try {
            int result = 10 / 0;
            System.out.println(result);

        } catch (NullPointerException e) {
            System.out.println("Null pointer problem");

        } finally {
            System.out.println("Finally executed");
        }

        System.out.println("Program continues");

    }
}