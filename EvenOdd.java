import java.util.Scanner;

public class EvenOdd {
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        int a=sc.nextInt();
        
        if(a%2==0){
            System.out.println("IT IS A EVEN NUMBER");
        }
        else{
            System.out.println("IT IS NOT EVEN NUMBER");
        }
        sc.close();

    }
    
}
