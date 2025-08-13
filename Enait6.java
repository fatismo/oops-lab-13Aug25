import java.util.Scanner;

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    
    public Employee() {
        this.id = 0;
        this.name = "";
        this.department = "";
        this.salary = 0.0;
    }

    
    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

   
    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {
    private double bonus;

    
    public Manager() {
        super();
        this.bonus = 0.0;
    }

    
    public Manager(int id, String name, String department, double salary, double bonus) {
        super(id, name, department, salary);
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

   
    
    public void display() {
        super.display();
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary (Salary + Bonus): " + (getSalary() + bonus));
    }

    public double getTotalSalary() {
        return getSalary() + bonus;
    }
}



public class Enait6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of managers: ");
        int n = sc.nextInt();

        Manager[] managers = new Manager[n];

       
        for (int i = 0; i < n; i++) {
            System.out.println("Enter details for manager " + (i + 1) + ":");
            System.out.print("ID: ");
            int id = sc.nextInt();
            sc.nextLine();  
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Department: ");
            String dept = sc.nextLine();
            System.out.print("Salary: ");
            double salary = sc.nextDouble();
            System.out.print("Bonus: ");
            double bonus = sc.nextDouble();

            managers[i] = new Manager(id, name, dept, salary, bonus);
        }

        
        Manager maxManager = managers[0];
        for (int i = 1; i < n; i++) {
            if (managers[i].getTotalSalary() > maxManager.getTotalSalary()) {
                maxManager = managers[i];
            }
        }

        System.out.println("\nManager with maximum total salary:");
        maxManager.display();

        sc.close();
    }
}

