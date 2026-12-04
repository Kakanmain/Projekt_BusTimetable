package pl.polsl.bustimetable.controller;

import java.util.ArrayList;
import lombok.*;

import pl.polsl.bustimetable.model.BusStop;
import pl.polsl.bustimetable.model.Bus;
import pl.polsl.bustimetable.exceptions.BusTimetableException;
import pl.polsl.bustimetable.view.Window;

/**
 * Controller responsible for managing bus stops and handling user commands.
 * Connects the model with the window.
 * 
 * @author Bartosz Dyba
 * @version 1.2
 */
@Getter
@Setter
@NoArgsConstructor
public class Controller {   
    /** List of all created bus stops. */
    private ArrayList<BusStop> busStops = new ArrayList<>();
    
    /** Holds currently used bus stop. */
    private BusStop currentBusStop;
    
    /** Holds currently used bus line. */
    private Bus currentBusLine;
    
    /** Holds argument provided by user. */
    private String arg;
    
    /** Holds the Window object used for communication with the GUI. */
    private Window window;
    
    /**
     * Adds departure time to currentBusLine.
     * Displays an error message if the input is invalid.
     * 
     * @param time time to add
     * @return boolean whether the operation was successful or not
     */
    public boolean addDepartureTime(String time){
        boolean success = true;
        try{
            int intInput = Integer.parseInt(time);
            currentBusLine.addDepartureTime(intInput);
        } catch (BusTimetableException e) {
            window.popupError(e.getMessage());
            success = false;
        } catch (NumberFormatException e) {
            window.popupError("Time must be a number!!!");
            success = false;
        }
        return success;
    }
    
    /**
     * Adds bus line to currentBusStop 
     * and changes currentBusLine to the new one.
     * Displays an error message if the input is invalid.
     * 
     * @param name the name of bus line to add
     * @return boolean whether the operation was successful or not
     */
    public boolean addBusLine(String name){
        boolean success = true;
        
        try{
            Bus bus = new Bus(name);
            currentBusStop.addBusLine(bus);
            currentBusLine = bus;
        } catch (BusTimetableException e) {
            window.popupError(e.getMessage());
            success = false;
        }
        return success;
    }
       
    /**
     * Adds new bus stop and changes currentBusStop to the new one.
     * Displays an error message if the input is invalid.
     * 
     * @param name the name of bus stop to add
     * @return boolean whether the operation was successful or not
     */
    public boolean addBusStop(String name){
        boolean success = true;
        String busStopName = name;
        for (BusStop busStop : busStops) {
            if(busStop.busStopName().equals(busStopName)){
                window.popupError("Bus stop already exists!!!");
                return false;
            }
        }
        
        try {
            BusStop busStop = new BusStop(busStopName);
            busStops.add(busStop);
            currentBusStop = busStop;

        } catch (BusTimetableException e) {
            window.popupError(e.getMessage());
            success = false;
        }
        return success;
    }
    
    /**
     * Deletes an existing bus stop.
     * Displays a warning message if name is empty.
     * Displays an error message if the input is invalid.
     * 
     * @param name the name of bus stop to delete
     * @return boolean whether the operation was successful or not
     */
    public boolean deleteBusStop(String name){
        boolean success = true;
        if(name.isBlank()){
            success = false;
            window.popupWarning("Please enter bus stop name to delete!");
        } else {
            int i = 0;
            
            try{
            for (BusStop busStop : busStops) {
                if(busStop.busStopName().equals(name)) break;
                i++;
            }
            busStops.remove(i);
            } catch (IndexOutOfBoundsException e){
                window.popupError("There is no bus stop of given name to delete!!!");
                success = false;
            }
        }
        return success;
    }

    /**
     * Creates new 2D ArrayList with rows equal to number of bus lines
     * at the given bus stop and two columns (bus line | times of departure).
     * Then it inputs bus lines and their time of departure to this list.
     * 
     * AI-assisted code:
     * With complexity of javax.swing.table.DefaultTableModel,
     * AI helped create the code to prepare data for a JTable in Swing.
     * 
     * @param name the name of bus stop timetable to show
     * @return 2D ArrayList of bus lines with their times of departure
     *         or null if the bus stop does not exist
     */
    public ArrayList<ArrayList<Object>> showBusStopTimetable(String name) {
        for (BusStop busStop : busStops) {
            if (busStop.busStopName().equals(name)) {
                ArrayList<ArrayList<Object>> data = new ArrayList<>();

                for (Bus bus : busStop.buses()) {
                    StringBuilder message = new StringBuilder();

                    for (int time : bus.departureTimes()) {
                        message.append(time).append(" ");
                    }

                    ArrayList<Object> row = new ArrayList<>();
                    row.add(bus.busName());
                    row.add(message.toString());

                    data.add(row);
                }

                return data;
            }
        }
        return null;
    }
    
    /**
     * Creates a sorted list of all bus stop names.
     * Uses Stream API and lambda expressions to sort bus stops,
     * extract their names and append them to StringBuilder.
     * 
     * AI-assisted code:
     * Helped with using functional interface using lambda functions and .stream
     * 
     * @return StringBuilder to correctly show sorted bus stop names in GUI
     */
    public StringBuilder showBusStops(){
        BusStop.BusStopSorter sorter = (first, second) -> first.busStopName().compareTo(second.busStopName());

        StringBuilder message = new StringBuilder();

        busStops.stream()
                .sorted((first, second) -> sorter.compare(first, second))
                .map(busStop -> busStop.busStopName())
                .forEach(name -> message.append(name).append("\n"));

        return message;
    }
}
