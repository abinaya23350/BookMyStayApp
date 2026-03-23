//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

class PersistenceService {
    private static final String DATA_FILE = "system_state.ser";

    public void saveSystemState(RoomInventory var1, BookingReportService var2) {
        try (ObjectOutputStream var3 = new ObjectOutputStream(new FileOutputStream("system_state.ser"))) {
            var3.writeObject(var1);
            var3.writeObject(var2);
            System.out.println("System state saved successfully to 'system_state.ser'.");
        } catch (IOException var8) {
            System.err.println("Error saving system state: " + var8.getMessage());
        }

    }

    public Object[] loadSystemState() {
        File var1 = new File("system_state.ser");
        if (!var1.exists()) {
            System.out.println("No previous data found. Starting fresh.");
            return null;
        } else {
            try (ObjectInputStream var2 = new ObjectInputStream(new FileInputStream(var1))) {
                RoomInventory var3 = (RoomInventory)var2.readObject();
                BookingReportService var4 = (BookingReportService)var2.readObject();
                System.out.println("System state recovered successfully from 'system_state.ser'.");
                return new Object[]{var3, var4};
            } catch (ClassNotFoundException | IOException var8) {
                System.err.println("Error loading system state: " + ((Exception)var8).getMessage());
                return null;
            }
        }
    }
}