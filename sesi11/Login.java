
class UserNotFoundException extends Exception {
    UserNotFoundException(String msg) { super(msg); }
}


class PasswordSalahException extends Exception {
    PasswordSalahException(String msg) { super(msg); }
}

public class Login {
    
    public static void login(String username, String password) throws UserNotFoundException, PasswordSalahException {
        if (!"vee".equals(username)) 
            throw new UserNotFoundException("Username tidak ditemukan");
        if (!"vee123".equals(password))
            throw new PasswordSalahException("Password salah");
        System.out.println("Login berhasil");
    }

    public static void main(String[] args) {
        try {
            login("vee", "vee123"); 
        } catch (UserNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (PasswordSalahException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
