public class Main {
	
    public static void main(String[] args) {
        // Create an instance of Calculator
        Calculator calculator = new Calculator();

        // Demonstrate method overloading

        // Call method with two integers
        int sum1 = calculator.add(5, 10);
        System.out.println("Sum of 5 and 10: " + sum1); // Prints: Sum of 5 and 10: 15

        // Call method with three integers
        int sum2 = calculator.add(5, 10, 15);
        System.out.println("Sum of 5, 10, and 15: " + sum2); // Prints: Sum of 5, 10, and 15: 30

        // Call method with two doubles
        double sum3 = calculator.add(5.5, 10.5);
        System.out.println("Sum of 5.5 and 10.5: " + sum3); // Prints: Sum of 5.5 and 10.5: 16.0

        // Call method with an array of integers
        int[] numbers = {1, 2, 3, 4, 5};
        int sum4 = calculator.add(numbers);
        System.out.println("Sum of array elements: " + sum4); // Prints: Sum of array elements: 15
    }
}
