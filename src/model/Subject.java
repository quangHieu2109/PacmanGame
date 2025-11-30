package model;


import model.gameEvent.GameEvent;

public interface Subject {
    void registerObserver(Observer o);

    void removeObserver(Observer o);

    void notifyObservers(GameEvent gameEvent);
}