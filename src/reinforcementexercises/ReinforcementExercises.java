/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package reinforcementexercises;

import java.util.Locale;
import java.util.Scanner;
import model.entities.Account;
import model.exceptions.DomainException;

/**
 *
 * @author User
 */
public class ReinforcementExercises {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new  Scanner(System.in);
        try{
        System.out.println("Enter account data");
        System.out.print("Number: ");
        int number = sc.nextInt();
        sc.nextLine();
        System.out.print("Holder: ");
        String holder = sc.nextLine();
        System.out.print("Initial Balance: ");
        double initialBalance = sc.nextDouble();
        System.out.print("Withdraw limit: ");
        double whitdrawLimit = sc.nextDouble();
        sc.nextLine();
        
       Account account = new Account(number,holder,initialBalance,whitdrawLimit);
        
        System.out.print("Enter amount for withdraw: ");
        double withdraw = sc.nextDouble();
        
        account.withdraw(withdraw);
        account.validadeWhitdraw(withdraw);
        System.out.println("New balance: " + String.format("%.2f",account.getBalance()));
        
        
        }
        catch(DomainException e){
            System.out.println(e.getMessage());
        }
        catch(RuntimeException e ){
            System.out.println("Unexpect error!");
        }
        
    }
    
}
