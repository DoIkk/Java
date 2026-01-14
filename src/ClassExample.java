public class ClassExample {
    public static void main(String[] args){
        String skala = "스칼라"; 
        Class<?> clazz = skala.getClass(); // skala가 어떤 클래스에서 만들어졌는지 알려줘라

        System.out.println("클래스 이름: " + clazz.getName()); // java.lang.String
        System.out.println("슈퍼 클래스: " + clazz.getSuperclass()); 


    }
}
