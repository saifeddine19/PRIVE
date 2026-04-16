import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import saif.Voiture;

public class VoitureTest {

    @Test
    void testCreationVoiture() {
        Voiture maVoiture = new Voiture("Toyota",100000);

        assertNotNull(maVoiture,"L'objet ne devrait pas être null!");
    }
}
