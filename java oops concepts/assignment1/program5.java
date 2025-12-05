import java.util.Scanner;
public class program5 {
    public void addition(int a, int b){
        System.out.println(a+"+"+b+" ="+(a+b));
    } 
    public void subtraction(int a, int b){
        System.out.println(a+"-"+b+" ="+(a-b));
    }
    public void multiply(int a, int b){
        System.out.println(a+"X"+b+" ="+a*b);
    }

    public void divide(int a, int b){
        System.out.println(a+"/"+b+" ="+a/b);
    }

    public void remainder(int a, int b){
        System.out.println(a+" mod "+b+" ="+a%b);
    }
public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
        System.out.print("Enter first number ");
        int a = sc.nextInt();
        System.out.print("Enter second number ");
        int b =sc.nextInt();
        program5 obj= new program5();
        obj.addition(a,b);
        obj.subtraction(a,b);
        obj.multiply(a,b);
        obj.divide(a,b);
        obj.remainder(a,b);
}
}
