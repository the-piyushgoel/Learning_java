class Booking {

    int totalSeat = 20;

    synchronized void bookSeat(int seat) {
        if (totalSeat >= seat) {
            System.out.println(Thread.currentThread().getName() + " booking " + seat + " seats.");
            totalSeat = totalSeat - seat;
            System.out.println("Remaining seats: " + totalSeat);
        } else {
            System.out.println("Sorry " + Thread.currentThread().getName() + ", not enough seats.");
            System.out.println("Remaining seats: " + totalSeat);
        }
    }
}

class BookingSeat extends Thread {

    static Booking book = new Booking();
    int seat;

    BookingSeat(int seat) {
        this.seat = seat;
    }

    public void run() {
        book.bookSeat(seat);
    }

    public static void main(String[] args) {
        BookingSeat p1 = new BookingSeat(10);
        p1.setName("Passenger1");
        p1.start();
        BookingSeat p2 = new BookingSeat(12);
        p2.setName("Passenger2");
        p2.start();

        BookingSeat p3 = new BookingSeat(12);
        p3.setName("Passenger3");
        p3.start();
    }
}
