package ticket.booking.util;

import org.mindrot.jbcrypt.BCrypt;

public class UserServiceutil {
    public static String hashpassword(String plainpassword){
        return BCrypt.hashpw(plainpassword,BCrypt.gensalt());
    }

    public static  boolean checkPassword(String plainpassword,String hashedpassword){
        return BCrypt.checkpw(plainpassword,hashedpassword);
    }
}
