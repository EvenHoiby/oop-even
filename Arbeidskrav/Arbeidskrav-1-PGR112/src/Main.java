import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String[] tenThroughNineteen = {"ti", "elleve", "tolv", "tretten", "fjorten", "femten",
                "seksten", "sytten", "atten", "nitten"};

        Scanner scanner = new Scanner(System.in);

        int userInput = scanner.nextInt();

        if(userInput == 0) {
            System.out.println("null");
        }
        else if(userInput < 10) {
            System.out.println(firstNums(userInput));
        }

        scanner.close();
    }

    public static String firstNums(int num) {
        String[] oneThroughNine = {"en", "to", "tre", "fire", "fem", "seks", "syv", "åtte", "ni"};
        return oneThroughNine[num - 1];
    }
}