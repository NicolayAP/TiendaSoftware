  import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
public class AuthService {

    private Map<String, String> users = new HashMap<>();
    private Map<String, String> roles = new HashMap<>();

    public AuthService() {
        // Usuario → contraseña
        users.put("admin", "1234");
        users.put("vendedor", "1234");
        users.put("cliente", "1234");

        // Usuario → rol
        roles.put("admin", "admin");
        roles.put("vendedor", "vendedor");
        roles.put("cliente", "cliente");
    }

    public String login(String username, String password) {
        if (users.containsKey(username) && users.get(username).equals(password)) {
            return UUID.randomUUID().toString(); // token único
        }
        return null;
    }

    public String getRol(String username) {
        return roles.get(username);
    }
}

