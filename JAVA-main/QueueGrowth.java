import java.util.Arrays;

class Event {
    String name;

    Event(String name) {
        this.name = name;
    }
}

public class QueueGrowth {

    public static Event[] growQueue(Event[] current, int newCapacity) {
        if (newCapacity < current.length) {
            throw new IllegalArgumentException(
                "New capacity cannot be smaller than current capacity"
            );
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {
        Event[] current = {
            new Event("Login"),
            new Event("Purchase")
        };

        Event[] larger = growQueue(current, 4);

        System.out.println(larger.length);
        System.out.println(larger[0].name);
        System.out.println(larger[2]);
    }
}