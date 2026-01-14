import java.util.Scanner;

public class EchoMessage {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.print("이름을 입력하세요.");
        String name = scanner.nextLine();
        System.out.print("나이를 입력하세요");
        String age = scanner.nextLine();
        System.out.println("안녕하세요. 저는 " + name + "이고, 나이는 " + age + "살 입니다.");
        
    }
}
