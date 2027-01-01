package ClassObjMetha;

/* A program that uses the Vechile class

*/
public class Vechile {
    int passenger ; // number of passengers
    int fuelcap;    // fuel capacity in gallons
    int mpg;        // fuel consumption in miles per gallon
    }

//This class declares an object of type vechile
class VechileDemo {
    public static void main (String[] args){
        Vechile minivan = new Vechile ();
        int range;

        //assign values to field  in minivan
        minivan.passenger = 7;
        minivan.fuelcap = 16;
        minivan.mpg = 21;
        
        //compute the range assuming a full tank of gas
        range =  minivan.fuelcap * minivan.mpg;

        System.out.println("Minivan can carry " + minivan.passenger + " with a range of "+ range);
    }

}
