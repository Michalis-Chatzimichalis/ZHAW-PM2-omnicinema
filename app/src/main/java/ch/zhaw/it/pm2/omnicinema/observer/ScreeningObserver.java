package ch.zhaw.it.pm2.omnicinema.observer;

import ch.zhaw.it.pm2.omnicinema.model.Screening;
import ch.zhaw.it.pm2.omnicinema.ui.LandingPageController;

import java.util.List;

public class ScreeningObserver implements Observer<List<Screening>> {
    private final LandingPageController view;

    public ScreeningObserver(LandingPageController view) {
        this.view = view;
    }

    @Override
    public void update(List<Screening> oldScreenings, List<Screening> newScreenings) {
        if (newScreenings.isEmpty()) {
            view.showNoResultsFound();
        } else {
            view.displayScreenings(newScreenings);
        }
    }
}