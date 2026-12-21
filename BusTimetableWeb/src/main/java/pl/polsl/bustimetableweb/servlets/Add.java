package pl.polsl.bustimetableweb.servlets;

import java.util.ArrayList;
import lombok.*;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import pl.polsl.bustimetable.exceptions.BusTimetableException;
import pl.polsl.bustimetable.model.Bus;
import pl.polsl.bustimetable.model.BusStop;

/**
 * Adds bus stops, bus lines and departure times.
 *
 * AI helped share the bus stop list between servlets using ServletContext.
 * 
 * @author Bartosz Dyba
 * @version 1.5
 */
@Getter
@Setter
@NoArgsConstructor
@WebServlet(name = "Add", urlPatterns = {"/AddService"}, loadOnStartup = 1)
public class Add extends HttpServlet {

    /** List of bus stops shared by all servlets. */
    ArrayList<BusStop> busStops;
    
    /** Creates the bus stop list and stores it in the servlet context. */
    @Override
    public void init() {
        busStops = new ArrayList<>();
        getServletContext().setAttribute("busStops", busStops);
    }
    
    /** Holds currently used bus stop. */
    public BusStop currentBusStop;
    
    /** Holds currently used bus line. */
    public Bus currentBusLine;
    
    /**
     * Adds a departure time to the current bus line.
     *
     * @param time the departure hour to add
     * @return a success message or an error message
     */
    public String addDepartureTime(String time){
        if (time == null || time.isBlank()) {
            return "Departure time cannot be empty!!!";
        }
        try{
            int intInput = Integer.parseInt(time);
            currentBusLine.addDepartureTime(intInput);
        } catch (BusTimetableException e) {
            return e.getMessage();
        } catch (NumberFormatException e) {
            return "Time must be a number!!!";
        }
        return "Added departure time";
    }
    
    /**
     * Adds a bus line to the current bus stop.
     * Sets the new line as the current bus line.
     *
     * @param name the name of the bus line to add
     * @return a success message or an error message
     */
    public String addBusLine(String name){
        for (Bus bus : currentBusStop.buses()) {
            if (bus.busName().equals(name)){
                currentBusLine = bus;
                return "Bus line already exists!!!";
            }
        }
        try{
            Bus bus = new Bus(name);
            currentBusLine = bus;
            currentBusStop.addBusLine(bus);
        } catch (BusTimetableException e) {
            return e.getMessage();
        }
        return "Added bus line";
    }

    /**
     * Adds a bus stop to the shared list.
     * Sets the new bus stop as the current bus stop.
     *
     * @param name the name of the bus stop to add
     * @return a success message or an error message
     */
    public String addBusStop(String name){
        String busStopName = name;
        for (BusStop busStop : busStops) {
            if(busStop.busStopName().equals(busStopName)){
                currentBusStop = busStop;
                return "Bus stop already exists!!!";
            }
        }
        
        try {
            BusStop busStop = new BusStop(busStopName);
            busStops.add(busStop);
            currentBusStop = busStop;

        } catch (BusTimetableException e) {
            return e.getMessage();
        }
        return "Added bus stop";
    }
    
    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     * Adds bus stops, bus lines and departure times.
     * Displays the previously added bus stop stored in a cookie.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        // Get bus stop, bus line and departure time
        String busStop = request.getParameter("addBusStop");
        String busLine = request.getParameter("addBusLine");
        String departureTime = request.getParameter("addDepartureTime");
        
        String result1 = addBusStop(busStop);
        String result2 = addBusLine(busLine);
        String result3 = addDepartureTime(departureTime);

        try (PrintWriter out = response.getWriter()) {
            out.println("<html>");
            out.println("<body>");
            Cookie[] cookies = request.getCookies();
            String lastAddedBusStop = "nothing";
            if (cookies != null) {
                for (Cookie cookie : cookies) {
                    if (cookie.getName().equals("lastAdded")) {
                        lastAddedBusStop = cookie.getValue();
                        break;
                    }
                }
            }
            out.println("<h1>" + result1 + "<br>" + result2 + "<br>" + result3 + "<br></h1>");
            out.println("Previously added bus stop: " + lastAddedBusStop);
            out.println("</body>");
            out.println("</html>");
            
            if (result1.equals("Added bus stop")){
                Cookie cookie = new Cookie("lastAdded", busStop.replace(' ', '_').replace(',', '_'));
                response.addCookie(cookie);
            }
        }
    }
    
    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Adds bus stops, bus lines and departure times.";
    }// </editor-fold> 
}
