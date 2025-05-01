package ch.zhaw.it.pm2.omnicinema.observer;

import ch.zhaw.it.pm2.omnicinema.model.Seat;

import java.util.ArrayList;
import java.util.List;

public class SeatObservable implements Observable<List<Seat>> {
    private final List<Observer<List<Seat>>> observers = new ArrayList<>();

    @Override
    public void addObserver(Observer<List<Seat>> observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer<List<Seat>> observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(List<Seat> oldSeats, List<Seat> newSeats) {
        for (Observer<List<Seat>> observer : observers) {
            observer.update(oldSeats, newSeats);
        }
    }
}