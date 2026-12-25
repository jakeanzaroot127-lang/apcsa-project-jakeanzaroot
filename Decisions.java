/*
 * AI citation: OpenAI ChatGPT helped draft this code on December 24, 2026.
 * LiveLegends Decisions Lab
 */

public class Decisions {

    // 1. Simple if: Does the event have viewers?
    public static boolean hasViewers(int viewers) {
        if (viewers > 0) {
            return true;
        }
        return false;
    }

    // 2. If/else: Is the entry free or paid?
    public static String freeOrPaid(int fee) {
        if (fee == 0) {
            return "Free";
        } else {
            return "Paid";
        }
    }

    // 3. Else-if: Which game is being played?
    public static String gameType(String game) {
        if (game != null && game.equals("Fortnite")) {
            return "Fortnite";
        } else if (game != null && game.equals("Minecraft")) {
            return "Minecraft";
        } else if (game != null && game.equals("Valorant")) {
            return "Valorant";
        } else {
            return "Other";
        }
    }

    // 4. Else-if: How expensive is the entry fee?
    public static String feeLevel(int fee) {
        if (fee == 0) {
            return "Free";
        } else if (fee <= 10) {
            return "Cheap";
        } else {
            return "Expensive";
        }
    }

    // 5. Else-if: How many people are watching?
    public static String audienceSize(int viewers) {
        if (viewers < 1000) {
            return "Small";
        } else if (viewers <= 10000) {
            return "Medium";
        } else {
            return "Large";
        }
    }

    // 6. Nested if: Check the email.
    public static String checkEmail(String email) {
        if (email != null) {
            if (email.contains("@")) {
                return "Valid";
            }
        }
        return "Invalid";
    }

    // 7. Compound &&: Is the prediction correct?
    // Short-circuit: if prediction is null, Java skips the next check.
    public static boolean isCorrect(String prediction, String result) {
        return prediction != null && prediction.equals(result);
    }

    // 8. Compound || and !: Featured event OR free entry?
    public static boolean getsBonus(boolean featured, boolean paid) {
        return featured || !paid;
    }

    // 9. De Morgan's Law: These two answers should always match.
    public static void testDeMorgan(boolean a, boolean b) {
        boolean first = !(a && b);
        boolean second = !a || !b;
        System.out.println("D9: " + first + " and " + second
                + " | Match: " + (first == second));
    }

    // 10. Choice: Pick the right event page.
    public static String eventPage(String game) {
        if (game == null) {
            return "Main Page";
        }

        switch (game) {
            case "Fortnite":
                return "Fortnite Page";
            case "Minecraft":
                return "Minecraft Page";
            case "Valorant":
                return "Valorant Page";
            default:
                return "Main Page";
        }
    }

    // Add up all the points.
    public static int totalPoints(int[] points) {
        int total = 0;
        for (int point : points) {
            total = total + point;
        }
        return total;
    }

    // Find the percent of predictions that were correct.
    public static double percentCorrect(int correct, int total) {
        if (total == 0) {
            return 0;
        }
        return correct * 100.0 / total;
    }

    public static void main(String[] args) {
        System.out.println("LIVELEGENDS TESTS");

        // D1
        System.out.println("D1 true: " + hasViewers(500));
        System.out.println("D1 false: " + hasViewers(0));

        // D2
        System.out.println("D2: " + freeOrPaid(0));
        System.out.println("D2: " + freeOrPaid(5));

        // D3
        System.out.println("D3: " + gameType("Fortnite"));
        System.out.println("D3: " + gameType("Minecraft"));
        System.out.println("D3: " + gameType("Valorant"));
        System.out.println("D3: " + gameType("Chess"));

        // D4
        System.out.println("D4: " + feeLevel(0));
        System.out.println("D4: " + feeLevel(5));
        System.out.println("D4: " + feeLevel(20));

        // D5
        System.out.println("D5: " + audienceSize(500));
        System.out.println("D5: " + audienceSize(5000));
        System.out.println("D5: " + audienceSize(20000));

        // D6
        System.out.println("D6: " + checkEmail("fan@email.com"));
        System.out.println("D6: " + checkEmail("fanemail.com"));
        System.out.println("D6: " + checkEmail(null));

        // D7
        System.out.println("D7 true: " + isCorrect("Alex", "Alex"));
        System.out.println("D7 false: " + isCorrect("Alex", "Sam"));
        System.out.println("D7 null: " + isCorrect(null, "Alex"));

        // D8
        System.out.println("D8 true: " + getsBonus(true, true));
        System.out.println("D8 true: " + getsBonus(false, false));
        System.out.println("D8 false: " + getsBonus(false, true));

        // D9: All four possible combinations.
        testDeMorgan(true, true);
        testDeMorgan(true, false);
        testDeMorgan(false, true);
        testDeMorgan(false, false);

        // D10
        System.out.println("D10: " + eventPage("Fortnite"));
        System.out.println("D10: " + eventPage("Minecraft"));
        System.out.println("D10: " + eventPage("Valorant"));
        System.out.println("D10: " + eventPage("Chess"));
        System.out.println("D10: " + eventPage(null));

        // Project calculations
        int[] points = {10, 0, 10, 5};
        System.out.println("Total points: " + totalPoints(points));
        System.out.println("Percent correct: " + percentCorrect(3, 4));
        System.out.println("Percent with no predictions: "
                + percentCorrect(0, 0));
    }
}
