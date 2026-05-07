import data.Database;
import view.MainFrame;

import javax.swing.SwingUtilities;

/**
 * Entry point of the Budget Application.
 *
 * <p>This class is responsible for starting the application by:
 * <ul>
 *     <li>Initializing the database (creating tables if not exist)</li>
 *     <li>Launching the Swing UI safely on the Event Dispatch Thread (EDT)</li>
 * </ul>
 * </p>
 *
 * <p>This follows standard Java Swing best practices using SwingUtilities.invokeLater.</p>
 */
public class Main {

    /**
     * Main method - application starting point.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {

        // Initialize database and ensure all tables exist
        Database.init();

        // Start GUI on Event Dispatch Thread (important for Swing thread safety)
        SwingUtilities.invokeLater(MainFrame::new);
    }
}