import java.util.Scanner;

public class Cel_to_Fahrenheit {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Celcius : ");
        int c = in.nextInt();
        double fahrenheit = (c*(9/5))+32;
        System.out.println(fahrenheit);
        in.close();
    }
}
