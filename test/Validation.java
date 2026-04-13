/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import java.util.regex.Matcher;
import java.util.regex.Pattern;

    
    public class Validation{
    
    private final String phonenumber;
    //constructor
    public Validation(String phonenumber) {
        this.phonenumber = phonenumber;//assigns local variable and global variable
    }    
        
    //method to check thenumber if it meets all conditions
    public boolean checkphonenumber (){
        String phoneNumberPattern = "\\+27[-9](9)$";
        Pattern regexPattern = Pattern.compile(phoneNumberPattern);
        Matcher match = regexPattern.matcher(phonenumber);
        return match.matches();
    }

    // TODO add test methods here.
    // The methods must be annotated with annotation @Test. For example:
    //
    // @Test
    // public void hello() {}
}
