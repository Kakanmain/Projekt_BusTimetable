package pl.polsl.bustimetable.model;

import pl.polsl.bustimetable.exceptions.BusTimetableException;
import java.util.ArrayList;

/**
 * Represents a bus with its name and departure times.
 * 
 * @param busName Name of the bus line.
 * @param departureTimes List of departure hours.
 * @author Bartosz Dyba
 * @version 1.3
 */
public record Bus(String busName, ArrayList<Integer> departureTimes) {
    
    /**
     * Creates a new bus with the entered name.
     * Throws an exception if the name is empty or too long.
     * 
     * @param name the name of the bus
     * @throws BusTimetableException if the name is empty or too long
     */
    public Bus(String name){
        if (name.isEmpty()){
            throw new BusTimetableException("Bus line cannot be empty!!!");
        }else if (name.length() > 3) {
            throw new BusTimetableException("Bus line name is too long!!!");
        }
        
        this(name, new ArrayList<>());
    }

    /**
     * Adds a departure time to the bus line.
     * Throws an exception if the time is outside the allowed range.
     * 
     * @param time the departure time to add
     * @throws BusTimetableException if the time is not between 0 and 24
     */
    public void addDepartureTime(int time){
        if ((time > 23) || (time < 0)){
            throw new BusTimetableException("Time of departure must be between 0 and 23!!!");
        }
        departureTimes.add(time);
    }
}
