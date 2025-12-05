import java.util.Scanner;
public class program4 {
public void divide(int a, int b){
    System.out.println(a+"/"+b+" ="+a/b);
}

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter first number ");
        int a = sc.nextInt();
        System.out.print("Enter second number ");
        int b =sc.nextInt();
        program4 obj= new program4();
        obj.divide(a,b);
    }
}
