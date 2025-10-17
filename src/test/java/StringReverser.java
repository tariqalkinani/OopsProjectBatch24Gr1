public class StringReverser {

    public static String reverseString(String inputString) {
        if (inputString == null || inputString.isEmpty()) {
            return inputString;
        }
        StringBuilder reversedStringBuilder = new StringBuilder(inputString);
        return reversedStringBuilder.reverse().toString();
    }

    public static void main(String[] args) {
        String original = "Hello";
        String reversed = reverseString(original);
        System.out.println("Original string: " + original);
        System.out.println("Reversed string: " + reversed); // Output: olleH

        String emptyString = "";
        String reversedEmpty = reverseString(emptyString);
        System.out.println("Original string: '" + emptyString + "'");
        System.out.println("Reversed string: '" + reversedEmpty + "'"); // Output: ''

        String nullString = null;
        String reversedNull = reverseString(nullString);
        System.out.println("Original string: " + nullString);
        System.out.println("Reversed string: " + reversedNull); // Output: null
    }
}