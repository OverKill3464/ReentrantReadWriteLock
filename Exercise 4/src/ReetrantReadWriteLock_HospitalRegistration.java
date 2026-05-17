import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReetrantReadWriteLock_HospitalRegistration {
    private static int totalPatients = 0;
    private static final ReentrantReadWriteLock rwLock = new ReentrantReadWriteLock();

    public static void main(String[] args) throws InterruptedException {
        Runnable registerPatient = () -> {
            for (int i = 0; i < 100000; i++) {
                rwLock.writeLock().lock();
                try {
                    totalPatients++;
                } finally {
                    rwLock.writeLock().unlock();
                }
            }
        };

        Thread counter1 = new Thread(registerPatient, "Counter-1");
        Thread counter2 = new Thread(registerPatient, "Counter-2");

        counter1.start(); // [cite: 37]
        counter2.start(); // [cite: 38]
        counter1.join(); // [cite: 39]
        counter2.join(); // [cite: 40]

        System.out.println("Total Registered Patients: " + totalPatients); // [cite: 41]
    }
}