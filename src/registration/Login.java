/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registration;

/**
 *
 * @author MY PC
 */
class Login {
    private String username;
    private String password;
    private String cellNumber;
    
    public Login(String username, String password, String cellNumber) {
        this.username = username;
        this.password = password; 
        this.cellNumber = cellNumber;
    }
    
    public boolean checkUserName(String username) { 
        return username.contains("_") && username.length() <= 8;
    }
    
    public boolean checkPasswordComplexity(String password) {
        return password.matches("^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$");
    }
    
    
   public boolean checkCellPhoneNumber(String phoneNumber) { 
       return phoneNumber.matches("^\\+27\\d{9}$");
   }
   
   public String checkRegisterUser() {
       if (!checkUserName(username)) { 
           return "Username isn’t correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
       }
       
       if (!checkPasswordComplexity(password)) {
           return "Password isn’t correctly formatted, please ensure that the password contains at least eight characters, a number, and a special character.";
       }
       
       
       if (!checkCellPhoneNumber(cellNumber)) { 
           return "Cell number not successfully captured.";
       }
       return "Registration successful!";
   }
   
   public boolean loginUser(String inputUsername, String inputPassword) {
       return this.username.equals(inputUsername) && this.password.equals(inputPassword);
   }

    boolean returnLoginStatus(boolean loginSuccess) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

