package org.example.basicStream;

import java.util.*;
import java.util.stream.Collectors;

public class ObjectBasedStream {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1, "Akash", "IT", 80000, Arrays.asList("Java", "Spring Boot", "MySQL")),
                new Employee(2, "Rahul", "HR", 60000, Arrays.asList("Java", "Python")),
                new Employee(3, "Vikas", "IT", 75000, Arrays.asList("Java", "Spring Boot", "Docker")),
                new Employee(4, "Neha", "Finance", 90000, Arrays.asList("Python", "MySQL")),
                new Employee(5, "Priya", "HR", 70000, Arrays.asList("Java", "Spring Boot", "MySQL"))
        );

        // 1) Find all employees whose salary is greater than 70,000.
        List<String> higherSalariedEmployee = employees.stream().filter(e -> e.getSalary() > 70000)
                .map(Employee::getName).toList();
        System.out.println("Employees having salary greater than 70000 are : ");
        for(String empName : higherSalariedEmployee){
            System.out.println(empName);
        }

        // 2) Sort the employees by salary in ascending order using Stream API.
        List<Employee> employeeSortedAccordingToSalary = employees.stream().sorted(Comparator.comparing(Employee::getSalary)).toList();
        System.out.println("Employees list after sorting based on salary : ");
        for(Employee emp : employeeSortedAccordingToSalary){
            System.out.println("empName -> "+emp.getName() + " :: "+"salary -> "+emp.getSalary());
        }

        // 3) Find the employee with the highest salary using Stream API.
        Employee employeeWithHighestSalary = employees.stream().max(Comparator.comparing(Employee::getSalary)).get();
        System.out.println("Employee having highest salary is :: empName -> "+employeeWithHighestSalary.getName()
                + " :: salary -> "+employeeWithHighestSalary.getSalary());

        // 4) Find the employee having the second-highest distinct salary.
        double secondHighestSalary = employees.stream()
                .map(Employee::getSalary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow();

        Employee employeeWithSecondHighestSalary = employees.stream()
                .filter(e -> e.getSalary() == secondHighestSalary)
                .findFirst()
                .orElseThrow();
        System.out.println("Employee having second highest salary is :: empName -> "+employeeWithSecondHighestSalary.getName()
                + " :: salary -> "+employeeWithSecondHighestSalary.getSalary());

        // 5) Find all employees who belong to the IT department.
        List<Employee> ITDepartmentEmployees = employees.stream().filter(e -> e.getDepartment().equals("IT")).toList();
        System.out.println("Employees belongs to IT department are : ");
        for (Employee emp : ITDepartmentEmployees){
            System.out.println("empName -> "+ emp.getName());
        }

        // 6) Find number of employees present in each department.
        Map<String, Long> employeesPerDepartment = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        System.out.println("Employees count per department is : ");
        for(Map.Entry<String, Long> entry : employeesPerDepartment.entrySet())
            System.out.println("Department -> "+entry.getKey() + " :: count -> "+entry.getValue());

        // 7) Find the average salary of all employees.
        double avgSalary = employees.stream().mapToDouble(Employee::getSalary).average().orElse(0.0);
        System.out.println("The average salary of all employees -> "+ avgSalary);

        // 8) Find the highest salary for each department.
        Map<String, Double> highestSalaryPerDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)),
                                optEmp -> optEmp.get().getSalary())));

        System.out.println("Highest salary of each department is : ");
        for(Map.Entry<String, Double> entry : highestSalaryPerDepartment.entrySet())
            System.out.println("Department -> "+entry.getKey() + " :: highest salary -> "+entry.getValue());

        // 9) Find the highest-paid employee in each department.
        Map<String, Employee> highestPaidEmployeePerDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparing(Employee::getSalary)),
                        optEmp -> optEmp.get())));

        System.out.println("Highest salaried employee of each department is : ");
        for(Map.Entry<String, Employee> entry : highestPaidEmployeePerDepartment.entrySet())
            System.out.println("Department -> "+entry.getKey() + " :: highest salary -> "+entry.getValue());

        // 10) Group all employees by their department.
        Map<String, List<Employee>> groupedEmployeesAccordingToDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        System.out.println("Employees after grouping them based on department");
        for(Map.Entry<String, List<Employee>> groupedEmployee: groupedEmployeesAccordingToDept.entrySet()){
            System.out.println("Department -> "+groupedEmployee.getKey() + "Employees -> "+groupedEmployee.getValue() );
        }

        // 11) Group only the employee names by department.
        Map<String, List<String>> groupedEmployeesNamesAccordingToDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.mapping(
                        Employee::getName,Collectors.toList()
                )));

        System.out.println("Employees in each department : ");
        for(Map.Entry<String, List<String>> groupedEmployee: groupedEmployeesNamesAccordingToDept.entrySet()){
            System.out.println("Department -> "+groupedEmployee.getKey() + "Employees -> "+groupedEmployee.getValue() );
        }

        // 12) Calculate the total salary paid by each department.
        Map<String, Double> totalSalaryPerDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.summingDouble(Employee::getSalary)));
        System.out.println("The total salary paid by each department is : ");
        for(Map.Entry<String, Double> departmentSalary : totalSalaryPerDepartment.entrySet())
            System.out.println("Department -> + "+departmentSalary.getKey() + " :: total salary -> "+departmentSalary.getValue());

        // 13) Calculate the average salary for each department.
        Map<String, Double> avgSalaryPerDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
        System.out.println("The average salary paid by each department is : ");
        for(Map.Entry<String, Double> departmentSalary : avgSalaryPerDepartment.entrySet())
            System.out.println("Department -> + "+departmentSalary.getKey() + " :: total salary -> "+departmentSalary.getValue());

        // 14) Highest-Paid Employee Per Department Using maxBy(), solve it without collectingAndThen().
        Map<String, Optional<Employee>> highestSalariedEmployeePerDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.maxBy(
                        Comparator.comparingDouble(Employee::getSalary)
                )));
        System.out.println("The highest salaried employee of each department is : ");
        for (Map.Entry<String, Optional<Employee>> department : highestSalariedEmployeePerDept.entrySet())
            System.out.println("Department name -> "+department.getKey()+" :: employee -> "+department.getValue());

        // 15) Find the second-highest distinct salary in each department.
        Map<String, Optional<Double>> secondHighestSalaryPerDept = employees.stream().
                collect(Collectors.groupingBy(Employee::getDepartment, Collectors.collectingAndThen(
                        Collectors.mapping(Employee::getSalary, Collectors.toList()),
                        optEmp -> optEmp.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst())
                ));

        System.out.println("Second highest salary per department is : ");
        for(Map.Entry<String, Optional<Double>> dept : secondHighestSalaryPerDept.entrySet())
            System.out.println("Department name -> "+dept.getKey() + " :: second highest salary -> "+dept.getValue());

        // 16) Find the departments whose average salary is greater than 70,000.
        List<String> deptWithHigherSalary = employees.stream().
                collect(Collectors.groupingBy(Employee :: getDepartment, Collectors.averagingDouble(Employee::getSalary)
                )).entrySet().stream().filter(value -> value.getValue() > 70000).map(Map.Entry::getKey).toList();

        System.out.println("Departments with average salary greater than 70000 are : ");
        for (String deptName : deptWithHigherSalary)
            System.out.println(deptName);

        // 17) Find the department whose total salary is the highest.
        String deptWithHighestSalary = employees.stream().collect(Collectors.groupingBy(
                Employee::getDepartment, Collectors.summingDouble(Employee::getSalary)
                )).entrySet().stream().max(Comparator.comparing(Map.Entry::getValue)).map(Map.Entry::getKey).orElse(null);
        System.out.println("Department having highest salary is : " + deptWithHighestSalary);

        // 18) Given the same employees, sort them:
        // 1.First by department alphabetically
        // 2.Within the same department, by salary in descending order

        List<Employee> sortedEmployeeList = employees.stream()
                .sorted(Comparator.comparing(Employee::getDepartment).thenComparing(Employee::getSalary, Comparator.reverseOrder())).toList();
        System.out.println("Employee sorted on the basis of department and then salary : ");
        for (Employee emp : sortedEmployeeList)
            System.out.println(emp);

        // 19) Find the top 3 employees based on salary.
        List<Employee> highestPaidEmployee = employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary, Comparator.reverseOrder())).limit(3).toList();

        System.out.println("Top 3 highest paid employee of the company are : ");
        for (Employee emp : highestPaidEmployee)
            System.out.println(emp);

        // 20) Get all distinct skills
        List<String> uniqueSkills = employees.stream().flatMap(emp -> emp.getSkills().stream()).distinct().toList();
        System.out.println("The distinct skills of all the employees are : "+uniqueSkills);

        // 21) Find employees who have Java skill
        List<Employee> employeesWithParticularSkill = employees.stream().
                filter(emp -> emp.getSkills().contains("Java")).toList();
        System.out.println("Employees having java as a skill are : ");
        for (Employee emp : employeesWithParticularSkill)
            System.out.println(emp);

        // 22) Count employees per skill
        Map<String, Long> employeesPerSkill = employees.stream()
                .flatMap(emp -> emp.getSkills().stream())
                .collect(Collectors.groupingBy(skill -> skill, Collectors.counting()));

        System.out.println("The employees count per skill is : ");
        for(Map.Entry<String, Long> empPerSkill : employeesPerSkill.entrySet())
            System.out.println("Skill -> "+empPerSkill.getKey() + " :: Employee count -> "+empPerSkill.getValue());

        // 23) Find the most frequently occurring skill.
        String mostFrequentOccurringSkill = employees.stream()
                .flatMap(emp -> emp.getSkills().stream())
                .collect(Collectors.groupingBy(skill -> skill, Collectors.counting()))
                .entrySet().stream().max(Comparator.comparing(Map.Entry::getValue)).map(Map.Entry::getKey).orElse(null);

        System.out.println("Most frequent occurring skill is : "+ mostFrequentOccurringSkill);

        // 24) Count employees by skill and if any employee has duplicate skill then don't count it
        Map<String, Long> employeesPerUniqueSkill = employees.stream()
                .flatMap(emp -> emp.getSkills().stream().distinct())
                .collect(Collectors.groupingBy(skill -> skill, Collectors.counting()));

        System.out.println("The employees count per unique skill is : ");
        for(Map.Entry<String, Long> empPerUniqueSkill : employeesPerUniqueSkill.entrySet())
            System.out.println("Skill -> "+empPerUniqueSkill.getKey() + " :: Employee count -> "+empPerUniqueSkill.getValue());

        // 25) Employees with more than 1 skill
        List<Employee> empWithMoreSkills = employees.stream()
                .filter(employee -> employee.getSkills().stream().distinct().count() > 1).toList();
        System.out.println("Employees with more than 1 skills are : ");
        for (Employee emp : empWithMoreSkills)
            System.out.println(emp);

        // 26) Employees having both Java and Spring Boot
        List<Employee> empWithJavaSpringSkill = employees.stream()
                .filter(employee -> employee.getSkills().contains("Java") && employee.getSkills().contains("Spring Boot")).toList();

        System.out.println("Employees having both Java and Spring Boot skills are : ");
        for(Employee emp : empWithJavaSpringSkill)
            System.out.println(emp);
    }
}
