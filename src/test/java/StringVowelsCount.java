public class StringVowelsCount {
    public static void main(String[] args) {


        String str="documentation";
        String vowels = "aeiou";
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            char cha = str.charAt(i);
            if (vowels.indexOf(cha)!=-1) {
                count++;
            }
        }
        System.out.println("The number of vowels is: " + count);


    }
}
