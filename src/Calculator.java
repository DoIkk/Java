import java.util.Scanner;

public class Calculator {
    public static void main(String[] args){
        System.out.print("첫 번째 숫자: ");
        Scanner scanner = new Scanner(System.in);
        int num1 = scanner.nextInt();
        System.out.print("연산자(+ - * /): ");
        String op = scanner.next();
        System.out.print("두 번째 숫자: ");
        int num2 = scanner.nextInt();
        
        int result = 0;
        switch (op) {
            case "+" -> result = num1 + num2;
            case "-" -> result = num1 - num2;
            case "*" -> result = num1 * num2;
            case "/" ->{
                if (num2 == 0){
                    System.out.println("0으로 나눌 수 없습니다.");
                }
                else{
                    result = num1 / num2;
                }
            }
            default -> {
                System.out.println("잘못된 선택");
                scanner.close();

        }
        }
        
        System.out.println("결과 " + result);

    }
}
