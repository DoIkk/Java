 interface Animal {
    // 메서드 정의 만
    public void sleep();
    void makeSound();
}

class Cat implements Animal {
    String name;
    public Cat(String name){
        this.name = name;
    }
    public void sleep(){
        System.out.println(name + " is sleeping...");
    }
    
    public void makeSound(){
        System.out.println(name + " says: Meow~");
    }
    
}

class Dog implements Animal {
    String name;
    public Dog(String name){
        this.name = name;
    }

    public void sleep(){
        System.out.println(name + " is sleeping...");
    }

    public void makeSound(){
        System.out.println(name + " says: Woof!");
    }

    
}

public class AnimalInterface {
    public static void main(String[] args){
        Animal dog = new Dog("Buddy");
        Animal cat = new Cat("Kitty");
        
        dog.makeSound();
        cat.makeSound();

        dog.sleep();
        try {
            Thread.sleep(10000);   // 10초 대기
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        cat.sleep();
    }

    
}
