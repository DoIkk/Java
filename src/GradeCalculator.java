import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("점수를 입력하세요: ");
        int age = scanner.nextInt();
        if (age >= 90){
            System.out.println("A");
        }
        else if(age>= 80){
            System.out.println("B");
        }
        else if(age>= 70){
            System.out.println("C");
        }
        else if(age>= 60){
            System.out.println("D");
        }
        else {
            System.out.println("E");
        }
    }
}

