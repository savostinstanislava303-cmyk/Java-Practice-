package practice10;

abstract class AbstractSecurityProtocol {
    protected abstract boolean authenticateUser(String token);
    protected abstract String executePayload(String command);
    public final String runSecureCommand(String token, String command) {
        if (token == null || !authenticateUser(token)) {
            return "403 FORBIDDEN";
        }
        String result = executePayload(command);
        return "[AUDITED] " + result;
    }
}
class JwtSecurityProtocol extends AbstractSecurityProtocol {
    @Override
    protected boolean authenticateUser(String token) {
        return token.equals("JWT-123");
    }
    @Override
    protected String executePayload(String command) {
        return "JWT: виконано команду " + command;
    }
}
class ApiKeySecurityProtocol extends AbstractSecurityProtocol {
    @Override
    protected boolean authenticateUser(String token) {
        return token.equals("API-456");
    }
    @Override
    protected String executePayload(String command) {
        return "API Key: виконано команду " + command;
    }
}
public class task34{
    public static void main(String[] args) {
        AbstractSecurityProtocol jwt =
                new JwtSecurityProtocol();
        AbstractSecurityProtocol api =
                new ApiKeySecurityProtocol();
        System.out.println("=== JWT SECURITY PROTOCOL ===");
        System.out.println(jwt.runSecureCommand(
                "JWT-123", "GET_USER_DATA"
        ));
        System.out.println(jwt.runSecureCommand(
                "WRONG-TOKEN", "DELETE_DATA"
        ));
        System.out.println(jwt.runSecureCommand(
                null, "GET_USER_DATA"
        ));
        System.out.println("\n=== API KEY SECURITY PROTOCOL ===");
        System.out.println(api.runSecureCommand(
                "API-456", "GET_ORDERS"
        ));
        System.out.println(api.runSecureCommand(
                "INVALID-KEY", "DELETE_ORDERS"
        ));
    }
}

