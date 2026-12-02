public abstract class Membership {
    private final String id;
    private final String name;
    private final int months;
    private static int counter = 0;

    public Membership(String name, int months) throws InvalidDurationException {
        if (months < 1 || months > 24) {
            throw new InvalidDurationException(
                    "Invalid duration: " + months + " (allowed 1 to 24)");
        }

        this.name = name;
        this.months = months;
        this.id = "FC" + String.format("%03d", counter++);
    }

    public abstract String type();

    public abstract double monthlyFee();

    public double totalFee() {
        return monthlyFee() * months;
    }

    public String receipt() {
        return id + " " + name + " " + type() + " " + months
                + " month(s) Rs. " + String.format("%.2f", totalFee());
    }

    public String getName() {
        return name;
    }

    public int getMonths() {
        return months;
    }

    public static int getCreated() {
        return counter;
    }
}
