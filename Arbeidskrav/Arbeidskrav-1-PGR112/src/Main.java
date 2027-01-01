import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Scanner asks for a number
        Scanner scanner = new Scanner(System.in);

        System.out.print("Skriv ett tall (1 til 1 000 000): ");
        int userInput = scanner.nextInt();

        System.out.println(numberToText(userInput));

        scanner.close();
    }

    // Checks how large the number is and runs the appropriate method for size
    public static String numberToText(int num) {
        if(num < 0) {
            return "Nummeret er for lite";
        }
        else if(num == 0) {
            return "null";
        }
        else if(num < 10) {
            return firstNums(num);
        }
        else if(num < 20) {
            return secondNums(num);
        }
        else if(num < 100) {
            return thirdNums(num);
        }
        else if(num < 1000) {
            return hundreds(num);
        }
        else if(num < 1000000) {
            return thousands(num);
        }
        else if(num == 1000000) {
            return "en million";
        }
        else {
            return "Nummeret er for stort";
        }
    }

    // Numbers 1 to 9
    public static String firstNums(int num) {
        String[] oneThroughNine = {"en", "to", "tre", "fire", "fem", "seks", "syv", "åtte", "ni"};
        return oneThroughNine[num - 1];
    }

    // Numbers 10 to 19
    public static String secondNums(int num) {
        String[] tenThroughNineteen = {"ti", "elleve", "tolv", "tretten", "fjorten", "femten",
                "seksten", "sytten", "atten", "nitten"};
        return tenThroughNineteen[num - 10];
    }

    // Numbers 20 to 99
    public static String thirdNums(int num) {
        String[] tens = {"tjue", "tretti", "førti", "femti", "seksti", "sytti", "åtti", "nitti"};
        int tensPlace = num / 10;
        int onesPlace = num % 10;

        String first = tens[tensPlace - 2];
        if(onesPlace == 0){
            return first;
        }

        String second = firstNums(onesPlace);

        return first + second;
    }

    // Numbers 100 to 999
    public static String hundreds(int num) {
        int hundredPlace = num / 100;
        int tensAndOnes = num % 100;

        if(hundredPlace == 1 && tensAndOnes == 0) {
            return "ett hundre";
        }
        else if(hundredPlace == 1) {
            return "ett hundre og " + numberToText(tensAndOnes);
        }
        else if(tensAndOnes == 0) {
            return numberToText(hundredPlace) + " hundre";
        }
        else {
            return numberToText(hundredPlace) + " hundre og " + numberToText(tensAndOnes);
        }
    }

    // Numbers 1000 to 999,999
    public static String thousands(int num) {
        int thousandPlace = num / 1000;
        int hundredPlace = num % 1000;

        String first = numberToText(thousandPlace);
        if(thousandPlace == 1) {
            first = "ett";
        }

        if(hundredPlace == 0) {
            return first + " tusen";
        }
        else if(hundredPlace < 100) {
            return first + " tusen og " + numberToText(hundredPlace);
        }
        else {
            return first + " tusen " + numberToText(hundredPlace);
        }
    }
}