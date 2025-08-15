
package assignment_3;

import java.util.Scanner;

public class Reading_Integers {
    public static void main(String[] args)
    {
        Scanner keyboard= new Scanner(System.in);
        System.out.print("Nhap so a:");
        int a=keyboard.nextInt();
        System.out.print("Nhap so b:");
        int b=keyboard.nextInt();
        
        int c=a+b;
        System.out.println("tong hai so a+b = "+c );
    }
    
}
