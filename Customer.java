public class Customer
{
    private String firstname;
    private String surname;
    private String email;
    private String dateofBirth;
    private String username;
    private String password;

    public Customer(String firstname, String surname, String dateofBirth, String email, String username, String password) {
        this.firstname = firstname;
        this.surname = surname;
        this.dateofBirth = dateofBirth;
        this.email = email;
        this.username = username;
        this.password = password;
    }

    public String getFirstname() 
    {
        return firstname;
    }
    public String getSurname() 
    {
        return surname;
    }
    public String getDateofBirth() 
    {
        return dateofBirth;
    }
    public String getEmail() 
    {
        return email;
    }
    public String getUsername() 
    {
        return username;
    }
    public String getPassword() 
    {
        return password;
    }
}