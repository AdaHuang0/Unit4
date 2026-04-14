
package U4T7;
import U4T5_Intro.Car;

import java.util.ArrayList;

import java.util.Arrays;
public class Runner {
    public static void main(String[] args) {
        // create an array with the known values
        Car car1 = new Car("Durango", 23000);
        Car car2 = new Car("Mustang", 12500);
        Car car3 = new Car("Ram", 17200);
        Car[] carsArray = {car1, car2, car3};



// use the Arrays.asList utility method to convert the array to a list "inline"

        ArrayList<Car> carList = new ArrayList<Car>(Arrays.asList(carsArray));

        System.out.println(carList);
    }
}
