class Ticket {
    String ticketNumber;
    double price;

    Ticket(String ticketNumber, double price) {
        this.ticketNumber = ticketNumber;
        this.price = price;
    }

    void generateTicket() {
        System.out.println("Ticket No: " + ticketNumber + " | Price: NPR" + price);
    }
}

class BusTicket extends Ticket {
    int seatNumber;

    BusTicket(String ticketNumber, double price, int seatNumber) {
        super(ticketNumber, price);
        this.seatNumber = seatNumber;
    }

    @Override
    void generateTicket() {
        System.out.println("=== BUS TICKET ===");
        super.generateTicket();
        System.out.println("Seat Number: " + seatNumber);
    }
}

class TrainTicket extends Ticket {
    String coachType;

    TrainTicket(String ticketNumber, double price, String coachType) {
        super(ticketNumber, price);
        this.coachType = coachType;
    }

    @Override
    void generateTicket() {
        System.out.println("=== TRAIN TICKET ===");
        super.generateTicket();
        System.out.println("Coach Type: " + coachType);
    }
}

class FlightTicket extends Ticket {
    String boardingGate;

    FlightTicket(String ticketNumber, double price, String boardingGate) {
        super(ticketNumber, price);
        this.boardingGate = boardingGate;
    }

    @Override
    void generateTicket() {
        System.out.println("=== FLIGHT TICKET ===");
        super.generateTicket();
        System.out.println("Boarding Gate: " + boardingGate);
    }
}

public class TicketSystem {
    public static void main(String[] args) {
        Ticket[] tickets = {
            new BusTicket("BUS-1001", 550, 12),
            new TrainTicket("TRN-2007", 2500, "AC Class"),
            new FlightTicket("FLT-3098", 180000.00, "G7")
        };

        for (Ticket t : tickets) {
            t.generateTicket();
            System.out.println();
        }
    }
}
