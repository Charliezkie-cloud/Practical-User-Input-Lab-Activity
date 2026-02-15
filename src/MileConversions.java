public class MileConversions {
    public static void main(String[] args) {
        System.out.println("Basic Mile Conversion by Charles Henry M. Tinoy Jr.");

        // E declare or input ang miles
        double miles = 1;

        // E declare ug calculate the inches, feet and yards
        double inches = miles * 63360;
        double feet = miles * 5280;
        double yards = miles * 1760;

        // Unya e display ang output
        System.out.println("==============================");
        System.out.println("Input:");
        System.out.printf("Miles: %.2f\n", miles);
        System.out.println("==============================");
        System.out.println("Result:");
        System.out.printf("In inches: %.2f\n", inches);
        System.out.printf("In feet: %.2f\n", feet);
        System.out.printf("In yards: %.2f\n", yards);
        System.out.println("==============================");
    }
}