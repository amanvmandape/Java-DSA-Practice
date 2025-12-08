package dec_28_25;

import java.util.Scanner;

public class Palindrome {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter a word: ");
        String str = scanner.next();
        boolean isPal = true;

        char chs[] = str.toLowerCase().toCharArray();

        for(int i=0; i<chs.length/2; i++)
        {
            if(chs[i] != chs[chs.length-1-i])
            {
                isPal = false;
                break;
            }
        }
        String state = isPal?" is a palindrome.":" is not a palindrome.";
        System.out.println("The word "+str+state);
    }
}
