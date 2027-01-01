public class oper {
    /**
     * @param args
     */
    public static void main(String[] args){
    
        //Addition
        int a , b;
        a = 10;
        b = 20;
        int sum = a + b;
        System.out.println ("Sum is "+ sum);

        //Substraction
        int sub = a - b;
        System.out.println("Difference is "+ sub);

        //Multiplication
        int mul = a * b;
        System.out.println("Multiplication is "+ mul);

        //Division
        double div = b/a;
        System.out.println("Division is "+ div);

        //Modulus
        double mod = a % b;
        System.out.println("MOdulus is "+ mod);
        
        //Increment and decrement;
        System.out.println("Increment of first varible is "+ a++);
        System.out.println("Decrement of first variable is "+ a--);
        System.out.println("Increment of second variable is "+ b++);
        System.out.println("Decrement of seconfd operator is "+ b--);       
                        
    }
    
}
