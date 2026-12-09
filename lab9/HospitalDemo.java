import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

class PatientRecord<T1, T2> {
    private ArrayList<T1> patientIds = new ArrayList<>();
    private ArrayList<T2> doctors = new ArrayList<>();

    void addRecord(T1 patientID, T2 doctorAssigned) {
        patientIds.add(patientID);
        doctors.add(doctorAssigned);
        System.out.println("Record added");
    }

    void displayRecord() {
        if (patientIds.isEmpty()) {
            System.out.println("No records found");
            return;
        }
        for (int i = 0; i < patientIds.size(); i++) {
            System.out.println("Patient ID: " + patientIds.get(i) + " | Doctor: " + doctors.get(i));
        }
    }
}

public class HospitalDemo {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        PatientRecord<String, String> alphaRecords = new PatientRecord<>();
        PatientRecord<String, String> numericRecords = new PatientRecord<>();

        System.out.println("--- Alphanumeric Patient ID ---");
        System.out.print("Enter Patient ID (like P101): ");
        String id1 = br.readLine();
        System.out.print("Enter Doctor Name: ");
        String doc1 = br.readLine();
        alphaRecords.addRecord(id1, doc1);

        System.out.println();

        System.out.println("--- Numeric Patient ID ---");
        System.out.print("Enter Patient ID (numbers only): ");
        String id2 = br.readLine();
        System.out.print("Enter Doctor Name: ");
        String doc2 = br.readLine();
        numericRecords.addRecord(id2, doc2);

        System.out.println();

        System.out.println("===== Alphanumeric Records =====");
        alphaRecords.displayRecord();

        System.out.println();

        System.out.println("===== Numeric Records =====");
        numericRecords.displayRecord();
        
        System.out.println("\nAnkush shenoy - 1WA25CS037");
    }
}