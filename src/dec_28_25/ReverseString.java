package dec_28_25;

public class ReverseString {

    public static void main(String[] args) {
        String str = "Armaan";

        char[] chars = str.toCharArray();
        StringBuilder str2 = new StringBuilder();
        for(int i=chars.length-1; i>=0; i--)
        {
            str2.append(chars[i]);
        }
        System.out.println(str2);
    }
}
