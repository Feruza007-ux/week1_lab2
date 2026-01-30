public class task2 {
    public static void main(){
        System.out.print("---------------------- \n");
        System.out.print("Java's primitive Types \n" );
        System.out.print("(printf table example) \n");
        System.out.printf("|%-10s|%-10s|%-6s|%n", "CATEGORY", "NAME","BITS");
        System.out.print("-------------------------- \n");
        System.out.printf("|%-12s|%-10s|%04d|%n", "Floating", "double", 64 ) ;
        System.out.printf("|%-12s|%-10s|%04d|%n", "Floating", "float", 32);
        System.out.printf("|%-12s|%-10s|%04d|%n", "Integral", "long", 64);
        System.out.printf("|%-12s|%-10s|%04d|%n", "Integral", "int", 32);
        System.out.printf("|%-12s|%-10s|%04d|%n", "Integral", "char", 16);
        System.out.printf("|%-12s|%-10s|%04d|%n", "Integral", "short", 16);
        System.out.printf("|%-12s|%-10s|%04d|%n", "Integral", "byte", 8);
        System.out.printf("|%-12s|%-10s|%04d|%n", "Boolean", "boolean", 1);

    }
}
