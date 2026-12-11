package controles;
import org.mindrot.jbcrypt.BCrypt;

public class Encriptar {
    public static String encriptarContraseña(String contraseña) {
        return BCrypt.hashpw(contraseña, BCrypt.gensalt(12));
    }
     public static boolean verificar(String contraseña, String hash) {
        return BCrypt.checkpw(contraseña, hash);
    }
}
