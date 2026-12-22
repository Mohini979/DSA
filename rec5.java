// print N to n using backtrack
//take n as starting number and N as ending number from user end

import java.util.Scanner;

public class rec5 {

    void number(int n,int N){

        if(n>N){
            return; 
        }
        number(n+1,N);
        System.out.println(n);
    }
    public static void main(String[] args){

        Scanner sc =new Scanner(System.in);

        System.out.println("Enter starting value:");
        int n=sc.nextInt();
    
        System.out.println("the ending are:");
        int N=sc.nextInt();

        System.out.println("the numbers  are:");

        rec5 r5=new rec5();

        r5.number(n,N);
    }
    
}
