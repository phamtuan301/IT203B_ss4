package btvn;

public class UserValidator {
    public boolean isValid(String username) {
        if(username == null || username.isEmpty()) {
            return false;
        }
        if (username.length() < 6 || username.length() > 20) {
            return false;
        }
        if (username.contains(" ")) {
            return false;
        }
        return true;
    }
}
