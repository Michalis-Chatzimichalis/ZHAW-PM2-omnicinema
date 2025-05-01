package ch.zhaw.it.pm2.omnicinema.observer;

import ch.zhaw.it.pm2.omnicinema.model.Screening;

import java.util.ArrayList;
import java.util.List;

public class ScreeningObservable implements Observable<List<Screening>> {
    private final List<Observer<List<Screening>>> observers = new ArrayList<>();

    @Override
    public void addObserver(Observer<List<Screening>> observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer<List<Screening>> observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(List<Screening> oldState, List<Screening> newState) {
        for (Observer<List<Screening>> observer : observers) {
            observer.update(oldState, newState);
        }
    }
}