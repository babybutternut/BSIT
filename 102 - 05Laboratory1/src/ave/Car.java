package ave;
/**
 *
 * @author Aveniel Lumacad
 */
public class Car {
    private int year;
    private Model model;
    private Color color;

    public Car(int yr, Model m, Color c) {
        year = yr;
        model = m;
        color = c;
    }

    public void display() {
        System.out.println("Car Year: " + year);
        System.out.println("Car Model: " + model);
        System.out.println("Car Color: " + color);
    }
}