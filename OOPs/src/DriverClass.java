public class DriverClass {
    String name;                 //Instance Variable
    static String dateOfLicence;  // Static Variable
    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.drive();                    //instance  method call
        System.out.println(myCar.drive());
        myCar.addFuel(4);
        System.out.println(myCar.drive());
        System.out.println(myCar.color);     //without constructor, color should be null. But because of Constructor its showing BLACK


        DriverClass myDriver = new DriverClass();
        myDriver.name = "Nikita";                      //use of Instance variable (Object needed)
        dateOfLicence = "June";                        // use of Static Variable (No need of Object)
        myDriver.dateOfLicence = "June";             //we can use static variable also by adding object (not recommended)
    }
}
