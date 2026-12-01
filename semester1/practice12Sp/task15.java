package practice12Sp;
import java.util.Comparator;
import java.util.TreeSet;
public class task15 {
      public static void main(String[] args) {
          TreeSet<ServerNode> pingRanking = new TreeSet<>();
        pingRanking.add(new ServerNode("server-A", 25, 75.5));
        pingRanking.add(new ServerNode("server-B", 12, 45.0));
        pingRanking.add(new ServerNode("server-C", 25, 60.0));
        pingRanking.add(new ServerNode("server-D", 40, 90.0));
        pingRanking.add(new ServerNode("server-E", 18, 30.5));
        System.out.println("Рейтинг серверів за пінгом:");
        for (ServerNode server : pingRanking) {
            System.out.println(server);
        }
          TreeSet<ServerNode> cpuRanking = new TreeSet<>(
                Comparator.comparingDouble(ServerNode::getCpuLoad)
                        .reversed()
                        .thenComparing(ServerNode::getHostName)
        );
        cpuRanking.addAll(pingRanking);
        System.out.println("\nРейтинг серверів за навантаженням CPU:");
        for (ServerNode server : cpuRanking) {
            System.out.println(server);
        }
    }
}

class ServerNode implements Comparable<ServerNode> {
    private final String hostName;
    private final int pingMs;
    private final double cpuLoad;
    public ServerNode(String hostName, int pingMs, double cpuLoad) {
        this.hostName = hostName;
        this.pingMs = pingMs;
        this.cpuLoad = cpuLoad;
    }
    public String getHostName() {
        return hostName;
    }
    public int getPingMs() {
        return pingMs;
    }
    public double getCpuLoad() {
        return cpuLoad;
    }
    @Override
    public int compareTo(ServerNode other) {
        int result = Integer.compare(this.pingMs, other.pingMs);
        if (result == 0) {
            result = this.hostName.compareTo(other.hostName);
        }

        return result;
    }
    @Override
    public String toString() {
        return "ServerNode{" +
                "hostName='" + hostName + '\'' +
                ", pingMs=" + pingMs +
                ", cpuLoad=" + cpuLoad +
                '}';
      }
}
