import java.util.Scanner;
public class program2 {
    public void message(String name){
        System.out.println("Hello");
        System.out.println(name);
    }
    public static void main(String[] args) {
        System.out.print("enter your name: ");
        Scanner sc = new Scanner(System.in);
        String name=sc.nextLine();
        program2 obj= new program2();
        obj.message(name);

    }
}
