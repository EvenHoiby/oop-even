import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int userInput = scanner.nextInt();

        if(userInput == 0) {
            System.out.println("null");
        }
        else if(userInput < 10) {
            System.out.println(firstNums(userInput));
        }
        else if(userInput < 20) {
            System.out.println(secondNums(userInput));
        }

        scanner.close();
    }

    public static String firstNums(int num) {
        String[] oneThroughNine = {"en", "to", "tre", "fire", "fem", "seks", "syv", "åtte", "ni"};
        return oneThroughNine[num - 1];
    }

    public static String secondNums(int num) {
        String[] tenThroughNineteen = {"ti", "elleve", "tolv", "tretten", "fjorten", "femten",
                "seksten", "sytten", "atten", "nitten"};
        return tenThroughNineteen[num - 10];
    }
}