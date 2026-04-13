/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package chatapp1;
import java.util.Scanner;

/**
 *
 * @author Tumi Leeuw
 */
class check {

    String storedusername;
    String storedpassword;
    String storedphonenumber;
    String storedname;
    Scanner scanuser = new Scanner(System.in);
    
    boolean checkUsername(String username) {
    
        if(username.contains("_") && username.length() <=5 ) {    
            System.out.println("username successfully captured");
            return true;
        } else {    
            System.out.println("Username is not correctly formatted");
        }   
         return false;   
    }
    boolean checkPasswordComplexity(String password) {    
     if (password.length() >= 8 && password.matches(".*\\d.*") && password.matches(".*[^a-zA-Z0-9].*") && password.matches(".*[A-Z].*")) {
         System.out.println("password successfully captured");
         return true;
     }else{     
         System.out.println("password unsuccessfully captured");
        return false;
     }   
    }
    boolean checkphonenumber(String phonenumber) { 
         if (phonenumber.matches("\\+27[-9](9)$")) {
             System.out.println("Cell phone number successfully added.");
             return true;
         }else{    
             System.out.println("the phone number incorrectly formatted or does not contain international code");
         }return false;
         
    }
    
    void registeruser(){
       System.out.println("======REGISTER========");
       System.out.println("Enter your Name and Surname");
        String name = scanuser.nextLine();
       System.out.println("Enter your Username");
        String username = scanuser.nextLine();
       System.out.println("Enter your Password"); 
        String password = scanuser.nextLine();
       System.out.println("Enter your Phone number");
        String phonenumber = scanuser.nextLine();
         storedusername=username;
         storedpassword=password; 
         storedphonenumber=phonenumber; 
         storedname=name;
      if(checkUsername(username) && checkPasswordComplexity(password) && checkphonenumber(phonenumber)) {   
       System.out.println("Registration successful");
      }else{
       System.out.println("Registration unsuccessful.Please try again");
      } 
    }
    void userlogin(){
    
       System.out.println("======LOGIN======");
       System.out.println("Enter Name and Surname");
        String name=scanuser.nextLine();
       System.out.println("Enter your Username"); 
        String username = scanuser.nextLine();
       System.out.println("Enter your Password");
        String password = scanuser.nextLine();
     if(username.equals(storedusername) && password.equals(storedpassword)) { 
       System.out.println("Welcome" + storedname + "it is great to see you");
     }else{
       System.out.println("Username or password is incorrect");   
           
     }   
    }       
}        
  /**
 *
 * @author Tumi Leeuw
 */         
public class Chatapp1{  
    /**
     * @param args the command line arguments
     */
    public static void main(String[]args) { 
        // TODO code application logic here
       Scanner enterMenu = new Scanner(System.in);    
         check st10528288 = new check();  
         int choice;  
           
        do{   
         System.out.println("======MENU======");
         System.out.println("1.Register");
         System.out.println("2.Login");
         System.out.println("3.Exit");
         
         System.out.println("Enter Menu option");
       choice=enterMenu.nextInt();
       switch (choice){  
           case 1:
               st10528288.registeruser();
               break;
           case 2:    
               st10528288.userlogin();
               break;
           case 3:
               System.out.println("Goodbye");
               break;
           default:System.out.println("Invalid choice");
               
       }}while(choice!=3);
         enterMenu.close();
           
       }}       
