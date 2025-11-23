public class Calculator {

    private static int total_calculations = 0;
    protected static int last_calc = 0;
    public static String calculator_name = "Simple Calculator";

    public static int add(int a, int b) {
        int result = a + b;
        last_calc = result;
        total_calculations++;
        return result;
    }

    protected static int subtract(int a, int b) {
        int result = a - b;
        last_calc = result;
        total_calculations++;
        return result;
    }

    // optional features: multiply and divide
    public static int multiply(int a, int b) {
        int result = a * b;
        last_calc = result;
        total_calculations++;
        return result;
    }

    public static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Cannot divide by zero.");
            return Double.NaN;
        }
        double result = a / b;
        last_calc = (int) result; // store integer portion
        total_calculations++;
        return result;
    }

    private static void resetCalculator() {
        last_calc = 0;
    }

    public static void monthlyReset() {
        System.out.println("Monthly reset performed.");
        resetCalculator();
    }

    public static void showTotalCalculations() {
        System.out.println("Total calculations: " + total_calculations);
    }

    public static void showLastResult() {
        int lastResult = 999; // variable shadowing
        System.out.println("Shadowed last result: " + lastResult);
        System.out.println("Actual last result: " + last_calc);
    }

    public static void main(String[] args) {

        System.out.println("Calculator Name: " + calculator_name);
        System.out.println("Add 10 + 5 = " + add(10, 5));
        System.out.println("Subtract 20 - 8 = " + subtract(20, 8));
        System.out.println("Multiply 4 * 7 = " + multiply(4, 7));
        System.out.println("Divide 50 / 2 = " + divide(50, 2));

        showLastResult();
        showTotalCalculations();
        monthlyReset();
        showLastResult(); // to check if monthlyReset works
    }
}
