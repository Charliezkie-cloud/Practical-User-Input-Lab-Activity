public class InchesToFeet {
    public static void main(String[] args) {
        System.out.println("Basic Inches to Feet Conversion by Charles Henry M. Tinoy Jr.");

        // E input ang inches
        int inches = 86;

        // E divide ang inches by 12
        int feet = inches / 12;

        // Kuhaa ang modulo sa inches by 12
        int remainder = inches % 12;

        // E display ang output
        System.out.println("==================");
        System.out.println("Input:");
        System.out.printf("Inches: %d\n", inches);
        System.out.println("==================");
        System.out.println("Result:");
        System.out.printf("Is equal to %d feet and %d inches\n", feet, remainder);
        System.out.println("==================");
    }
}
