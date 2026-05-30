import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

class TriPrism <T> {
    private T length;
    private T base;
    private T height;

    public void setlength(T length) {
        this.length = length;
    }
    public T getlength() {
        return this.length;
    }
    public void setbase(T base) {
        this.base = base;
    }
    public T getbase() {
        return this.base;
    }
    public void setheight(T height) {
        this.height = height;
    }
    public T getheight() {
        return this.height;
    }
}

public class TriPrismDemo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        TriPrism<Double> doub = new TriPrism<>();
        TriPrism<Integer> inte = new TriPrism<>();

        System.out.println("Triangular Prism 1:");
        System.out.print("\nSet length: ");
        doub.setlength(in.nextDouble());

        System.out.print("\nSet base: ");
        doub.setbase(in.nextDouble());

        System.out.print("\nSet height: ");
        doub.setheight(in.nextDouble());

        double volume1 = doub.getlength() * (0.5 * doub.getbase() * doub.getheight());
        System.out.println(volume1);

        System.out.println("Triangular Prism 2:");
        System.out.print("\nSet length: ");
        inte.setlength(in.nextInt());

        System.out.print("\nSet base: ");
        inte.setbase(in.nextInt());

        System.out.print("\nSet height: ");
        inte.setheight(in.nextInt());

        double volume2 = inte.getlength() * (0.5 * inte.getbase() * inte.getheight());
        System.out.println(volume2);

    }

}
