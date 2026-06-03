import java.util.*;

class Medicine {
    String id;
    String name;
    String batchNo;
    String expiryDate;

    Medicine(String id, String name, String batchNo, String expiryDate) {
        this.id = id;
        this.name = name;
        this.batchNo = batchNo;
        this.expiryDate = expiryDate;
    }
}

public class CO2 {

    static TreeMap<String, Medicine> inventory = new TreeMap<>();

    public static void insertMedicine(String id, String name,
                                      String batchNo, String expiryDate) {

        inventory.put(expiryDate, new Medicine(id, name, batchNo, expiryDate));

        System.out.println("Record inserted successfully!");
    }

    public static void rangeQuery(String startDate, String endDate) {

        System.out.println("\nMedicines expiring between "
                + startDate + " and " + endDate + ":\n");

        System.out.printf("%-15s %-20s %-15s %-15s%n",
                "Medicine ID", "Medicine Name",
                "Batch Number", "Expiry Date");

        System.out.println("-------------------------------------------------------------");

        SortedMap<String, Medicine> result =
                inventory.subMap(startDate, true, endDate, true);

        for (Medicine m : result.values()) {
            System.out.printf("%-15s %-20s %-15s %-15s%n",
                    m.id, m.name, m.batchNo, m.expiryDate);
        }
    }

    public static void displayAllRecords() {

        System.out.println("\nAll Medicine Records (Sorted by Expiry Date):\n");

        System.out.printf("%-15s %-20s %-15s %-15s%n",
                "Medicine ID", "Medicine Name",
                "Batch Number", "Expiry Date");

        System.out.println("-------------------------------------------------------------");

        for (Medicine m : inventory.values()) {
            System.out.printf("%-15s %-20s %-15s %-15s%n",
                    m.id, m.name, m.batchNo, m.expiryDate);
        }
    }

    public static void main(String[] args) {

        insertMedicine("M101", "Paracetamol", "B001", "10-11-2025");
        insertMedicine("M102", "Aspirin", "B002", "15-12-2025");
        insertMedicine("M103", "Insulin", "B003", "25-11-2025");
        insertMedicine("M104", "Amoxicillin", "B004", "05-01-2026");

        rangeQuery("01-11-2025", "31-12-2025");

        displayAllRecords();
    }
}