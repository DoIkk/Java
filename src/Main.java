// abstract class Animal {
//     String name;

//     public Animal(String name){
//         this.name = name;
//     }
//     abstract void makeSound();

//     public void sleep(){
//         System.out.println(name + " is sleeping...");
//     }

// }


// class Cat extends Animal{
//     public Cat(String name){
//         super(name);
//     }
// @Override
//     void makeSound(){
//         System.out.println(name + " says: Meow~");
//     }
// }

// class Dog extends Animal{
//     public Dog(String name){
//         super(name);
//     }

//     @Override
//     void makeSound(){
//         System.out.println(name + " says: Woof!");
//     }
// }

// public class Main{
//     public static void main(String[] args){
//         Animal dog = new Dog("buddy");
//         Animal cat = new Cat("Kitty");

//         dog.makeSound();
//         cat.makeSound();
        
//         dog.sleep();
//         dog.sleep();
//     }
// }