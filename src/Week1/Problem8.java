public class Problem8 {

    String[] table = new String[10];

    // Hash function
    int hash(String plate) {
        return Math.abs(plate.hashCode()) % table.length;
    }

    // Park vehicle
    public void parkVehicle(String plate) {
        int index = hash(plate);
        int probes = 0;

        while (table[index] != null) {
            index = (index + 1) % table.length;
            probes++;
        }

        table[index] = plate;
        System.out.println(plate + " parked at spot " + index + " (" + probes + " probes)");
    }

    // Exit vehicle
    public void exitVehicle(String plate) {
        for (int i = 0; i < table.length; i++) {
            if (plate.equals(table[i])) {
                table[i] = null;
                System.out.println(plate + " exited from spot " + i);
                return;
            }
        }
        System.out.println("Vehicle not found");
    }

    public static void main(String[] args) {

        Problem8 obj = new Problem8();

        obj.parkVehicle("ABC123");
        obj.parkVehicle("ABC124");
        obj.parkVehicle("XYZ999");

        obj.exitVehicle("ABC123");
    }
}