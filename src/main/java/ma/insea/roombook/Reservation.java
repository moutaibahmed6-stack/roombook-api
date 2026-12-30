package ma.insea.roombook;

import java.time.LocalDateTime;
import java.util.Objects;

public record Reservation(Salle salle, String demandeur, LocalDateTime debut,
                          LocalDateTime fin, int participants) {
    public Reservation {
        Objects.requireNonNull(salle, "Salle obligatoire");
        Objects.requireNonNull(debut, "Début obligatoire");
        Objects.requireNonNull(fin, "Fin obligatoire");
        if (demandeur == null || demandeur.isBlank()) {
            throw new IllegalArgumentException("Demandeur obligatoire");
        }
        if (!fin.isAfter(debut)) {
            throw new IllegalArgumentException("La fin doit être postérieure au début");
        }
        if (participants <= 0) {
            throw new IllegalArgumentException("Nombre de participants invalide");
        }
    }

    public boolean chevauche(Reservation autre) {
        return salle.equals(autre.salle)
                && debut.isBefore(autre.fin)
                && autre.debut.isBefore(fin);
    }
}
