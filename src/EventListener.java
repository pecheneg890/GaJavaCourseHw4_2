/**
 * Интерфейс который должен реализовывать подписчик
 */
public interface EventListener {
    void update(ChangeType changeType, String newString);
}
