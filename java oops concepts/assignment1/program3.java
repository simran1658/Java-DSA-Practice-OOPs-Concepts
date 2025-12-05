import java.util.Scanner;
public class program3 {
public void multiply(int a, int b){
    System.out.println(a+"X"+b+" ="+a*b);
}

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter first number");
        int a = sc.nextInt();
        System.out.print("Enter second number");
        int b =sc.nextInt();
        program3 obj= new program3();
        obj.multiply(a,b);
    }
}
