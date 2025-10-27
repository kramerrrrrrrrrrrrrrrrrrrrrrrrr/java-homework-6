import com.sibsutis.Printable;
import com.sibsutis.devices.Device;
import com.sibsutis.devices.PersonalComputer;
import com.sibsutis.devices.Phone;

public class Main {
    public static void main(String[] args) {
        Device pc1 = new PersonalComputer(1, 50000, "192.168.1.100");
        Device pc2 = new PersonalComputer(2, 45000);
        Device phone1 = new Phone(3, 30000, "192.168.1.101");
        Device phone2 = new Phone(4, 25000);

        Printable[] devices = {pc1, pc2, phone1, phone2};

        for (Printable device : devices) {
            System.out.println(device.sprint());
        }

        System.out.println("pc1 equals pc2: " + pc1.equals(pc2));
        System.out.println("phone1 hashCode: " + phone1.hashCode());
    }
}
