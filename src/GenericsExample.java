class q<T> {
    private T val;
    public q(){}
    public q(T val){
        this.val = val;
    }


    public void setItem(T val){
        this.val = val;

    }
    
    public T getItem(){
        return val;
    }
    
}

public class GenericsExample {
    public static void main(String[] args) {
    // Integer 타입의 Box
    q<Integer> integerBox = new q<>();
    integerBox.setItem(10);
    System.out.println("Integer Value: " + integerBox.getItem());
    // String 타입의 Box
    q<String> stringBox = new q<>("Hello, Generics!");
    System.out.println("String Value: " + stringBox.getItem());
    }
    }