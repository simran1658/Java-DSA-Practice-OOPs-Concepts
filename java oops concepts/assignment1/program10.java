import java.util.Scanner;
public class program10 {
    public void table(int a){
        for(int i=1;i<=10;i++){
            System.out.println(a+" X "+i+" = "+(a*i));
        }
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter number: ");
        int a = sc.nextInt();
        program10 obj= new program10();
        obj.table(a);
    }
}
