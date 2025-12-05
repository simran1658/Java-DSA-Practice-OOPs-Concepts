import java.util.Scanner;
public class program9 {
    public void swap(int a, int b){
        System.out.println("Before Swapping: "+a+" "+b);
        int c=a;
        a=b;
        b=c;
        System.out.println("After Swapping: "+a + " "+b);
    }   
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter first number ");
        int a = sc.nextInt();
        System.out.print("Enter second number ");
        int b =sc.nextInt();
        program9 obj= new program9();
        obj.swap(a,b);
    }
}
