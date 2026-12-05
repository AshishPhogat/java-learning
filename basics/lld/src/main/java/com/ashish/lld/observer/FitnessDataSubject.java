package com.ashish.lld.observer;

public interface FitnessDataSubject {
    void registerObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers();
}
