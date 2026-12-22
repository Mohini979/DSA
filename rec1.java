// write  a program to print the name n time using recursion;
// take input from user end
// tc=O(n)
//sc=O(n)

import java.util.Scanner;

public class rec1{

    void number(int i,int n,String name){

    if(i>n){
        return;
    }
    System.out.println(name);
    number(i+1,n,name);
}
    public static void main(String[] args){

    Scanner sc=new Scanner(System.in);

    System.out.println("Enter the name:");
    String name=sc.nextLine();

    System.out.println("Enter the n:");
    int n =sc.nextInt();

    rec1 r1=new rec1();
    r1.number(1,n,name);
    }
}