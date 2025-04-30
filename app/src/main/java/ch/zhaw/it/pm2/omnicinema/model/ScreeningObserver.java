package ch.zhaw.it.pm2.omnicinema.model;

import java.util.List;

public class ScreeningObserver {

    /**
     * This method is called when the screening information is updated.
     *
     * @param oldAvailableScreenings
     * @param newAvailableScreenings
     */
    public void updateScreenings(List<Screening> oldAvailableScreenings, List<Screening> newAvailableScreenings) {
        // Implementation for updating the screening information
        // This could involve updating a UI element or notifying the user of the change
        // For example, you could update a list of screenings displayed in the UI
        // This is a placeholder implementation
        System.out.println("Screenings updated:");
        System.out.println("Old Available Screenings: " + oldAvailableScreenings);
        System.out.println("New Available Screenings: " + newAvailableScreenings);
        view.refreshScreeningList(newAvailableScreenings);

    }

}
