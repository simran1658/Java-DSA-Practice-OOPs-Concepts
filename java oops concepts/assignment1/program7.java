import java.util.Scanner;
public class program7 {
    public void average(int a, int b, int c){
        System.out.println("Average of three numbers is: "+(a+b+c)/3);
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b =sc.nextInt();
        System.out.print("Enter third number: ");
        int c= sc.nextInt();
        program7 obj = new program7();
        obj.average(a,b,c);
    }
}
