package ma.insea.roombook;

import java.time.LocalDateTime;

public class App {
    public static void main(String[] args) {
        ServiceReservation service = new ServiceReservation();
        Salle amphi = new Salle("Amphi A", 200);
        LocalDateTime debut = LocalDateTime.of(2026, 12, 14, 9, 0);
        service.reserver(amphi, "Cours DevOps", debut, debut.plusHours(2), 120);
        System.out.println("RoomBook " + version() + " : "
                + service.nombreDeReservations() + " reservation(s) enregistree(s).");
    }

    static String version() {
        String v = App.class.getPackage().getImplementationVersion();
        return v != null ? v : "dev";
    }
}
