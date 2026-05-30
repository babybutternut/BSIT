import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class Main {

    public static void main(String[] args) {
        Scanner i = new Scanner(System.in);
        
        String w1, w2, sub;
        
        System.out.print("Enter word1: ");
        w1 = i.nextLine();
        System.out.print("Enter word2: ");
        w2 = i.nextLine();
        
        sub = w1.substring(w2.length()-2);
        
        Pattern p = Pattern.compile("[A-Za-z]{1,}" + sub + "");
        
        Matcher match = p.matcher(w2);
        
        if(match.matches()) {
            System.out.println(w1 + " ryhmes with " + w2);
        } else {
            System.out.println(w1 + " does not ryhme with " + w2);
        }
        i.close();
    }
    
}
