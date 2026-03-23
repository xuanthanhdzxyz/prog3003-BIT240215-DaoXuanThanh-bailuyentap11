package bai1.generic;

public class GenericMethodDemo {
    
    // Phương thức generic printArray
    public static <E> void printArray(E[] array) {
        System.out.print("Array elements: ");
        for (E element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        // Kiểm thử với mảng Integer
        Integer[] intArray = {1, 2, 3, 4, 5};
        System.out.println("Integer array:");
        printArray(intArray);
        
        // Kiểm thử với mảng String
        String[] strArray = {"Hello", "World", "Java", "Generic"};
        System.out.println("\nString array:");
        printArray(strArray);
        
        // Kiểm thử với mảng Double
        Double[] doubleArray = {1.1, 2.2, 3.3, 4.4};
        System.out.println("\nDouble array:");
        printArray(doubleArray);
    }
}