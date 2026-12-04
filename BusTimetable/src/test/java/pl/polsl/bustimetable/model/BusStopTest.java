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
 * @author SuperStudent-PL
 * @version 1.4
 */
public class BusStopTest {
    private BusStop busStop;
    
    // Before every test creates new bus stop named testBusStop.
    @BeforeEach
    public void setUp() {       
        busStop = new BusStop("testBusStop");
    }
    
    static Stream<Bus> methodCreatingOneBus() {
        return Stream.of(
                new Bus("1"),
                new Bus("12"),
                new Bus("123")
        );
    }
    
    static Stream<Arguments> methodCreatingTwoBuses() {
        return Stream.of(
                arguments(new Bus("123"), new Bus("321")),
                arguments(new Bus("321"), new Bus("321"))
        );
    }
    
    // Checks if the first bus with a name ("1", "12", "123") is added to an empty bus stop.    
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
    
    // Checks adding two bus lines with different names ("123", "321") and with identical names ("321", "321")
    // and checks if the second bus with different name was added to the bus stop.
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
