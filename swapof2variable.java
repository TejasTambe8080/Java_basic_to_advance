public class swapof2variable {
    public static void main(String[] args){
        String a = "Tejas";
        String b = "Tambe";
        System.out.println("Before swapping: a = " + a + ", b = " + b);
        String temp = a;
        a = b;
        b = temp;
        System.out.println("After swapping: a = " + a + ", b = " + b);
    }
}
