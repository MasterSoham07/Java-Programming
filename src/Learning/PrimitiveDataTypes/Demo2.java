package Learning.PrimitiveDataTypes;

public class Demo2 {
    public static void main(String[] args) {
        int a = 10; // 4 bytes
        long b = a; // 8 bytes
        float c = a; // 4 bytes
        double d = a; // 8 bytes

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

        float f = 1.7f;
//        int g = f;
        int g = (int) f;
        System.out.println(g);

        // Widening or implicit conversion, automatic conversion

        byte byteValue = 10; // 1 byte
        short shortValue = byteValue; // 2 bytes
        int intValue = shortValue;  // 4 bytes
        long longValue = intValue;  // 8 bytes
        float floatValue = longValue;  // 4 bytes
        double doubleValue = floatValue;  // 8 bytes

        System.out.println("byte: " + byteValue);
        System.out.println("short: " + shortValue);
        System.out.println("int: " + intValue);
        System.out.println("long: " + longValue);
        System.out.println("float: " + floatValue);
        System.out.println("double: " + doubleValue);

        char charValue = 'A';
        int intValueChar = charValue; // Widening conversion form char to int

        System.out.println("char: " + charValue);
        System.out.println("int: " + intValueChar);

        float floatValueChar = charValue; // Widening conversion form char to float

        System.out.println("char: " + charValue);
        System.out.println("float: " + floatValueChar);


    }
}
