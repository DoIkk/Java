import java.util.ArrayList;
import java.util.List;

interface Animal {
    // 메서드 정의 만
    public void sleep();
    void makeSound();
}

class Cat implements Animal {
    String name;

    public void sleep(){
        System.out.println(name + " is sleeping...");
    }
    
    public void makeSound(){
        System.out.println(name + " says: Meow~");
    }
    
}

class Dog implements Animal {
    String name;

    public void sleep(){
        System.out.println(name + " is sleeping...");
    }

    public void makeSound(){
        System.out.println(name + " says: Woof!");
    }

    
}

class Tiger implements Animal {
    String name;

    public void sleep(){
        System.out.println(name + " is sleeping...");
    }

    public void makeSound(){
        System.out.println(name + " says: 어흥흥!");
    }

    
}

class Pig implements Animal {
    String name;


    public void sleep(){
        System.out.println(name + " is sleeping...");
    }

    public void makeSound(){
        System.out.println(name + " says: 꿀!");
    }

    
}

public class AnimalSoundDemo {
    public static void main(String[] args){
        List<Animal> animals = new ArrayList<>();
        animals.add(new Dog());
        animals.add(new Tiger());
        animals.add(new Cat());
        animals.add(new Pig());


        animals.stream().forEach(Animal::makeSound);
    }
}
