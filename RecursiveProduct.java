import java.util.Scanner; 

public class RecursiveProduct { 
    
    public static double calculateProduct(double[] numbers, int index) {
        // Base case: if index reaches the end of the array, return 1
        if (index == numbers.length) { 
            return 1; 
        } 
        
        // Recursive case: multiply current element by product of remaining elements
        return numbers[index] * calculateProduct(numbers, index + 1); 
    } 

    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in); 
        final int COUNT = 5; 
        double[] numbers = new double[COUNT]; 
        
        System.out.println("===== Recursive Product Calculator ====="); 
        System.out.println("Please enter " + COUNT + " numbers:"); 
        
        // Collect numbers from the user
        for (int i = 0; i < COUNT; i++) { 
            System.out.print(" Enter number " + (i + 1) + ": "); 
            numbers[i] = scanner.nextDouble(); 
        } 
        
        // Call the recursive method starting at index 0
        double product = calculateProduct(numbers, 0); 
        
        // Display results
        System.out.println("\n----- Results -----"); 
        System.out.print("Numbers entered: "); 
        for (int i = 0; i < numbers.length; i++) { 
            System.out.print(numbers[i]); 
            if (i < numbers.length - 1) {
                System.out.print(" x "); 
            }
        } 
        System.out.println(); 
        System.out.printf("Product of all numbers: %.2f%n", product); 
        System.out.println("===================================="); 
        
        scanner.close(); 
    } 
}
