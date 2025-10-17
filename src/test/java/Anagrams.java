public class Anagrams {
    String str1;
    String str2;

    public Anagrams(String str1, String str2) {
        this.str1 = str1;
        this.str2 = str2;

    }
    boolean areAnagrams() {
        if (str1.length() != str2.length()) {
            return false;

        }
        char[] charArray1=str1.toCharArray();
        char[]charArray2=str2.toCharArray();
        java.util.Arrays.sort(charArray1);
        java.util.Arrays.sort(charArray2);
        return java.util.Arrays.equals(charArray1,charArray2);

    }
}
