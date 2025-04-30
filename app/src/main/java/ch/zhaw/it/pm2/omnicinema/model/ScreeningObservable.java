package ch.zhaw.it.pm2.omnicinema.model;

import java.util.List;

public class ScreeningObservable {

    public void addObserver(ScreeningObservable screeningObservable) {
        // Implementation for adding an observer to the screening observable
        // This could involve maintaining a list of observers and notifying them of changes
    }

    public void removeObserver(ScreeningObservable screeningObservable) {
        // Implementation for removing an observer from the screening observable
        // This could involve removing the observer from the list of observers
    }

    public void notifyObserver(List<Screening> oldAvailableScreenings, List<Screening> newAvailableScreenings) {
        // Implementation for notifying all observers of a change in the screening
        // This could involve iterating through the list of observers and calling a method on each
    }

}
