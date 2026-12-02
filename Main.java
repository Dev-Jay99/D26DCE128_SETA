public class Main {
    public static void main(String[] args) {
        Membership[] memberships = new Membership[5];

        try {
            memberships[0] = new BasicMembership("Asha", 3);
            System.out.println(memberships[0].receipt());
        } catch (InvalidDurationException e) {
            System.out.println(e.getMessage());
        }

        try {
            memberships[1] = new BasicMembership("Ravi");
            System.out.println(memberships[1].receipt());
        } catch (InvalidDurationException e) {
            System.out.println(e.getMessage());
        }

        try {
            memberships[2] = new PremiumMembership("Meera", 6);
            System.out.println(memberships[2].receipt());
        } catch (InvalidDurationException e) {
            System.out.println(e.getMessage());
        }

        try {
            memberships[3] = new PremiumMembership("Karan", 12);
            System.out.println(memberships[3].receipt());
        } catch (InvalidDurationException e) {
            System.out.println(e.getMessage());
        }

        try {
            memberships[4] = new BasicMembership("Tina", 0);
            System.out.println(memberships[4].receipt());
        } catch (InvalidDurationException e) {
            System.out.println(e.getMessage());
        }

        for (int i = 0; i < 3; i++) {
            Membership membership = memberships[i];
            try {
                if (membership instanceof Freezable) {
                    Freezable member = (Freezable) membership;
                    member.freeze(20);
                    System.out.println(membership.getName() + ": frozen "
                            + member.getFrozenDays() + " day(s)");
                } else {
                    System.out.println(membership.getName()
                            + ": freezing not available for " + membership.type());
                }
            } catch (FreezeLimitException e) {
                System.out.println(membership.getName() + ": " + e.getMessage());
            }
        }

        try {
            Membership membership = memberships[3];
            if (membership instanceof Freezable) {
                Freezable member = (Freezable) membership;
                member.freeze(15);
                System.out.println(membership.getName() + ": frozen "
                        + member.getFrozenDays() + " day(s)");
            } else {
                System.out.println(membership.getName()
                        + ": freezing not available for " + membership.type());
            }
        } catch (FreezeLimitException e) {
            Membership membership = memberships[3];
            System.out.println(membership.getName() + ": " + e.getMessage());
        }

        try {
            Membership membership = memberships[3];
            if (membership instanceof Freezable) {
                Freezable member = (Freezable) membership;
                member.freeze(30);
                System.out.println(membership.getName() + ": frozen "
                        + member.getFrozenDays() + " day(s)");
            } else {
                System.out.println(membership.getName()
                        + ": freezing not available for " + membership.type());
            }
        } catch (FreezeLimitException e) {
            Membership membership = memberships[3];
            System.out.println(membership.getName() + ": " + e.getMessage());
        }

        try {
            Membership membership = memberships[0];
            if (membership instanceof Freezable) {
                Freezable member = (Freezable) membership;
                member.freeze(10);
                System.out.println(membership.getName() + ": frozen "
                        + member.getFrozenDays() + " day(s)");
            } else {
                System.out.println(membership.getName()
                        + ": freezing not available for " + membership.type());
            }
        } catch (FreezeLimitException e) {
            Membership membership = memberships[0];
            System.out.println(membership.getName() + ": " + e.getMessage());
        }

        int count = Membership.getCreated();
        double totalFees = 0.0;
        for (Membership membership : memberships) {
            if (membership != null) {
                totalFees += membership.totalFee();
            }
        }
        System.out.println("Memberships created: " + count);
        System.out.println("Total fees: Rs. " + String.format("%.2f", totalFees));
    }
}
