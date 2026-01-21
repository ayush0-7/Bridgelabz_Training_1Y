import java.util.Scanner;

public class Circle_Area {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter radius : ");
        int r = in.nextInt();
        double area = (22/7)*r*r;
        System.out.println(area);
        in.close();
    }
}
