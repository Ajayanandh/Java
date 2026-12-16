import java.util.Arrays;

class Event {
    String name;

    Event(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}

public class CapacityExpansion {
    static Event[] growQueue(Event[] current, int newCapacity) {
        if (newCapacity < current.length) {
            throw new IllegalArgumentException("Capacity cannot decrease");
        }
        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {
        Event[] current = {
            new Event("Login"),
            new Event("Logout")
        };

        Event[] result = growQueue(current, 5);
        System.out.println(Arrays.toString(result));
    }
}
