//Write a program to implement the concept of pass by value and pass by reference.

public class Enait3 {
    
    static void changeValue(int x) {
        x = 10;  
    }

   
    static int changeValueAndReturn(int x) {
        x = 10;
        return x;
    }

    public static void main(String[] args) {
        int a = 5;

     
        changeValue(a);
        System.out.println("After changeValue(a): " + a);  // 5

        
        a = changeValueAndReturn(a);
        System.out.println("After changeValueAndReturn(a): " + a);  // 10
    }
}

