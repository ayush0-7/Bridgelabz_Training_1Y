import java.util.Scanner;

public class Sam {
    public static void main(String[] args) {
        Scanner in  = new Scanner(System.in);
        System.out.println("Enter marks of Maths , Physics & Chemistry : ");
        int maths = in.nextInt();
        int phy = in.nextInt();
		int chem =in.nextInt();
		double avg = (maths + phy+chem)/100;
		System.out.println(avg);
        in.close();
    }
}
