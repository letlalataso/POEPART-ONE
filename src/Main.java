//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
Registration registration=new Registration();
registration.Register();
Login login = new Login();
login.userName = registration.userName;
login.password = registration.password;
login.Name= registration.Name;
login.LastName = registration.LastName;
login.loggedin();
}
