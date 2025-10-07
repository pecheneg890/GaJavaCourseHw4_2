/**
 * Пример подписчика
 */
public class SampleSubscriber implements EventListener{
    String name;
    SampleSubscriber(String name){
        this.name = name;
    }
    @Override
    public void update(ChangeType changeType, String newString) {
        System.out.println("Подписчик: " + name + " Событие: " + changeType + ". Новая строка: " + newString);
    }
}
