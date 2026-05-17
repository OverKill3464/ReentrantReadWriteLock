package Week_07;

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLock_HospitalRegistration {
    private static int totalPatients = 0; //
    // Add a static ReentrantLock
    private static final ReentrantLock lock = new ReentrantLock();

    public static void main(String[] args) throws InterruptedException { // [cite: 29]
        Runnable registerPatient = () -> { // [cite: 30]
            for (int i = 0; i < 100000; i++) { // [cite: 31]
                lock.lock(); // Acquire the exclusive lock
                try {
                    totalPatients++; //
                } finally {
                    lock.unlock(); // Always release in a finally block
                }
            }
        };

        Thread counter1 = new Thread(registerPatient, "Counter-1"); // [cite: 35]
        Thread counter2 = new Thread(registerPatient, "Counter-2"); // [cite: 36]

        counter1.start(); // [cite: 37]
        counter2.start(); // [cite: 38]
        counter1.join(); // [cite: 39]
        counter2.join(); // [cite: 40]

        System.out.println("Total Registered Patients: " + totalPatients); // [cite: 41]
    }
}