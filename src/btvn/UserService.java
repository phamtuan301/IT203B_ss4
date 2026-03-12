package btvn;

public class UserService {
    public boolean checkRegistration(int age) {
        if (age<0) {
            throw new IllegalArgumentException("Tuoi khong the am");
        }
        return age>=18;
    }
}
