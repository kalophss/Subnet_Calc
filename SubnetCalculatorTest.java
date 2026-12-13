import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SubnetCalculatorTest {

    @Test
    void ipRoundTrip() {
        int v = SubnetCalculator.ipToInt("192.168.10.37");
        assertEquals("192.168.10.37", SubnetCalculator.intToIp(v));
    }

    @Test
    void slash26() {
        SubnetCalculator c = new SubnetCalculator("192.168.10.37/26");
        assertEquals("255.255.255.192", SubnetCalculator.intToIp(c.getMask()));
        assertEquals("192.168.10.0",    SubnetCalculator.intToIp(c.getNetwork()));
        assertEquals("192.168.10.63",   SubnetCalculator.intToIp(c.getBroadcast()));
        assertEquals("192.168.10.1",    SubnetCalculator.intToIp(c.getFirstHost()));
        assertEquals("192.168.10.62",   SubnetCalculator.intToIp(c.getLastHost()));
        assertEquals(62, c.getUsableHosts());
    }

    @Test
    void highFirstOctet() {
        // checks that >>> works correctly (negative int)
        SubnetCalculator c = new SubnetCalculator("200.1.2.3/24");
        assertEquals("200.1.2.0", SubnetCalculator.intToIp(c.getNetwork()));
    }

    @Test
    void slash0() {
        SubnetCalculator c = new SubnetCalculator("10.0.0.1/0");
        assertEquals("0.0.0.0", SubnetCalculator.intToIp(c.getMask()));
    }

    @Test
    void invalidInputThrows() {
        assertThrows(IllegalArgumentException.class, () -> new SubnetCalculator("300.1.1.1/24"));
        assertThrows(IllegalArgumentException.class, () -> new SubnetCalculator("10.0.0.1/33"));
        assertThrows(IllegalArgumentException.class, () -> new SubnetCalculator("10.0.0/24"));
    }
}
