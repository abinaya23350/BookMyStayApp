//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

class CancellationService {
    private RoomInventory inventory;
    private RoomAllocationService allocationService;
    private Map<String, Reservation> activeReservations;
    private Stack<String> releasedRoomIDs;

    public CancellationService(RoomInventory var1, RoomAllocationService var2) {
        this.inventory = var1;
        this.allocationService = var2;
        this.activeReservations = new HashMap();
        this.releasedRoomIDs = new Stack();
    }

    public synchronized void addActiveReservation(Reservation var1) {
        this.activeReservations.put(var1.getReservationId(), var1);
    }

    public synchronized void cancelBooking(String var1) {
        try {
            if (!this.activeReservations.containsKey(var1)) {
                System.out.println("Cancellation Failed. Reservation ID " + var1 + " not found.");
                return;
            }

            Reservation var2 = (Reservation)this.activeReservations.get(var1);
            if (var2.isCancelled()) {
                System.out.println("Cancellation Failed. Reservation ID " + var1 + " is already cancelled.");
                return;
            }

            String var3 = var2.getRoomType();
            String var4 = var2.getAllocatedRoomId();
            this.releasedRoomIDs.push(var4);
            int var5 = this.inventory.getAvailability(var3);
            this.inventory.updateAvailability(var3, var5 + 1);
            this.allocationService.removeAllocatedRoom(var3, var4);
            var2.cancel();
            System.out.println("Cancellation Successful! Reservation ID: " + var1 + " has been cancelled.");
            System.out.println("Rollback performed: Room ID " + var4 + " released back to pool.");
        } catch (Exception var6) {
            System.out.println("Cancellation Error: " + var6.getMessage());
        }

    }

    public synchronized String reuseReleasedRoomIfAvailable(String var1) {
        if (this.releasedRoomIDs.isEmpty()) {
            return null;
        } else {
            Stack var2 = new Stack();
            String var3 = null;

            while(!this.releasedRoomIDs.isEmpty()) {
                String var4 = (String)this.releasedRoomIDs.pop();
                if (var4.startsWith(var1.substring(0, 1).toUpperCase())) {
                    var3 = var4;
                    break;
                }

                var2.push(var4);
            }

            while(!var2.isEmpty()) {
                this.releasedRoomIDs.push((String)var2.pop());
            }

            return var3;
        }
    }
}
