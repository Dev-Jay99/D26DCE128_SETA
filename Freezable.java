public interface Freezable {
    void freeze(int days) throws FreezeLimitException;

    int getFrozenDays();
}
