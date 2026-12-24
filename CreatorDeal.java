/**
 * Model representing a single creator sponsorship deal in CreatorFlow.
 */
public class CreatorDeal {
    public final String id;
    public final String creator;
    public final String handle;
    public final String brand;
    public final String tag;
    public final double valueUsd;
    public final String urgency; // critical, high, medium, low
    public String stage;         // Lead, Negotiation, Contract, Live, Paid
    public final String deliverable;
    public int priorityScore;

    public CreatorDeal(
        String id, String creator, String handle, String brand,
        String tag, double valueUsd, String urgency, String stage, String deliverable
    ) {
        this.id = id;
        this.creator = creator;
        this.handle = handle;
        this.brand = brand;
        this.tag = tag;
        this.valueUsd = valueUsd;
        this.urgency = urgency;
        this.stage = stage;
        this.deliverable = deliverable;
        this.priorityScore = computePriorityScore();
    }

    public int computePriorityScore() {
        if ("Paid".equals(stage)) return 0;
        double valueScore = valueUsd / 1000.0;
        double urgencyFactor = switch (urgency) {
            case "critical" -> 2.0;
            case "high" -> 1.5;
            case "medium" -> 1.2;
            default -> 1.0;
        };
        double stageMultiplier = switch (stage) {
            case "Lead" -> 1.0;
            case "Negotiation" -> 1.25;
            case "Contract" -> 1.5;
            case "Live" -> 1.75;
            default -> 0.0;
        };
        return (int) Math.round(valueScore * urgencyFactor * stageMultiplier * 10);
    }
}
