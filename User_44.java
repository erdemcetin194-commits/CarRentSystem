import java.io.Serializable;

public class User_44 implements Serializable {
    private int userId;
    private static int count = 1923;
    private boolean isAdmin;
    private String name;
    private String surname;
    private String password;

    public User_44(String name, String surname, String password) {
        this.surname = surname;
        this.name = name;
        this.password = password;
        userId = count++;
        isAdmin = false;
    }

    public String getPassword() {return password;}
    public void setPassword(String password) {this.password = password;}
    public String getSurname() {return surname;}
    public boolean isAdmin() {return isAdmin;}
    public String getName() {return name;}
    public int getUserId() {return userId;}
    public void setAdmin() {isAdmin = true;}
    public void outAdmin() {isAdmin = false;}
}