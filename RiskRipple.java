import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RiskRipple {

    static Scanner scanner = new Scanner(System.in);
    static List<BusinessEvent> events = new ArrayList<>();

    public static void main(String[] args) {

        printHeader();

        while (true) {

            printMenu();

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    addEvent();
                    break;

                case "2":
                    viewEvents();
                    break;

                case "3":
                    analyzeRisk();
                    break;

                case "4":
                    clearEvents();
                    break;

                case "5":
                    System.out.println("\nRiskRipple closed.");
                    return;

                default:
                    System.out.println("\nInvalid option. Please choose 1-5.");
            }
        }
    }

    static void printHeader() {

        System.out.println();
        System.out.println("=================================================");
        System.out.println("                  RISKRIPPLE");
        System.out.println("          AI BUSINESS RISK MONITOR");
        System.out.println("=================================================");
        System.out.println("Detect small warning signals before they");
        System.out.println("develop into larger business risks.");
        System.out.println("=================================================");
    }

    static void printMenu() {

        System.out.println();
        System.out.println("---------------- MAIN MENU ----------------");
        System.out.println("1. Add Business Event");
        System.out.println("2. View Business Events");
        System.out.println("3. Analyze Risk");
        System.out.println("4. Clear Events");
        System.out.println("5. Exit");
        System.out.println("-------------------------------------------");

        System.out.print("Enter choice: ");
    }

    static void addEvent() {

        System.out.println();
        System.out.println("------------- ADD EVENT -------------");

        System.out.print("Enter event description: ");
        String description = scanner.nextLine();

        if (description.trim().isEmpty()) {
            System.out.println("Event description cannot be empty.");
            return;
        }

        System.out.println();
        System.out.println("Choose risk category:");

        System.out.println("1. Supplier");
        System.out.println("2. Inventory");
        System.out.println("3. Customer");
        System.out.println("4. Finance");
        System.out.println("5. Operations");
        System.out.println("6. Delivery");
        System.out.println("7. Other");

        System.out.print("Category: ");
        String categoryChoice = scanner.nextLine();

        String category = getCategory(categoryChoice);

        System.out.print("Severity (1-10): ");

        int severity;

        try {
            severity = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a number from 1 to 10.");
            return;
        }

        if (severity < 1 || severity > 10) {
            System.out.println("Severity must be between 1 and 10.");
            return;
        }

        BusinessEvent event =
                new BusinessEvent(description, category, severity);

        events.add(event);

        System.out.println();
        System.out.println("Event successfully added.");
    }

    static String getCategory(String choice) {

        switch (choice) {

            case "1":
                return "Supplier";

            case "2":
                return "Inventory";

            case "3":
                return "Customer";

            case "4":
                return "Finance";

            case "5":
                return "Operations";

            case "6":
                return "Delivery";

            default:
                return "Other";
        }
    }

    static void viewEvents() {

        System.out.println();
        System.out.println("------------- BUSINESS EVENTS -------------");

        if (events.isEmpty()) {
            System.out.println("No business events recorded.");
            return;
        }

        for (int i = 0; i < events.size(); i++) {

            BusinessEvent event = events.get(i);

            System.out.println();
            System.out.println("Event #" + (i + 1));
            System.out.println("Description : " + event.description);
            System.out.println("Category    : " + event.category);
            System.out.println("Severity    : " + event.severity + "/10");
        }

        System.out.println();
        System.out.println("-------------------------------------------");
    }

    static void analyzeRisk() {

        System.out.println();
        System.out.println("=================================================");
        System.out.println("                 RISK ANALYSIS");
        System.out.println("=================================================");

        if (events.isEmpty()) {
            System.out.println("No events available.");
            System.out.println("Add some business events first.");
            return;
        }

        int totalSeverity = 0;

        for (BusinessEvent event : events) {
            totalSeverity += event.severity;
        }

        double averageSeverity =
                (double) totalSeverity / events.size();

        int riskScore =
                calculateRiskScore(averageSeverity);

        String riskLevel =
                getRiskLevel(riskScore);

        System.out.println();
        System.out.println("Events analyzed : " + events.size());

        System.out.printf(
                "Average severity: %.2f/10%n",
                averageSeverity
        );

        System.out.println();
        System.out.println("RISK SCORE : " + riskScore + "/100");
        System.out.println("RISK LEVEL : " + riskLevel);

        System.out.println();

        showRiskAlert(riskLevel);
        analyzeCategories();
        showRipple();
        showRecommendation(riskLevel);

        System.out.println();
        System.out.println("=================================================");
    }

    static int calculateRiskScore(double averageSeverity) {

        int score = (int) (averageSeverity * 10);

        if (events.size() >= 3) {
            score += 10;
        }

        if (events.size() >= 5) {
            score += 10;
        }

        if (events.size() >= 8) {
            score += 10;
        }

        if (score > 100) {
            score = 100;
        }

        return score;
    }

    static String getRiskLevel(int score) {

        if (score >= 75) {
            return "HIGH";
        }

        if (score >= 45) {
            return "MEDIUM";
        }

        return "LOW";
    }

    static void showRiskAlert(String riskLevel) {

        if (riskLevel.equals("HIGH")) {
            System.out.println("ALERT: HIGH BUSINESS RISK DETECTED");
        } else if (riskLevel.equals("MEDIUM")) {
            System.out.println("ALERT: RISK REQUIRES MONITORING");
        } else {
            System.out.println("No immediate high-level risk detected.");
        }
    }

    static void analyzeCategories() {

        System.out.println();
        System.out.println("------------- SIGNAL ANALYSIS -------------");

        int supplier = 0;
        int inventory = 0;
        int customer = 0;
        int finance = 0;
        int operations = 0;
        int delivery = 0;

        for (BusinessEvent event : events) {

            switch (event.category) {

                case "Supplier":
                    supplier++;
                    break;

                case "Inventory":
                    inventory++;
                    break;

                case "Customer":
                    customer++;
                    break;

                case "Finance":
                    finance++;
                    break;

                case "Operations":
                    operations++;
                    break;

                case "Delivery":
                    delivery++;
                    break;
            }
        }

        if (supplier > 0) {
            System.out.println("Supplier signals detected: " + supplier);
        }

        if (inventory > 0) {
            System.out.println("Inventory signals detected: " + inventory);
        }

        if (customer > 0) {
            System.out.println("Customer signals detected: " + customer);
        }

        if (finance > 0) {
            System.out.println("Finance signals detected: " + finance);
        }

        if (operations > 0) {
            System.out.println("Operations signals detected: " + operations);
        }

        if (delivery > 0) {
            System.out.println("Delivery signals detected: " + delivery);
        }

        if (supplier > 0 && inventory > 0) {

            System.out.println();
            System.out.println("CONNECTION DETECTED:");
            System.out.println("Supplier problems + Inventory problems");
            System.out.println("may create a supply shortage.");
        }

        if (inventory > 0 && delivery > 0) {

            System.out.println();
            System.out.println("CONNECTION DETECTED:");
            System.out.println("Inventory problems + Delivery problems");
            System.out.println("may create order fulfillment risk.");
        }

        if (customer > 0 && delivery > 0) {

            System.out.println();
            System.out.println("CONNECTION DETECTED:");
            System.out.println("Customer complaints + Delivery problems");
            System.out.println("may indicate customer retention risk.");
        }

        if (finance > 0 && operations > 0) {

            System.out.println();
            System.out.println("CONNECTION DETECTED:");
            System.out.println("Financial pressure + Operational problems");
            System.out.println("may increase business cost risk.");
        }
    }

    static void showRipple() {

        System.out.println();
        System.out.println("------------- POSSIBLE RISK RIPPLE -------------");

        boolean supplier = containsCategory("Supplier");
        boolean inventory = containsCategory("Inventory");
        boolean delivery = containsCategory("Delivery");
        boolean customer = containsCategory("Customer");
        boolean finance = containsCategory("Finance");

        if (supplier && inventory && delivery) {

            System.out.println();
            System.out.println("Supplier Issue");
            System.out.println("      ↓");
            System.out.println("Inventory Pressure");
            System.out.println("      ↓");
            System.out.println("Delivery Disruption");
            System.out.println("      ↓");
            System.out.println("Customer Impact");

        } else if (supplier && inventory) {

            System.out.println();
            System.out.println("Supplier Issue");
            System.out.println("      ↓");
            System.out.println("Inventory Pressure");
            System.out.println("      ↓");
            System.out.println("Potential Production Impact");

        } else if (inventory && delivery) {

            System.out.println();
            System.out.println("Low Inventory");
            System.out.println("      ↓");
            System.out.println("Delivery Pressure");
            System.out.println("      ↓");
            System.out.println("Possible Customer Impact");

        } else if (customer && delivery) {

            System.out.println();
            System.out.println("Delivery Problems");
            System.out.println("      ↓");
            System.out.println("Customer Complaints");
            System.out.println("      ↓");
            System.out.println("Customer Retention Risk");

        } else if (finance && containsCategory("Operations")) {

            System.out.println();
            System.out.println("Operational Problem");
            System.out.println("      ↓");
            System.out.println("Increasing Costs");
            System.out.println("      ↓");
            System.out.println("Financial Pressure");

        } else if (events.size() >= 3) {

            System.out.println();
            System.out.println("Multiple warning signals detected.");
            System.out.println(
                    "Further data is required to establish a reliable ripple."
            );

        } else {

            System.out.println();
            System.out.println(
                    "No strong ripple relationship detected yet."
            );
        }
    }

    static boolean containsCategory(String category) {

        for (BusinessEvent event : events) {

            if (event.category.equals(category)) {
                return true;
            }
        }

        return false;
    }

    static void showRecommendation(String riskLevel) {

        System.out.println();
        System.out.println("------------- RECOMMENDATION -------------");

        if (riskLevel.equals("HIGH")) {

            System.out.println("Immediate review recommended.");
            System.out.println(
                    "Investigate the highest-severity signals first."
            );
            System.out.println(
                    "Consider preventive action before the risk expands."
            );

        } else if (riskLevel.equals("MEDIUM")) {

            System.out.println(
                    "Continue monitoring the detected signals."
            );
            System.out.println(
                    "Look for repeated events or increasing severity."
            );

        } else {

            System.out.println(
                    "Continue normal monitoring."
            );
            System.out.println(
                    "No immediate intervention is recommended."
            );
        }
    }

    static void clearEvents() {

        events.clear();

        System.out.println();
        System.out.println("All business events have been cleared.");
    }

    static class BusinessEvent {

        String description;
        String category;
        int severity;

        BusinessEvent(
                String description,
                String category,
                int severity) {

            this.description = description;
            this.category = category;
            this.severity = severity;
        }
    }
}