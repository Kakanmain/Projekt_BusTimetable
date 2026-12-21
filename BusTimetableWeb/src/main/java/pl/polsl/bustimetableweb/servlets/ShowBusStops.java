package pl.polsl.bustimetableweb.servlets;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import java.util.ArrayList;
import pl.polsl.bustimetable.model.BusStop;

/**
 * Displays all bus stops sorted by name.
 * 
 * @author Bartosz Dyba
 * @version 1.5
 */
@WebServlet(name = "ShowBusStops", urlPatterns = {"/ShowBusStops"})
public class ShowBusStops extends HttpServlet {
    
    /** List of bus stops shared by all servlets. */
    private ArrayList<BusStop> busStops;
    
    /** Gets the shared bus stop list from the servlet context. */
    @Override
    public void init() {
        busStops = (ArrayList<BusStop>)getServletContext().getAttribute("busStops");
    }
    
    /**
     * Sorts the bus stops by name and joins their names into one string.
     *
     * @return a StringBuilder containing the sorted bus stop names
     */
    public StringBuilder showBusStopsMethod(){
        BusStop.BusStopSorter sorter = (first, second) -> first.busStopName().compareTo(second.busStopName());

        StringBuilder message = new StringBuilder();

        busStops.stream()
                .sorted((first, second) -> sorter.compare(first, second))
                .map(busStop -> busStop.busStopName())
                .forEach(name -> message.append(name).append("; \n"));

        return message;
    }
    
    
    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     * Displays all bus stops sorted by name.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        StringBuilder list = showBusStopsMethod();
    
        try (PrintWriter out = response.getWriter()) {
            out.println("<html>");
            out.println("<body>");
            out.println("<h1>Bus stops:</h1>");
            if (list.isEmpty()) {
                out.println("There are no bus stops!");
            } else {
                out.println(list.toString());
            }
            out.println("</body>");
            out.println("</html>");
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
        return "Displays all bus stops sorted by name.";
    }// </editor-fold>
}
