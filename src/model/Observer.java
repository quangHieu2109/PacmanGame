package model;

import model.gameEvent.GameEvent;

public interface Observer {
    void update(GameEvent gameEvent);
}
