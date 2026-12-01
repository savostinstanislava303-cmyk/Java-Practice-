package practice12Sp;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

public class task19 {
    public static void main(String[] args) {
        Set<UserSession> activeSessions = new HashSet<>();
        activeSessions.add(new UserSession("TOKEN001", 2));
        activeSessions.add(new UserSession("TOKEN002", 10));
        activeSessions.add(new UserSession("TOKEN003", 25));
        activeSessions.add(new UserSession("TOKEN004", 45));
        activeSessions.add(new UserSession("TOKEN005", 60));
        activeSessions.add(new UserSession("TOKEN006", 90));
        activeSessions.add(new UserSession("TOKEN007", 120));
        System.out.println("Активні сесії до очищення:");
        for (UserSession session : activeSessions) {
            System.out.println(session);
        }
        int maxIdleMinutes = 30;
        int removedCount = purgeExpiredSessions(
                activeSessions, maxIdleMinutes
        );
        System.out.println("\nКількість видалених сесій: " + removedCount);
        System.out.println("\nСесії після очищення:");
        for (UserSession session : activeSessions) {
            System.out.println(session);
        }
    }
    public static int purgeExpiredSessions(
            Set<UserSession> sessions, int maxIdleMinutes) {
        Iterator<UserSession> it = sessions.iterator();
        int removedCount = 0;
        while (it.hasNext()) {
            UserSession session = it.next();
            if (session.getIdleMinutes() > maxIdleMinutes) {
                it.remove();
                removedCount++;
            }
        }
        return removedCount;
    }
}
class UserSession {
    private final String token;
    private final int idleMinutes;
    public UserSession(String token, int idleMinutes) {
        this.token = token;
        this.idleMinutes = idleMinutes;
    }
    public String getToken() {
        return token;
    }
    public int getIdleMinutes() {
        return idleMinutes;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof UserSession)) return false;
        UserSession session = (UserSession) obj;
        return Objects.equals(token, session.token);
    }
    @Override
    public int hashCode() {
        return Objects.hash(token);
    }
    @Override
    public String toString() {
        return "UserSession{" +
                "token='" + token + '\'' +
                ", idleMinutes=" + idleMinutes +
                '}';
    }
}

