package ma.insea.roombook;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SalleTest {
    @Test
    void refuseUneCapaciteNulle() {
        assertThrows(IllegalArgumentException.class, () -> new Salle("Salle vide", 0));
    }

    @Test
    void refuseUnNomVide() {
        assertThrows(IllegalArgumentException.class, () -> new Salle(" ", 10));
    }
}
