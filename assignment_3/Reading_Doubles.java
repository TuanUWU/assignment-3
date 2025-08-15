package assignment_3;

import java.util.Scanner;

public class Reading_Doubles {
    public static void main(String[] args)
    {
        Scanner keyboard= new Scanner(System.in);
        System.out.print("Nhap so a:");
        double a=keyboard.nextDouble();
        System.out.print("Nhap so b:");
        double b=keyboard.nextDouble();
        
        double c=(a+b)/2;
        System.out.println("tong hai so a+b = "+c );
    }
    
}
