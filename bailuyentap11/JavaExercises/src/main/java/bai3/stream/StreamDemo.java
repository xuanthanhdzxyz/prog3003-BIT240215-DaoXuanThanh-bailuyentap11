package bai3.stream;

import java.util.*;
import java.util.stream.Collectors;

public class StreamDemo {
    public static void main(String[] args) {
        // Tạo danh sách nhân viên
        List<Employee> employees = Arrays.asList(
            new Employee(1, "Alice", 1200),
            new Employee(2, "Bob", 800),
            new Employee(3, "Charlie", 1500),
            new Employee(4, "David", 950),
            new Employee(5, "Eve", 2000)
        );
        
        System.out.println("All employees:");
        employees.forEach(System.out::println);
        
        // 1. Lấy danh sách tên nhân viên có lương > 1000
        // 2. Sắp xếp theo thứ tự alphabet
        // 3. Gom kết quả về List
        List<String> highSalaryNames = employees.stream()
            .filter(emp -> emp.getSalary() > 1000)
            .map(Employee::getName)
            .sorted()
            .collect(Collectors.toList());
        
        System.out.println("\nEmployees with salary > 1000 (sorted by name):");
        highSalaryNames.forEach(System.out::println);
        
        // Hiển thị thông tin chi tiết
        System.out.println("\nDetailed information:");
        employees.stream()
            .filter(emp -> emp.getSalary() > 1000)
            .sorted(Comparator.comparing(Employee::getName))
            .forEach(emp -> System.out.println(emp.getName() + " - $" + emp.getSalary()));
    }
}