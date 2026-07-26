public class InstanceVariableNmethod {
    public static void main(String[] args) {
        System.out.println("Learning Instance Variable and Instance Method");
    }
}
    class Car{
    int  noOfWheels;                         //instance variable
    float maxSpeed;                         //instance variable
    float currentFuelInLiters;              //instance variable
    int noOfSeats;                          //instance variable
    String color;

        Car(){                            //Constructor
            noOfWheels = 4;
            color = "Black";
        }

    public float drive() {                      //instance method
        if (currentFuelInLiters == 0) {
            System.out.println("Car is out of Fuel.");
        } else if (currentFuelInLiters < 5) {
            System.out.println("Car is in reserved Mode, please refuel");
            currentFuelInLiters--;
        } else {
            System.out.println("Car is Driving.");
            currentFuelInLiters--;
        }
        return currentFuelInLiters;
    }

    public void addFuel(float fuel){            //instance method
        currentFuelInLiters += fuel;
    }
}
