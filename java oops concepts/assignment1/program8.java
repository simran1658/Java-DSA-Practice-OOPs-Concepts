import java.util.Scanner;
public class program8 {
    public void area(int a, int b){
        System.out.println("Area of rectangle "+(a*b));
    }

    public void perimeter(int a, int b){
        System.out.println("perimeter of rectangle "+(2*(a+b)));
    }

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter length: ");
        int a = sc.nextInt();
        System.out.print("Enter breadth: ");
        int b =sc.nextInt();
        program8 obj= new program8();
        obj.perimeter(a,b);
        obj.area(a,b);
    }
}
