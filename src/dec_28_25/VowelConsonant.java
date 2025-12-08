package dec_28_25;

public class VowelConsonant {

    public static void main(String[] args) {
        String str = "Watermelon";

        int vowelCount = 0;
        int consCount = 0;
        char[] chars = str.toLowerCase().toCharArray();

        for (char ch: chars)
        {
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
            {
                vowelCount++;
                continue;
            }
            consCount++;
        }

        System.out.println("There are "+vowelCount+" vowels & "+consCount+" consonants in the word "+str);
    }
}
