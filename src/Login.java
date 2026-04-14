import java.util.Scanner;

public class Login {
    public String userName;
    public String password;
    public String Name;
    public String LastName;


    public void loggedin() {
        Scanner scanner = new Scanner(System.in);
boolean loggedin = false;
System.out.println("Welcome to Login Page");
        // userName inserting
       do{
           System.out.println("Enter Username.");
           userName= scanner.next();
           System.out.println("Enter Password.");
           password=scanner.next();
           if (loginUser(userName, password)){
               loggedin=true;
               System.out.println("Login successful.");
           } else {
               System.out.println("Username or password is incorrect, please try again.");
           }
       }while(!loggedin);
       System.out.println("Welcome" +  " " + Name + " " + LastName + " it is great to see you again.");
    }

    public boolean loginUser(String userName, String password){
        return userName.equals(this.userName) && password.equals(this.password);
    }



}


