import java.util.LinkedHashMap;
import java.util.Map;

public class NonRepeatingChar {
    public static Character findFirstNonRepeatingCharacter(String str) {
        if (str == null || str.isEmpty()) {
            return null; // Or throw an IllegalArgumentException
        }

        Map<Character, Integer> charCounts = new LinkedHashMap<>();

        for (char c : str.toCharArray()) {
            charCounts.put(c, charCounts.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : charCounts.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }

        return null;
    }

    public static void main(String[] args) {
        String testString1 = "abracadabra";
        Character result1 = findFirstNonRepeatingCharacter(testString1);
        System.out.println("First non-repeating character in \"" + testString1 + "\": " + result1);

    }
}
