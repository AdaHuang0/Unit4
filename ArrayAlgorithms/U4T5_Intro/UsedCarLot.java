package U4T5_Intro;

import java.util.ArrayList;

public class UsedCarLot {
    private ArrayList<Car> inventory = new ArrayList<Car>();
    public void setEmpty() {
        inventory = new ArrayList<Car>();
    }

    public ArrayList<Car> getInventory() {
        return inventory;
    }

    public void addCar(Car car) {
        inventory.add(car);
    }

    public boolean swap(int inv1, int inv2) {

        if (inv1 >= 0 && inv2 >= 0 && inv1 < inventory.size() && inv2 < inventory.size()) {
            Car replaced = inventory.get(inv1);
            inventory.set(inv1, inventory.get(inv2));
            inventory.set(inv2, replaced);
            return true;
        }
        return false;


    }



    public void addCar(int indexToAdd, Car carToAdd) {

        /* IMPLEMENT ME */
        inventory.add(indexToAdd, carToAdd);

    }

    public Car sellCarShift(int indexOfCarToSell) {

        /* IMPLEMENT ME */
        Car rem = inventory.get(indexOfCarToSell);
        inventory.remove(indexOfCarToSell);
        return rem;

    }



    public Car sellCarNoShift(int indexOfCarToSell) {

        /* IMPLEMENT ME */
        Car rep = inventory.get(indexOfCarToSell);
        inventory.set(indexOfCarToSell, null);
        return rep;

    }



    public void moveCar(int indexOfCarToMove, int destinationIndex) {

        /* IMPLEMENT ME */
        Car temp = inventory.get(indexOfCarToMove);
        sellCarNoShift(indexOfCarToMove);
        addCar(destinationIndex, temp);

    }



}
