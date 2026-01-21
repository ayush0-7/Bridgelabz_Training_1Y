import java.util.Scanner;

public class volume_of_cylinder {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Height : ");
        int  h = in.nextInt();
        System.out.println("Enter Radius : ");
        int r = in.nextInt();
        double vol = 3.14*r*r*h;
        System.out.println(vol);
        in.close();
    }
}
