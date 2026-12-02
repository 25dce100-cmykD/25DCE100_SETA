package club.app;

import java.util.Locale;
import club.model.BasicMembership;
import club.model.FreezeLimitException;
import club.model.Freezable;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;

public class Main {
    public static void main(String[] args) {
        Membership[] members = {
                new BasicMembership("Asha", 3),
                new BasicMembership("Ravi"),
                new PremiumMembership("Meera", 6),
                new PremiumMembership("Karan", 12)
        };

        for (Membership member : members) {
            System.out.println("Created: " + member.receipt());
        }

        try {
            new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        handleFreeze(members[2], 20);
        handleFreeze(members[2], 15);
        handleFreeze(members[3], 30);
        handleFreeze(members[0], 10);

        double total = 0;
        for (Membership member : members) {
            total += member.totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.println(String.format(Locale.US, "Total fees: Rs. %.2f", total));
    }

    private static void handleFreeze(Membership member, int days) {
        if (member instanceof Freezable) {
            Freezable freezable = (Freezable) member;
            try {
                freezable.freeze(days);
                System.out.println(member.getName() + ": frozen "
                        + days + " day(s)");
            } catch (FreezeLimitException e) {
                System.out.println(member.getName() + ": " + e.getMessage());
            }
        } else {
            System.out.println(member.getName()
                    + ": freezing not available for " + member.type());
        }
    }
}
