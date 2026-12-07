
package viva.pkg2;
    import java.util.Scanner;

public class testing {




    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1. Compress");
            System.out.println("2. Decompress");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine().trim();

            if (choice.equals("0")) {
                System.out.println("Program ended.");
                break;
            } else if (choice.equals("1")) {
                System.out.print("Enter message: ");
                String message = sc.nextLine().trim();
                if (isValidMessage(message)) {
                    System.out.println("Compressed message: " + compress(message));
                } else {
                    System.out.println("Invalid message. Use 1-99 uppercase letters (A-Z) only.");
                }
            } else if (choice.equals("2")) {
                System.out.print("Enter encoded message: ");
                String encoded = sc.nextLine().trim();
                if (isValidEncoded(encoded)) {
                    System.out.println("Decompressed message: " + decompress(encoded));
                } else {
                    System.out.println("Invalid encoded message.");
                }
            } else {
                System.out.println("Invalid choice. Please enter 0, 1 or 2.");
            }
            System.out.println();
        }
        sc.close();
    }

    // A valid message is 1-99 characters, all uppercase A-Z.
    private static boolean isValidMessage(String message) {
        if (message.length() < 1 || message.length() > 99) {
            return false;
        }
        for (int i = 0; i < message.length(); i++) {
            char c = message.charAt(i);
            if (c < 'A' || c > 'Z') {
                return false;
            }
        }
        return true;
    }

    /**
     * Compresses a valid message: each run becomes its letter followed by its count.
     */
    public static String compress(String message) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < message.length()) {
            char letter = message.charAt(i);
            int count = 0;
            while (i < message.length() && message.charAt(i) == letter) {
                count++;
                i++;
            }
            sb.append(letter).append(count);
        }
        return sb.toString();
    }

    /**
     * Checks the entire encoded string against the rules:
     * length 1-100; each group is an uppercase letter followed by a count of 1-2 digits;
     * counts 1-99 with no leading zeros.
     */
    public static boolean isValidEncoded(String encoded) {
        int n = encoded.length();
        if (n < 1 || n > 100) {
            return false;
        }

        int i = 0;
        while (i < n) {
            char letter = encoded.charAt(i);
            if (letter < 'A' || letter > 'Z') {
                return false;
            }
            i++;

            int start = i;
            while (i < n && isDigit(encoded.charAt(i))) {
                i++;
            }

            int digitCount = i - start;
            if (digitCount < 1 || digitCount > 2) {
                return false;
            }
            // A leading '0' means a leading zero or a count of 0, both invalid.
            if (encoded.charAt(start) == '0') {
                return false;
            }
        }
        return true;
    }

    /**
     * Expands a valid encoded message. Call only after isValidEncoded succeeds.
     */
    public static String decompress(String encoded) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < encoded.length()) {
            char letter = encoded.charAt(i);
            i++;

            int count = 0;
            while (i < encoded.length() && isDigit(encoded.charAt(i))) {
                count = count * 10 + (encoded.charAt(i) - '0');
                i++;
            }

            for (int k = 0; k < count; k++) {
                sb.append(letter);
            }
        }
        return sb.toString();
    }

    private static boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }
}
}
