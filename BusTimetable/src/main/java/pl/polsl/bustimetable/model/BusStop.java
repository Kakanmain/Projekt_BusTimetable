package pl.polsl.bustimetable.model;

import pl.polsl.bustimetable.exceptions.BusTimetableException;
import java.util.ArrayList;

/**
 * Represents a bus stop with its name and bus lines.
 * 
 * @param busStopName Name of the bus stop.
 * @param buses List of bus lines assigned to the bus stop.
 * @author Bartosz Dyba
 * @version 1.3
 */
public record BusStop(String busStopName, ArrayList<Bus> buses) {
    /**
     * Creates a new bus stop with the entered name.
     * Throws an exception if the name is empty.
     *
     * @param name the name of the bus stop
     * @throws BusTimetableException if the bus stop name is empty
     */
    public BusStop(String name){
        if (name.isEmpty()){
            throw new BusTimetableException("Bus stop name cannot be empty!!!");
        }
        
        this(name, new ArrayList<>());
    }

    /**
     * Adds a new bus line to the bus stop.
     * Throws an exception if the bus line already exists.
     * 
     * @param line name of the bus line
     * @throws BusTimetableException if the bus line already exists at this bus stop
     */
    public void addBusLine(Bus line){
        for (Bus bus : buses){
            if (bus.busName().equals(line.busName())) {
                throw new BusTimetableException("Bus already exists at this bus stop!!!");
            }
        }
        buses.add(line);
    }
    
    /** Functional interface used to compare two bus stops. */
    @FunctionalInterface
    public interface BusStopSorter {
        
        /**
         * Compares two bus stops.
         *
         * @param first first bus stop to compare
         * @param second second bus stop to compare
         * @return negative, zero or positive integer depending on the result
         */
        int compare(BusStop first, BusStop second);
    }
}