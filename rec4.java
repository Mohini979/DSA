//print 1 to N  using backtracking 
//take n from usre end;

import java.util.Scanner;

public class rec4 {
    void number(int i){

        if(i<1){
            return ;
        }
        number(i-1);
        System.out.println(i);
    }    

    public static void main(String[] args){
      
    Scanner sc =new Scanner(System.in);

    System.out.println("enter n:");
    int n=sc.nextInt();

    System.out.println("the numbers are :");

    rec4 r4=new rec4();

    r4.number(n);
    }

}
