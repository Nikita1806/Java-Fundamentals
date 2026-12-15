public class OOPs {
    public static void main(String[] args) {
        Pen p1 = new Pen();
        Pen p2 = new Pen();

        p1.colour = "Pink";
        p1.tipSize = 5;

        p2.colour = "Blue";
        p2.tipSize = 7;

        System.out.println("Colour of P1 is " + p1.colour + " and Size is " + p1.tipSize + " mm.");

        p2.changeColor(p1.colour);
        p2.changeTipSize(p1.tipSize);

        System.out.println("Colour of P2 is " + p2.colour + " and Size is " + p2.tipSize + " mm.");
    }
}

class Pen{
    String colour;                           //non-static or Instance variable
    int tipSize;

    void changeColor(String setColour){     //non-static or Instance method
        colour = setColour;
    }

    void changeTipSize(int setTipSize){
        tipSize = setTipSize;
    }
}