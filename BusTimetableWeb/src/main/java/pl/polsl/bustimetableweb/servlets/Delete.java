package pl.polsl.bustimetableweb.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.util.ArrayList;
import pl.polsl.bustimetable.model.BusStop;

/**
 * Deletes a bus stop from the shared list.
 * 
 * @author Bartosz Dyba
 * @version 1.5
 */
@WebServlet(name = "Delete", urlPatterns = {"/DeleteService"})
public class Delete extends HttpServlet {
    /** List of bus stops shared by all servlets. */
    private ArrayList<BusStop> busStops;
    
    /** Gets the shared bus stop list from the servlet context. */
    @Override
    public void init() {
        busStops = (ArrayList<BusStop>)getServletContext().getAttribute("busStops");
    }
    
    /**
     * Removes the bus stop with the given name from the list.
     *
     * @param name the name of the bus stop to remove
     * @return a success message or an error message
     */
    public String deleteBusStop(String name){
        if (name == null || name.isBlank()) {
            return "Please enter bus stop name to delete!";
        } else {
            int i = 0;
            
            try{
            for (BusStop busStop : busStops) {
                if(busStop.busStopName().equals(name)) break;
                i++;
            }
            busStops.remove(i);
            } catch (IndexOutOfBoundsException e){
                return "There is no bus stop of given name to delete!!!";
            }
        }
        return "Deleted bus stop";
    }
    
    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     * Deletes a bus stop from the shared list.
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
        String busStopToDelete = request.getParameter("delBusStop");
        
        String result = deleteBusStop(busStopToDelete);
    
        try (PrintWriter out = response.getWriter()) {
            out.println("<html>\n<body>\n<h1>" + result + "!!!</h1>\n");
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
        return "Deletes a bus stop from the shared list.";
    }// </editor-fold>
}
