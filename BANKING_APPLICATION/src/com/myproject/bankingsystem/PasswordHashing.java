package BANKING_APPLICATION.src.com.myproject.bankingsystem;

import de.mkammerer.argon2.Argon2Factory;
import de.mkammerer.argon2.Argon2;

public class PasswordHashing {
    public static String passwordHash(String userPassword) {
        Argon2 argon2 = Argon2Factory.create(Argon2Factory.Argon2Types.ARGON2id);
        char[] password = userPassword.toCharArray();
        String hashedPassword=null;
        try{
            hashedPassword = argon2.hash(2, 19456, 1,password);
        }
        catch (Exception e){
            System.out.println("Error "+ e);
        }
        return hashedPassword;
    }
}
