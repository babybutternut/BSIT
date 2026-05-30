/**
 *
 * @author Aveniel Lumacad
 */
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class Main {
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);
        
        String w1, w2, sub;
        
        System.out.print("Enter word 1: ");
        w1 = in.nextLine();
        
        System.out.print("Enter word 2: ");
        w2 = in.nextLine();
        
        sub = w1.substring(w1.length() - 2);
        
        int difference = Math.abs(w1.length() - w2.length());
        boolean length = w1.length() == w2.length();
        
        if (!length) {
            if(w1.length() > w2.length()) {
                System.out.println(w1 + " is " + difference + " characters longer than " + w2 + " Please try again");
            } else if (w1.length() < w2.length()) {
                System.out.println(w2 + " is " + difference + " characters longer than " + w1 + " Please try again");
            }
        } else {
            Pattern pat = Pattern.compile("[A-Za-z]{1,}" + sub );
            Matcher match = pat.matcher(w2);
        
            if(match.matches()) {
                System.out.println(w1 + " ryhmes with " + w2 + "!!");
            } else {
                System.out.println(w1 + " does not ryhme with " + w2 + "!!");
            }
        }   
    }
}
