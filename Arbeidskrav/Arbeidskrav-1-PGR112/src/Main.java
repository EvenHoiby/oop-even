import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int userInput = scanner.nextInt();

        System.out.println(numberToText(userInput));

        scanner.close();
    }

    public static String numberToText(int num) {
        if(num == 0) {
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
        else {
            return "";
        }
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

    public static String thousands(int num) {
        int thousandPlace = num / 1000;
        int hundredPlace = num % 1000;
        if(hundredPlace == 0) {
            return numberToText(thousandPlace) + " tusen";
        }
        else {
            return numberToText(thousandPlace) + " tusen " + numberToText(hundredPlace);
        }
    }
}