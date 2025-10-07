public class Main {
    public static void main(String[] args) {

        CustomStringBuilder stringBuilder = new CustomStringBuilder();
        //регистрируем 2 подписчиков
        SampleSubscriber subscriber1 = new SampleSubscriber("подписчик1");
        SampleSubscriber subscriber2 = new SampleSubscriber("подписчик2");
        stringBuilder.events.attach(subscriber1);
        stringBuilder.events.attach(subscriber2);

        stringBuilder.append("тевирп").reverse();
        //отменяем подписку у 1-го подписчика
        stringBuilder.events.detach(subscriber2);
        stringBuilder.append(" незнакомец").insert(7, "неизвестный ");
        stringBuilder.replace(7, 18, "таинственный");
        stringBuilder.delete(20, 22);
    }
}