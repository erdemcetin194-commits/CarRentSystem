import java.util.ArrayList;
import java.util.List;
import java.io.*;

public class UserDatabase_44 {
    private static final String FILE_NAME = "users.dat";

    public static void saveUsers(List<User_44> users) {
        try (ObjectOutputStream oos = new ObjectOutputStream
        (new FileOutputStream(FILE_NAME))) 
        {
            oos.writeObject(users); 

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static List<User_44> loadUsers() {
        File file = new File(FILE_NAME);

        if(!file.exists()) {
            return new ArrayList<>();
        }

        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (List<User_44>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
