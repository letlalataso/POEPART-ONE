

import java.util.Scanner;

                       //declaration

public class Registration
{
    public String userName;
    public String password;
    public String Phonenumber;
    public String Name;
    public String LastName;


                         //apllication


    //  username

    public boolean checkusername(String userName) {
        return userName.contains("_") && userName.indexOf("_") <= 5;
    }

    // password

    public boolean checkpassword(String password) {
        boolean hasDigit = false;
        boolean hasLower = false;
        boolean hasUpper = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isDigit(c)) {
                hasDigit = true;
            } else if (Character.isUpperCase(c)) {
                hasUpper = true;
            } else if (Character.isLowerCase(c)) {
                hasLower = true ;
            } else hasSpecial = true;
        }
        return hasDigit && hasLower && hasUpper && hasSpecial;
    }

    // phone number

    public boolean checkPhonenumber(String phonenumber) {
        String regex = "^(\\+27\\d{9}$)";
        return phonenumber.matches( "(\\+27|0)[0-9]{9}");
    }

    public void Register () {
        Scanner scanner = new Scanner(System.in);
System.out.println("Welcome to Register Page.");
        // userName inserting

System.out.println("Enter Name");
Name= scanner.next();

System.out.println("Enter Last Name");
LastName= scanner.next();
      do {
          System.out.print("Please enter userName");
          userName = scanner.next();

          if (!checkusername(userName)) {
              System.out.print("UserName not successfully captured try again ");
              userName = scanner.next();
          }
      }while (!checkusername(userName));

        // password inserting


        do {
            System.out.print("Please enter password");
            password = scanner.next();

            if (!checkpassword(password)) {
                System.out.print("Incorrect password pleas try again");
                password = scanner.next();
            }
        }while (!checkpassword(password)) ;

        //phonenumber inserting


        do {
            System.out.println("Please enter  phone number");
            Phonenumber = scanner.next();

            if (checkPhonenumber(Phonenumber)){
            System.out.println("Cell phone Captured successfully ");

        } else {
                System.out.println("Incorrect format please try again");
            }

        }
        while(!checkPhonenumber(Phonenumber));

        System.out.println("Registration Successful!");
        System.out.println("Username:" + userName);
        System.out.println("Password:" + password);
        System.out.println("PhoneNumber:" + Phonenumber);




    }
}
