package Learning.PrimitiveDataTypes;

public class Demo1 {
    public static void main(String[] args) {
        // Integral numbers
            // byte
            // short
            // int
            // long

        byte age1 = 20;
        short age2 = 20;
        int age3 = 20;
        long age4 = 20444444444444l;

        System.out.println(Byte.MIN_VALUE);
        System.out.println(Byte.MAX_VALUE);

        System.out.println(Short.MIN_VALUE);
        System.out.println(Short.MAX_VALUE);

        System.out.println(Integer.MIN_VALUE);
        System.out.println(Integer.MAX_VALUE);

        System.out.println(Long.MIN_VALUE);
        System.out.println(Long.MAX_VALUE);

        // decimal numbers
        // float
        // boolean

        float mySalary = 1000.1112332323232322f;
        double yourSalary = 1000.11112342322323232;

        System.out.println(Float.MIN_VALUE);
        System.out.println(Float.MAX_VALUE);

        System.out.println(Double.MIN_VALUE);
        System.out.println(Double.MAX_VALUE);

        // characters
        // char

        char initial = 'A';
        System.out.println((int) Character.MIN_VALUE);
        System.out.println((int) Character.MAX_VALUE);

        char heartSymbol = 10084;
        System.out.println(heartSymbol);

        char hindiChar = 2309;
        System.out.println(hindiChar);

        char rightSymbol = '\u27A4';
        System.out.println(rightSymbol);

        for(int  i = 0; i < 128; i++){
            System.out.println((char) i);
        }

        // booleans
             // boolean

        boolean isEligible = false;
        System.out.println(isEligible);

    }
}
