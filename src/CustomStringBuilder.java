/**
 * StringBuilder с возможностью подписки
 */
public class CustomStringBuilder{
    private final StringBuilder builder;
    EventManager events;

    public CustomStringBuilder(){
        events = new EventManager();
        builder = new StringBuilder();
    }
    public CustomStringBuilder(String str){
        this();
        builder.append(str);
    }

    public CustomStringBuilder append(String str){
        builder.append(str);
        events.notify(ChangeType.APPENDED, this.toString());
        return this;
    }

    public CustomStringBuilder reverse(){
        builder.reverse();
        events.notify(ChangeType.REVERSED, this.toString());
        return this;
    }

    public CustomStringBuilder delete(int start, int end){
        builder.delete(start, end);
        events.notify(ChangeType.DELETE, this.toString());
        return this;
    }


    public CustomStringBuilder replace(int start, int end, String str){
        builder.replace(start, end, str);
        events.notify(ChangeType.REPLACE, this.toString());
        return this;
    }


    public CustomStringBuilder insert(int offset, String str){
        builder.insert(offset, str);
        events.notify(ChangeType.INSERT, this.toString());
        return this;
    }

    @Override
    public String toString(){
        return builder.toString();
    }

}
