package pl.polsl.bustimetable.model;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pl.polsl.bustimetable.exceptions.BusTimetableException;

/**
 * Tests for Bus model
 *
 * @author SuperStudent-PL
 * @version 1.4
 */
public class BusTest {
    private Bus bus;
    
    // Before every test creates new bus with name 123
    @BeforeEach
    public void setUp() {
        bus = new Bus("123");
    }
    
    // Checks departure time validation using limit values and their neighbours: -1, 0, 1, 22, 23, 24,
    // and checks if the correct time was added to the list.
    @ParameterizedTest
    @ValueSource(ints = {-1, 0, 1, 22, 23, 24})
    public void addDepartureTimeTest(int x){
        try{
            bus.addDepartureTime(x);
            assertFalse(
                    (x > 23) || (x < 0),
                    "An exception should be thrown when adding departure time outside of 0 and 23"
            );
            
            assertTrue(bus.departureTimes().contains(x), "Departure time was not added to the list");
            
        } catch (BusTimetableException e){
            assertTrue(
                    (x > 23) || (x < 0),
                    "An exception shouldn't be thrown when adding departure time between 0 and 23"
            );
        }
    }
}
