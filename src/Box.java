public class Box<T> {
    private T item;

    public void set(T item){
        this.item = item;
    }
    
    public T getItem(){
        return item;
    }
}

class Generic {
    public static void main(String[] args){
        Box<String> stringBox = new Box<>();
        stringBox.set("Hello");
        System.out.println(stringBox.getItem());
    

    Box<Integer> integerBox = new Box<>();
    integerBox.set(100);
    System.out.println(integerBox.getItem());
    }
}


