package model;

import model.gameEvent.GameEvent;

import java.util.ArrayList;
import java.util.List;

public class GameEventNotify implements Subject{
    List<Observer> observers = new ArrayList<Observer>();
    @Override
    public void registerObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        if(observers.contains(o)) observers.remove(o);

    }

    @Override
    public void notifyObservers(GameEvent gameEvent) {
        for(Observer o :  observers){
            o.update(gameEvent);
        }

    }
}
