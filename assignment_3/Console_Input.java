
package assignment_3;

import java.util.Scanner;

public class Console_Input {
    public static void main(String[] args){
                 
    Scanner keyboard =new Scanner(System.in);
        System.out.println("What your name: ");
    String ten=keyboard.nextLine();
        System.out.println("What your old: ");
    int tuoi =keyboard.nextInt();
        
        System.out.println("Hello "+ten+",you "+ tuoi+ " year old");
    }
    
}
