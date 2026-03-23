package duration;

public enum Unit {
    YEAR(365L * 24 * 60 * 60),
    DAY(24L * 60 * 60),
    HOUR(60L * 60),
    MINUTE(60L),
    SECOND(1L);

    private final long seconds;

    Unit(long seconds) {
        this.seconds = seconds;
    }

    public long getSeconds() {
        return seconds;
    }
}
