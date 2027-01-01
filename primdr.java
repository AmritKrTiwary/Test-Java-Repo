public class primdr{
    public static void main (String[] args){

        // Integers
        int a = 23;
        int b = 37;
        int sum = a + b;
        
        System.out.println (sum + " is the sum of two integers " + a + " and "+ b) ;

        //Can also use long and short in accordance with requirements

        // Double & Float
        double x, y, z;

        x = 3;
        y = 4;

        z = Math.sqrt(x*x + y*y);
        System.out.println ("Hypotenuse is "+ z);

        // Character
        char ch = 'X';
        System.out.println("Inital value is "+ ch);
        ch++;
        System.out.println("New value is "+ ch);

        // Boolean
        boolean bo;

        bo = false;
        System.out.println("b is "+ bo);
        bo = true;
        System.out.println(" b is "+ bo);


        
    }
}