import java.util.Scanner;
public class program6 {
    public void perimeter(float r){
        System.out.println("circumference of circle "+(2*Math.PI*r));
    }

    public void area(float r){
        System.out.println("area of circle "+(Math.PI*r*r));
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter radius ");
        float r = sc.nextFloat();
        program6 obj= new program6();
        obj.perimeter(r);
        obj.area(r);
    }
}
