package ch.zhaw.it.pm2.omnicinema.observer;

import java.util.List;

public interface Observable<T> {
    void addObserver(Observer<T> observer);
    void removeObserver(Observer<T> observer);
    void notifyObservers(T oldValue, T newValue);
}