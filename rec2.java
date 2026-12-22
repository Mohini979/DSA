// write a program to print n to N using recursion 
// take input from the user end ;
//tc =O(n)
import java.util.Scanner;

public class rec2 {
    void number(int i,int n){

        if(i>n){
            return;
        }
        System.out.println(i);
        number(i+1,n);
    }
    public static void main(String[] args){
         
         Scanner sc=new Scanner(System.in);

         System.out.println("Enter n:");
         int n=sc.nextInt();

         System.out.println("numbers are :");

         rec2 r2=new rec2();

         r2.number(3,n);
    }
    
}
