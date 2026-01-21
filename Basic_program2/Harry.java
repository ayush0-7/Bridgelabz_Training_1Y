import java.util.Scanner;

public class Harry {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Birth year : ");
        int birthYear = in.nextInt();
        System.out.println("Enter Current YEar : ");
        int currentYear = in.nextInt();
        int age = currentYear-birthYear;
        System.out.println("Age : "+age);
        in.close();
    }
}