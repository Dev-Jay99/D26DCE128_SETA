public class PremiumMembership extends Membership implements Freezable {
    private static final int MAX_FREEZE_DAYS = 30;
    private int frozenDays = 0;

    public PremiumMembership(String name, int months) throws InvalidDurationException {
        super(name, months);
    }

    @Override
    public String type() {
        return "PREMIUM";
    }

    @Override
    public double monthlyFee() {
        if (getMonths() >= 6) {
            return 2000.0 * 0.9;
        }
        return 2000.0;
    }

    @Override
    public void freeze(int days) throws FreezeLimitException {
        if (days < 0)
         {
            throw new FreezeLimitException("Freeze days cannot be negative");
        }

        int daysLeft = MAX_FREEZE_DAYS - frozenDays;
        if (days + frozenDays > MAX_FREEZE_DAYS) {
            throw new FreezeLimitException(
                    "Freeze limit exceeded: only " + daysLeft + " day(s) left");
        }
        frozenDays += days;
    }

    @Override
    public int getFrozenDays() {
        return frozenDays;
    }
}
