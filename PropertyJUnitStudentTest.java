import static org.junit.Assert.*;
import org.junit.Test;

public class PropertyJUnitStudentTest {

    @Test
    public void testParameterizedConstructor() {
        Property p = new Property("Apt 1", "Rockville", 1200.0, "Bob");

        assertEquals("Apt 1", p.getPropertyName());
        assertEquals("Rockville", p.getCity());
        assertEquals(1200.0, p.getRentAmount(), 0.001);
        assertEquals("Bob", p.getOwner());
    }

    @Test
    public void testCopyConstructor() {
        Property p1 = new Property("Apt 1", "Rockville", 1200.0, "Bob");
        Property p2 = new Property(p1);

        assertEquals(p1.getPropertyName(), p2.getPropertyName());
        assertEquals(p1.getCity(), p2.getCity());
        assertEquals(p1.getRentAmount(), p2.getRentAmount(), 0.001);
        assertEquals(p1.getOwner(), p2.getOwner());
    }

    @Test
    public void testSetters() {
        Property p = new Property();

        p.setPropertyName("House");
        p.setCity("Baltimore");
        p.setRentAmount(2000.0);
        p.setOwner("Alice");

        assertEquals("House", p.getPropertyName());
        assertEquals("Baltimore", p.getCity());
        assertEquals(2000.0, p.getRentAmount(), 0.001);
        assertEquals("Alice", p.getOwner());
    }
}