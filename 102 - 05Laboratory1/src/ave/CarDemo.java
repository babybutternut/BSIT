/**
 *
 * @author Aveniel Lumacad
 */
package ave;
public class CarDemo{
    public static void main(String args[]) {
        Car car1 = new Car(2014, Model.SUV, Color.RED);
        Car car2 = new Car(2023, Model.SEDAN, Color.BLUE);
        System.out.println("Car 1 info: ");
        car1.display();
        
        System.out.println("Car 2 info: ");
        car2.display();
    }
}
