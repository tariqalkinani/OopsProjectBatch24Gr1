public class NumberOfAlphaChar {
    public static int numberOfAlphaCharacters(String str){
        int count=0;
        for (int i = 0; i < str.length(); i++) {
            char ch=str.charAt(i);
            if(Character.isLetter(ch)){
                ++count;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String input="I love writing code in java and learning from Syntax";
        int alphaCount=numberOfAlphaCharacters(input);
        System.out.println("Number of alpha characters: "+alphaCount);

    }

}

