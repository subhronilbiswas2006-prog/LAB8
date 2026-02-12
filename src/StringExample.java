import java.util.Scanner;

public class StringExample {

    // (i) Change case
    static String changeCase(String str) {
        return str.toUpperCase();
    }

    // (ii-a) Reverse without using function
    static String reverseWithoutFunction(String str) {
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }
        return rev;
    }

    // (ii-b) Reverse using pre-defined function
    static String reverseWithFunction(String str) {
        StringBuffer sb = new StringBuffer(str);
        return sb.reverse().toString();
    }

    // (vii) Palindrome check
    static boolean isPalindrome(String str) {
        String rev = reverseWithoutFunction(str);
        return str.equals(rev);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input string
        System.out.print("Enter a String : ");
        String s1 = sc.nextLine();

        // (i) Change case
        System.out.println("The string after changing the case is " + changeCase(s1));

        // (ii) Reverse string
        System.out.println("The string after reversing is " + reverseWithoutFunction(s1));

        // (iii) Compare two strings
        System.out.print("Enter the second string for comparison : ");
        String s2 = sc.nextLine();
        System.out.println("The difference between ASCII value is " + s1.compareTo(s2));

        // (iv) Insert one string into another
        System.out.print("Enter the string to be inserted into first string : ");
        String s3 = sc.nextLine();
        System.out.println("The string after insertion is : " + s1 + " " + s3);

        // (v) Uppercase and Lowercase
        System.out.println("Uppercase: " + s1.toUpperCase());
        System.out.println("Lowercase: " + s1.toLowerCase());

        // (vi) Character search
        System.out.print("Enter a character : ");
        char ch = sc.next().charAt(0);
        int pos = s1.indexOf(ch);

        if (pos != -1)
            System.out.println("Position of entered character: " + pos);
        else
            System.out.println("Entered character is not present");

        sc.nextLine(); // clear buffer

        // (vii) Palindrome check
        System.out.print("Enter a String : ");
        String s4 = sc.nextLine();

        if (isPalindrome(s4))
            System.out.println("Entered string is palindrome");
        else
            System.out.println("Entered string is not a palindrome");

        // (viii) Count words, vowels, consonants
        System.out.print("Enter a String : ");
        String s5 = sc.nextLine();

        int words = s5.trim().split("\\s+").length;
        int vowels = 0, consonants = 0;

        for (int i = 0; i < s5.length(); i++) {
            char c = Character.toLowerCase(s5.charAt(i));
            if (c >= 'a' && c <= 'z') {
                if (c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
                    vowels++;
                else
                    consonants++;
            }
        }

        System.out.println("No. of words: " + words);
        System.out.println("No. of vowels: " + vowels);
        System.out.println("No. of consonants: " + consonants);
    }
}
