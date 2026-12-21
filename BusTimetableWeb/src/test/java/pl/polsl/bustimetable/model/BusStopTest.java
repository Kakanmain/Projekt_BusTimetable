package pl.polsl.bustimetable.model;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import pl.polsl.bustimetable.exceptions.BusTimetableException;
import java.util.stream.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import static org.junit.jupiter.params.provider.Arguments.arguments;

/**
 * Tests for BusStop model
 *
 * @author Bartosz Dyba
 * @version 1.5
 */
public class BusStopTest {
    /** Bus stop used for testing bus lines. */
    private BusStop busStop;
    
    /** Creates a new bus stop before each test. */
    @BeforeEach
    public void setUp() {       
        busStop = new BusStop("testBusStop");
    }
    
    /**
     * Creates bus lines with names of different lengths.
     *
     * @return a stream of bus lines
     */
    static Stream<Bus> methodCreatingOneBus() {
        return Stream.of(
                new Bus("1"),
                new Bus("12"),
                new Bus("123")
        );
    }
    
    /**
     * Creates pairs of bus lines with different or identical names.
     *
     * @return a stream of bus line pairs
     */
    static Stream<Arguments> methodCreatingTwoBuses() {
        return Stream.of(
                arguments(new Bus("123"), new Bus("321")),
                arguments(new Bus("321"), new Bus("321"))
        );
    }
    
    /**
     * Checks if the first bus with a name ("1", "12", "123") 
     * is added to an empty bus stop.    
     *
     * @param bus the bus line to add
     */
    @ParameterizedTest
    @MethodSource("methodCreatingOneBus")
    public void addFirstBusLineTest(Bus bus){
        try{
            busStop.addBusLine(bus);
            
            assertTrue(busStop.buses().contains(bus), "Bus was not added to the list");
            
        } catch (BusTimetableException e){
            fail("An exception shouldn't be thrown when adding first bus line to the bus stop");
        }  
    }
    
    /**
     * Checks adding two bus lines with different names ("123", "321") and with identical names ("321", "321")
     * and checks if the second bus with different name was added to the bus stop.
     *
     * @param firstBus the first bus line
     * @param secondBus the second bus line
     */
    @ParameterizedTest
    @MethodSource("methodCreatingTwoBuses")
    public void addSecondBusLineTest(Bus firstBus, Bus secondBus){
        busStop.addBusLine(firstBus);
        try{
            busStop.addBusLine(secondBus);
            
            assertNotEquals(
                firstBus.busName(), secondBus.busName(), 
                "An exception should be thrown when adding another bus line with the same name to the same bus stop"
            );
            
            assertTrue(busStop.buses().contains(secondBus), "Bus was not added to the list");
            
        } catch (BusTimetableException e){
            assertEquals(
                firstBus.busName(), secondBus.busName(), 
                "An exception shouldn't be thrown when adding another bus line with different name to the same bus stop"
            );
        }  
    }
}
