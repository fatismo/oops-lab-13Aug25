//Write a program to show the concept of overriding.

class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    
    void sound() {
        System.out.println("Dog barks");
    }
}

public class Enait4 {
    public static void main(String[] args) {
        Animal myAnimal = new Animal();
        myAnimal.sound();  

        Dog myDog = new Dog();
        myDog.sound();    

       
        Animal myAnimalDog = new Dog();
        myAnimalDog.sound();  
    }
}

