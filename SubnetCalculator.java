import java.util.Scanner;

/**
 * Subnet Calculator
 * Input:  IP/CIDR, e.g. 192.168.10.37/26
 * Output: mask, network, broadcast, first/last host, number of hosts
 */
public class SubnetCalculator {

    private final int ip;      // the IP as a 32-bit int
    private final int prefix;  // e.g. 26

    public SubnetCalculator(String cidr) {
        String[] parts = cidr.split("/");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Expected format:IP/CIDR,e.g.192.168.10.37/26");
        }

        int p = Integer.parseInt(parts[1]);
        if (p < 0 || p > 32) {
            throw new IllegalArgumentException("Prefix must be 0-32");
        }
        this.ip = ipToInt(parts[0]);
        this.prefix = p;
    }

    static int ipToInt(String ip) {
        String[] octets = ip.split("\\.");
        if (octets.length != 4) {
            throw new IllegalArgumentException("Expected 4 octets in Ip address,got:" + octets.length);
        }

        int result = 0;
        for (String octet : octets) {
            int value = Integer.parseInt(octet);
            if (value < 0 || value > 255)
                throw new IllegalArgumentException("Invalid octet value:" + value);
            result = (result << 8) | value;
        }


        return result;
    }


    // ---------- Conversions ----------


    /** int -> "192.168.10.37" */
    static String intToIp(int value) {
        int a=(value >>>24)& 0xFF;
        int b = (value >>> 16) & 0xFF;
        int c = (value >>> 8) & 0xFF;
        int d = value & 0xFF;

        return a + "." + b + "." + c + "." + d;
    }

    // ---------- Calculations ----------

    public int getMask() {
        if(prefix==0){
            return 0; // mask with no ones
        }

        return -1 << (32 - prefix);
    }

    public int getNetwork() {
      
        return ip & getMask();

    }

    public int getBroadcast() {
        
        return getNetwork() | ~getMask();
    }

    public int getFirstHost() {
        if(prefix>=31){
            return getNetwork();
        }
        
        return getNetwork()+1;
    }

    public int getLastHost() {
        if(prefix>=31){
            return getBroadcast();
        }
        
        return getBroadcast()-1;
    }

    public long getUsableHosts() {
        if(prefix==31)
            return 2;
            if(prefix==32)
                return 1;
            
        
       
        return (long) Math.pow(2, 32 - prefix) - 2;
    }

    // ---------- Main ----------

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Give IP/CIDR (e.g. 192.168.10.37/26): ");
        String input = in.nextLine().trim();

        try {
            SubnetCalculator calc = new SubnetCalculator(input);
            System.out.println("Mask:       " + intToIp(calc.getMask()));
            System.out.println("Network:    " + intToIp(calc.getNetwork()));
            System.out.println("Broadcast:  " + intToIp(calc.getBroadcast()));
            System.out.println("First host: " + intToIp(calc.getFirstHost()));
            System.out.println("Last host:  " + intToIp(calc.getLastHost()));
            System.out.println("Hosts:      " + calc.getUsableHosts());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage());
        }
    }
}
