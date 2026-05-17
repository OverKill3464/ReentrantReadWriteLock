import java.util.concurrent.locks.ReentrantLock;

class LibraryCounter {
    private final ReentrantLock borrowingCard = new ReentrantLock();

    public void startBorrowingSession(String studentName, int numberOfBooks) {
        borrowingCard.lock();
        try {
            System.out.println(">>> " + studentName + " has approached the counter and holds the borrowing card.");

            for (int i = 1; i <= numberOfBooks; i++) {
                processSingleBook(studentName, i);
            }

            System.out.println("<<< " + studentName + " has finished borrowing and released the borrowing card.\n");
        } finally {
            borrowingCard.unlock();
        }
    }

    private void processSingleBook(String studentName, int bookNumber) {
        borrowingCard.lock();
        try {
            System.out.println(studentName + " is borrowing book #" + bookNumber +
                    " (Lock hold count: " + borrowingCard.getHoldCount() + ")");
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            borrowingCard.unlock();
        }
    }
}

class StudentThread extends Thread {
    private final LibraryCounter counter;
    private final String studentName;
    private final int booksToBorrow;

    public StudentThread(LibraryCounter counter, String studentName, int booksToBorrow) {
        this.counter = counter;
        this.studentName = studentName;
        this.booksToBorrow = booksToBorrow;
    }
    @Override
    public void run() {
        counter.startBorrowingSession(studentName, booksToBorrow);
    }
}

public class LibrarySimulation {
    public static void main(String[] args) {
        LibraryCounter singleCounter = new LibraryCounter();

        StudentThread student1 = new StudentThread(singleCounter, "Jonathan", 2);
        StudentThread student2 = new StudentThread(singleCounter, "Nathan", 3);
        StudentThread student3 = new StudentThread(singleCounter, "Than", 1);

        student1.start();
        student2.start();
        student3.start();
    }
}