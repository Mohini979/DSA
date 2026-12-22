//write a program to print N to n using recursion
//take input from user end ;

import java.util.Scanner;

public class rec3 {

    void number(int i ,int n){
        if(i<n){
            return;
        }
        System.out.println(i);
        number(i-1,n);
    }
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter n:");
        int n=sc.nextInt();

        System.out.println("numbers are:");

        rec3 r3=new rec3();

        r3.number(9,n);
    }
    
}
