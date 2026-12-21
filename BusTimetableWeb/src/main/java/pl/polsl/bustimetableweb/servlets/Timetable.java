package pl.polsl.bustimetableweb.servlets;


import java.util.ArrayList;
import pl.polsl.bustimetable.model.Bus;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import pl.polsl.bustimetable.model.BusStop;

/**
 * Displays the bus lines and departure times for a given bus stop.
 * 
 * @author Bartosz Dyba
 * @version 1.5
 */
@WebServlet(name = "Timetable", urlPatterns = {"/Timetable"})
public class Timetable extends HttpServlet {
    /** List of bus stops shared by all servlets. */
    private ArrayList<BusStop> busStops;
    
    /** Gets the shared bus stop list from the servlet context. */
    @Override
    public void init() {
        busStops = (ArrayList<BusStop>)getServletContext().getAttribute("busStops");
    }
    
    /**
    * Builds the timetable of the given bus stop.
    *
    * @param name the name of the bus stop
    * @return timetable of given bus stop
    */
    public String showTimetable(String name){ 
        if (name == null || name.isBlank()) {
            return "Please enter a bus stop name to show its timetable!";
        } else {
            StringBuilder message = new StringBuilder();
            for (BusStop busStop : busStops) {
                if(busStop.busStopName().equals(name)){
                    for (Bus bus : busStop.buses()) {

                        message.append(bus.busName()).append (": ");
                        message.append(System.lineSeparator());

                        for (int time : bus.departureTimes()){
                            message.append(time).append(" ");
                        }
                        message.append("; \n");

                    }
                }
            }
            if(message.toString().equals("")) {
                return "There is no bus stop of given name to show!!!";
            }
            return (message.toString());
        }
    }
    
    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     * Displays the bus lines and departure times for a given bus stop.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        // Get the bus stop name from the request.
        String busStopToShow = request.getParameter("busStop");
        
        String result = showTimetable(busStopToShow);
    
        try (PrintWriter out = response.getWriter()) {
            out.println("<html>\n<body>\n<h1>" + result + "</h1>\n");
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
        return "Displays the bus lines and departure times for a given bus stop.";
    }// </editor-fold>
}
