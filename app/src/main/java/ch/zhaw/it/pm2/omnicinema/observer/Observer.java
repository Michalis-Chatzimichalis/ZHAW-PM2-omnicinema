package ch.zhaw.it.pm2.omnicinema.observer;

public interface Observer<T> {
    void update(T oldValue, T newValue);
}