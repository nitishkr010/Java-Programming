
    import java.awt.*;
import java.awt.event.*;
public class RegistrationPage extends Frame implements ActionListener 
{
 private Label nameLabel;
 private Label emailLabel;
 private Label passwordLabel;
 private TextField nameTextField;
 private TextField emailTextField;
 private TextField passwordTextField;
 private Button registerButton;
 public RegistrationPage() {
 // set the window title
 setTitle("Registration Page");
 // create the labels and text fields
 nameLabel = new Label("Name:");
 emailLabel = new Label("Email:");
 passwordLabel = new Label("Password:");
 nameTextField = new TextField(20);
 emailTextField = new TextField(20);
 passwordTextField = new TextField(20);
 passwordTextField.setEchoChar('*'); // hide the password 
//characters
 registerButton = new Button("Register");
 // set the layout of the window
 setLayout(new GridLayout(4, 2));

 // add the controls to the window
 add(nameLabel);
 add(nameTextField);
 add(emailLabel);
 add(emailTextField);
 add(passwordLabel);
 add(passwordTextField);
 add(new Label()); // empty label for spacing
 add(registerButton);
 // register the button action listener
 registerButton.addActionListener(this);
 // set the window size and show it
 setSize(300, 150);
 setVisible(true);
 }
 public void actionPerformed(ActionEvent e) {
 // get the values from the text fields
 String name = nameTextField.getText();
 String email = emailTextField.getText();
 String password = passwordTextField.getText();
 // validate the input and display the result
 if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
 JOptionPane.showMessageDialog(this, "Please enter all the 
fields.", "Error", JOptionPane.ERROR_MESSAGE);
 } else {
 JOptionPane.showMessageDialog(this, "Registration 
successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
 }
 }
 public static void main(String[] args) {
 RegistrationPage page = new RegistrationPage();
 }
}
    

