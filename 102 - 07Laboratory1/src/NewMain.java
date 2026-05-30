import java.util.Scanner;
public class NewMain extends Thread {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        Thread t1 = new Thread();
        Thread t2 = new Thread();
        
        String n1, n2;
        
        System.out.print("Enter thread 1 name: ");
        n1 = in.nextLine();
        t1.setName(n1);
        
        System.out.print("Enter thread 1 name: ");
        n2 = in.nextLine();
        t2.setName(n2);
        
        t1.start();
        t2.start();
        
        System.out.println("Running Threads:");
        System.out.println(t1.getName() + " is " + t1.getState());
        System.out.println(t2.getName() + " is " + t2.getState());
        
    }
    
    public void run() {
        
    }
    
}
