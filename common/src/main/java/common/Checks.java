package common;

public final class Checks {
    private Checks() {}

    public static void c(int actual, int expected) {
        c((long) actual, expected);
    }

    public static void c(long actual, long expected) {
        if (actual != expected) {
            throw new IllegalStateException("Check failed: expected " + expected + " but got " + actual);
        }
    }
}
