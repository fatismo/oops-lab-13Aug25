import java.util.Scanner;


abstract class ThreeDObject {
    
     abstract double area();
     abstract double volume();
}

// Box
class Box extends ThreeDObject {
    double length, width, height;

    public Box(double length, double width, double height) {
        this.length = length;
        this.width = width;
        this.height = height;
    }

    double area() {
       
        return 2 * (length * width + length * height + width * height);
    }

   
    double volume() {
        
        return length * width * height;
    }
}

// Cube 
class Cube extends ThreeDObject {
    double side;

    public Cube(double side) {
        this.side = side;
    }

    
    double area() {
 
        return 6 * side * side;
    }

    
    double volume() {
        
        return side * side * side;
    }
}

// Cylinder 
class Cylinder extends ThreeDObject {
    double radius, height;

    public Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    
    double area() {
        
        return 2 * Math.PI * radius * (height + radius);
    }

   
    double volume() {
        
        return Math.PI * radius * radius * height;
    }
}

// Cone 
class Cone extends ThreeDObject {
    double radius, height;

    public Cone(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    
    double area() {
        
        double slantHeight = Math.sqrt(radius * radius + height * height);
        return Math.PI * radius * (slantHeight + radius);
    }

  
    double volume() {
        
        return (1.0 / 3.0) * Math.PI * radius * radius * height;
    }
}

public class Enait5{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Box 
        System.out.println("Enter length, width and height of the Box:");
        double boxLength = sc.nextDouble();
        double boxWidth = sc.nextDouble();
        double boxHeight = sc.nextDouble();
        Box box = new Box(boxLength, boxWidth, boxHeight);
        
         System.out.printf("Box Surface Area: %.2f\n", box.area());
        System.out.printf("Box Volume: %.2f\n", box.volume());

        // Cube
        System.out.println("Enter side of the Cube:");
        double cubeSide = sc.nextDouble();
        Cube cube = new Cube(cubeSide);
        
        System.out.printf("Cube Surface Area: %.2f\n", cube.area());
        System.out.printf("Cube Volume: %.2f\n", cube.volume());

        // Cylinder
        System.out.println("Enter radius and height of the Cylinder:");
        double cylRadius = sc.nextDouble();
        double cylHeight = sc.nextDouble();
        Cylinder cylinder = new Cylinder(cylRadius, cylHeight);
        
        System.out.printf("Cylinder Surface Area: %.2f\n", cylinder.area());
        System.out.printf("Cylinder Volume: %.2f\n", cylinder.volume());

        // Cone 
        System.out.println("Enter radius and height of the Cone:");
        double coneRadius = sc.nextDouble();
        double coneHeight = sc.nextDouble();
        Cone cone = new Cone(coneRadius, coneHeight);


        System.out.printf("Cone Surface Area: %.2f\n", cone.area());
        System.out.printf("Cone Volume: %.2f\n", cone.volume());

        sc.close();
    }
}

