package Type_n_Const;

public class PrimitiveType {
    public static void main(String[] args) {
        // boolean: true or false
        boolean bln = true;
        System.out.println("Boolean:" + bln);

        //byte: целое (1 байт)
        byte bt = -127;
        System.out.println("Byte:" + bt);

        //short: целое (2 байта)
        short shrt = 567;
        System.out.println("Short:" + shrt);

        //int: целое (4 байта)
        int intgr = 456123;
        System.out.println("Int:" + intgr);

        //long: целое (8 байт)
        long lng = 123456789;
        System.out.println("Long:" + lng);

        //double: с плавающей точкой (8 байт)
        double dbl = 1.2;
        System.out.println("Double:" + dbl);

        //float: с плавающей точкой (4 байта)
        float flt = 1.23f;
        System.out.println("Float:" + flt);

        //char: одиночный символ в utf-16 (2 байта)
        char chr1 = 'A';
        char chr2 = 102;
        System.out.println("Char:" + chr1);
        System.out.println("Char:" + chr2);


    }
}