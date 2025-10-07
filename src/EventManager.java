import java.util.*;

/**
 * Менеджер событий
 */
public class EventManager {
    ArrayList<EventListener> listeners = new ArrayList<>();

    public void attach(EventListener listener){
        listeners.add(listener);
    }

    public void detach(EventListener listener){
        listeners.remove(listener);
    }

    public void notify(ChangeType changeType, String newString){
        for (EventListener listener: this.listeners){
            listener.update(changeType, newString);
        }
    }
}
