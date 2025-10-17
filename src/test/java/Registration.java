//Create Registration Class in which you would have variables such as email, userName
//and password that have an access scope only within its own class. After creating an
//object of the class, the user should be able to call methods and in each method
//separately pass values to set users email, username and password.
//        Requirements:
//        ● Valid email consider to be only yahoo
//         ● Valid userName and password cannot be empty and should be of length larger

//than 6 characters. Also, valid passwords cannot contain userName
public class Registration {

    private String email;
    private String userName;
    private String password;


    public String getEmail() {

        return email;
    }

    //method to set the yahoo valid email
    public void setEmail(String email) {
        if (email.endsWith("@yahoo.com")) {
            this.email = email;
            System.out.println("Email set successfully!");
        } else {
            System.out.println("You entered the wrong email.");
        }

    }

    public String getUserName() {
        return userName;
    }

    //method to set the username
    public void setUserName(String userName) {
        if (!userName.isEmpty() && userName.length() > 6) {
            this.userName = userName;
            System.out.println("Username set successfully!");
        } else {
            System.out.println("Must entered the username cannot be empty!");
        }

    }


    // Method to set password (cannot be empty, must be longer than 6 characters, and cannot contain username)
    public void setPassword(String password) {
        if (!password.isEmpty() && password.length() > 6 && !password.contains(this.userName)) {
            this.password = password;
            System.out.println("Password set successfully!");
        } else {
            System.out.println("Must entered the password cannot be empty and character greater than 6!");
        }
    }

    public String getPassword() {

        return password;
    }

}

