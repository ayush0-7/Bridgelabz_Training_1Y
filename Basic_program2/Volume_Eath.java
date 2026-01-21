public class Volume_Eath {
    public static void main(String[] args) {
        int r = 6378;
		double vol = (4/3)*3.14*Math.pow(r,3);
        System.out.println("Volume : "+vol);
    }
}
