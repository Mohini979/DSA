// print sum of n to N numbers using recursion 
// n =1,N=5 
//1+2+3+4+5=15
//take n and N from user end 

import java.util.Scanner;

public class rec6 {
    int number(int n ,int N){

        if(n>N){
            return 0;
        }
       return n + number(n+1,N);

    }
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        System.out.println("enter first number:");
        int n=sc.nextInt();

        System.out.println("enter second number:");
        int N=sc.nextInt();
        
        rec6 r6=new rec6();
        int result=r6.number(n,N);
          System.out.println("the sum of numbers  :"+result);
    }
}
