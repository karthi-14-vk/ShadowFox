import java.util.InputMismatchException;
import java.util.Scanner;

public class EnhancedCalculator {
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=== Enhanced Console Calculator ===");
        System.out.println("Welcome! Choose your operation mode:");
        
        while (true) {
            try {
                displayMainMenu();
                int choice = scanner.nextInt();
                
                switch (choice) {
                    case 1:
                        basicArithmetic();
                        break;
                    case 2:
                        scientificFunctions();
                        break;
                    case 3:
                        unitConversions();
                        break;
                    case 4:
                        System.out.println("Thank you for using Enhanced Calculator!");
                        return;
                    default:
                        System.out.println("Invalid choice! Please select 1-4.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine(); // Clear invalid input
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
            }
            
            System.out.println("\nPress Enter to continue...");
            scanner.nextLine();
            scanner.nextLine();
        }
    }
    
    private static void displayMainMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("MAIN MENU");
        System.out.println("=".repeat(40));
        System.out.println("1. Basic Arithmetic Operations");
        System.out.println("2. Scientific Functions");
        System.out.println("3. Unit Conversions");
        System.out.println("4. Exit");
        System.out.print("Enter your choice (1-4): ");
    }
    
    // ==================== BASIC ARITHMETIC ====================
    private static void basicArithmetic() {
        System.out.println("\n--- Basic Arithmetic Operations ---");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
        System.out.println("5. Modulus (%)");
        System.out.println("6. Power (^)");
        
        try {
            System.out.print("Choose operation (1-6): ");
            int operation = scanner.nextInt();
            
            System.out.print("Enter first number: ");
            double num1 = scanner.nextDouble();
            
            System.out.print("Enter second number: ");
            double num2 = scanner.nextDouble();
            
            double result = performBasicOperation(operation, num1, num2);
            System.out.printf("Result: %.4f\n", result);
            
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid numbers!");
            scanner.nextLine();
        } catch (ArithmeticException e) {
            System.out.println("Math Error: " + e.getMessage());
        }
    }
    
    private static double performBasicOperation(int operation, double num1, double num2) 
            throws ArithmeticException {
        switch (operation) {
            case 1: return num1 + num2;
            case 2: return num1 - num2;
            case 3: return num1 * num2;
            case 4: 
                if (num2 == 0) throw new ArithmeticException("Division by zero!");
                return num1 / num2;
            case 5: 
                if (num2 == 0) throw new ArithmeticException("Modulus by zero!");
                return num1 % num2;
            case 6: return Math.pow(num1, num2);
            default: throw new IllegalArgumentException("Invalid operation!");
        }
    }
    
    // ==================== SCIENTIFIC FUNCTIONS (Java Math Library) ====================
    private static void scientificFunctions() {
        System.out.println("\n--- Scientific Functions ---");
        System.out.println("1. Square Root (√)");
        System.out.println("2. Cube Root (∛)");
        System.out.println("3. Sine (sin)");
        System.out.println("4. Cosine (cos)");
        System.out.println("5. Tangent (tan)");
        System.out.println("6. Natural Logarithm (ln)");
        System.out.println("7. Base-10 Logarithm (log)");
        System.out.println("8. Factorial (!)");
        System.out.println("9. Absolute Value (|x|)");
        
        try {
            System.out.print("Choose function (1-9): ");
            int function = scanner.nextInt();
            
            System.out.print("Enter number: ");
            double number = scanner.nextDouble();
            
            double result = performScientificFunction(function, number);
            System.out.printf("Result: %.6f\n", result);
            
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid number!");
            scanner.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println("Math Error: " + e.getMessage());
        }
    }
    
    private static double performScientificFunction(int function, double number) 
            throws IllegalArgumentException {
        switch (function) {
            case 1: return sqrt(number);
            case 2: return cbrt(number);
            case 3: return sin(number);
            case 4: return cos(number);
            case 5: return tan(number);
            case 6: return ln(number);
            case 7: return log10(number);
            case 8: return factorial(number);
            case 9: return Math.abs(number);
            default: throw new IllegalArgumentException("Invalid function selected!");
        }
    }
    
    private static double sqrt(double n) {
        if (n < 0) throw new IllegalArgumentException("Square root of negative number!");
        return Math.sqrt(n);
    }
    
    private static double cbrt(double n) { return Math.cbrt(n); }
    private static double sin(double n) { return Math.sin(Math.toRadians(n)); }
    private static double cos(double n) { return Math.cos(Math.toRadians(n)); }
    private static double tan(double n) { return Math.tan(Math.toRadians(n)); }
    
    private static double ln(double n) {
        if (n <= 0) throw new IllegalArgumentException("Logarithm undefined for non-positive numbers!");
        return Math.log(n);
    }
    
    private static double log10(double n) {
        if (n <= 0) throw new IllegalArgumentException("Logarithm undefined for non-positive numbers!");
        return Math.log10(n);
    }
    
    private static double factorial(double n) {
        if (n < 0 || n != (int)n) {
            throw new IllegalArgumentException("Factorial only defined for non-negative integers!");
        }
        int num = (int)n;
        if (num > 20) throw new IllegalArgumentException("Factorial too large to compute!");
        
        long result = 1;
        for (int i = 2; i <= num; i++) {
            result *= i;
        }
        return result;
    }
    
    // ==================== UNIT CONVERSIONS ====================
    private static void unitConversions() {
        System.out.println("\n--- Unit Conversions ---");
        System.out.println("1. Temperature Conversion");
        System.out.println("2. Length Conversion");
        System.out.println("3. Weight Conversion");
        System.out.println("4. Currency Conversion (Basic)");
        
        try {
            System.out.print("Choose conversion type (1-4): ");
            int type = scanner.nextInt();
            
            switch (type) {
                case 1: temperatureConversion(); break;
                case 2: lengthConversion(); break;
                case 3: weightConversion(); break;
                case 4: currencyConversion(); break;
                default: System.out.println("Invalid conversion type!");
            }
            
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid choice!");
            scanner.nextLine();
        }
    }
    
    private static void temperatureConversion() {
        System.out.println("\nTemperature Conversion:");
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.println("3. Celsius to Kelvin");
        System.out.println("4. Kelvin to Celsius");
        
        try {
            System.out.print("Choose conversion (1-4): ");
            int choice = scanner.nextInt();
            
            System.out.print("Enter temperature value: ");
            double temp = scanner.nextDouble();
            double result = 0;
            String unit = "";
            
            switch (choice) {
                case 1: 
                    result = (temp * 9/5) + 32;
                    unit = "°F";
                    break;
                case 2: 
                    result = (temp - 32) * 5/9;
                    unit = "°C";
                    break;
                case 3: 
                    result = temp + 273.15;
                    unit = "K";
                    break;
                case 4: 
                    result = temp - 273.15;
                    unit = "°C";
                    break;
                default: 
                    System.out.println("Invalid choice!");
                    return;
            }
            
            System.out.printf("Result: %.2f %s\n", result, unit);
            
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid numbers!");
            scanner.nextLine();
        }
    }
    
    private static void lengthConversion() {
        System.out.println("\nLength Conversion:");
        System.out.println("1. Meters to Feet");
        System.out.println("2. Feet to Meters");
        System.out.println("3. Kilometers to Miles");
        System.out.println("4. Miles to Kilometers");
        System.out.println("5. Centimeters to Inches");
        System.out.println("6. Inches to Centimeters");
        
        try {
            System.out.print("Choose conversion (1-6): ");
            int choice = scanner.nextInt();
            
            System.out.print("Enter length value: ");
            double length = scanner.nextDouble();
            double result = 0;
            String unit = "";
            
            switch (choice) {
                case 1: result = length * 3.28084; unit = "feet"; break;
                case 2: result = length / 3.28084; unit = "meters"; break;
                case 3: result = length * 0.621371; unit = "miles"; break;
                case 4: result = length / 0.621371; unit = "kilometers"; break;
                case 5: result = length * 0.393701; unit = "inches"; break;
                case 6: result = length / 0.393701; unit = "centimeters"; break;
                default: System.out.println("Invalid choice!"); return;
            }
            
            System.out.printf("Result: %.4f %s\n", result, unit);
            
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid numbers!");
            scanner.nextLine();
        }
    }
    
    private static void weightConversion() {
        System.out.println("\nWeight Conversion:");
        System.out.println("1. Kilograms to Pounds");
        System.out.println("2. Pounds to Kilograms");
        System.out.println("3. Grams to Ounces");
        System.out.println("4. Ounces to Grams");
        
        try {
            System.out.print("Choose conversion (1-4): ");
            int choice = scanner.nextInt();
            
            System.out.print("Enter weight value: ");
            double weight = scanner.nextDouble();
            double result = 0;
            String unit = "";
            
            switch (choice) {
                case 1: result = weight * 2.20462; unit = "pounds"; break;
                case 2: result = weight / 2.20462; unit = "kilograms"; break;
                case 3: result = weight * 0.035274; unit = "ounces"; break;
                case 4: result = weight / 0.035274; unit = "grams"; break;
                default: System.out.println("Invalid choice!"); return;
            }
            
            System.out.printf("Result: %.4f %s\n", result, unit);
            
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid numbers!");
            scanner.nextLine();
        }
    }
    
    private static void currencyConversion() {
        System.out.println("\nBasic Currency Conversion (Static Rates):");
        System.out.println("1. USD to EUR (Rate: 0.85)");
        System.out.println("2. EUR to USD (Rate: 1.18)");
        System.out.println("3. USD to INR (Rate: 83.0)");
        System.out.println("4. INR to USD (Rate: 0.012)");
        
        try {
            System.out.print("Choose conversion (1-4): ");
            int choice = scanner.nextInt();
            
            System.out.print("Enter amount: ");
            double amount = scanner.nextDouble();
            double result = 0;
            String unit = "";
            
            switch (choice) {
                case 1: result = amount * 0.85; unit = "EUR"; break;
                case 2: result = amount * 1.18; unit = "USD"; break;
                case 3: result = amount * 83.0; unit = "INR"; break;
                case 4: result = amount * 0.012; unit = "USD"; break;
                default: System.out.println("Invalid choice!"); return;
            }
            
            System.out.printf("Result: %.2f %s\n", result, unit);
            System.out.println("Note: These are sample rates for demonstration purposes.");
            
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid numbers!");
            scanner.nextLine();
        }
    }
}