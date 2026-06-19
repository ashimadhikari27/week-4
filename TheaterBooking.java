class Seat {
    private int seatNumber;

    Seat(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public int getSeatNumber() { return seatNumber; }
    public void setSeatNumber(int seatNumber) { this.seatNumber = seatNumber; }

    void bookSeat() {
        System.out.println("Seat " + seatNumber + " has been booked.");
    }
}

class RegularSeat extends Seat {
    RegularSeat(int seatNumber) {
        super(seatNumber);
    }

    @Override
    void bookSeat() {
        System.out.println("[Regular] Seat " + getSeatNumber() + " booked successfully. Enjoy the movie!");
    }
}

class PremiumSeat extends Seat {
    double snackCost;
    double luxuryTax;

    PremiumSeat(int seatNumber, double snackCost, double luxuryTax) {
        super(seatNumber);
        this.snackCost = snackCost;
        this.luxuryTax = luxuryTax;
    }

    @Override
    void bookSeat() {
        double total = snackCost + luxuryTax;
        System.out.println("[Premium] Seat " + getSeatNumber() + " booked.");
        System.out.println("Snack Package: NPR" + snackCost + " | Luxury Tax: NPR" + luxuryTax + " | Total Extra: NPR" + total);
    }
}

public class TheaterBooking {
    public static void main(String[] args) {
        Seat[] seats = {
            new RegularSeat(10),
            new PremiumSeat(5, 1500.00, 5000.00),
            new RegularSeat(22)
        };

        for (Seat seat : seats) {
            seat.bookSeat();
            System.out.println();
        }
    }
}
