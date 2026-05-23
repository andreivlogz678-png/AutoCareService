import java.time.LocalTime;
import java.util.Objects;

public class TimeInterval {
    private LocalTime start;
    private LocalTime end;

    public TimeInterval(String start, String end) {
        this.start = LocalTime.parse(start);
        this.end = LocalTime.parse(end);
    }

    public LocalTime getStart() { return start; }
    public LocalTime getEnd() { return end; }

    public boolean contains(LocalTime time) {
        return (time.equals(start) || time.isAfter(start)) &&
                (time.equals(end) || time.isBefore(end));
    }

    @Override
    public String toString() {
        return start + " - " + end;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TimeInterval)) return false;
        TimeInterval that = (TimeInterval) o;
        return Objects.equals(start, that.start) && Objects.equals(end, that.end);
    }

    @Override
    public int hashCode() {
        return Objects.hash(start, end);
    }
}
