/**
 * A simple Rule-Based / Logistic-Regression-Style Machine Learning Scoring Model.
 * 
 * In this implementation, we calculate a Profitability Score using weighted features.
 * Features:
 * - Expected Revenue: Higher revenue heavily increases the score.
 * - Deadline Urgency: Tighter deadlines (closer to Monday) slightly increase the score
 *   to differentiate between projects with identical or similar revenues.
 */
public class MLScoringModel {
    
    // Feature Weights
    // Revenue is the most critical factor for profitability.
    private static final double REVENUE_WEIGHT = 0.8;
    // Urgency acts as a secondary priority feature.
    private static final double URGENCY_WEIGHT = 0.2;

    public double predictProfitabilityScore(Project project) {
        double revenue = project.getExpectedRevenue();
        int deadline = project.getDeadline(); // 1 = Monday, 5 = Friday
        
        // Convert deadline to an urgency factor:
        // A deadline of 1 yields an urgency of 5 (highest).
        // A deadline of 5 yields an urgency of 1 (lowest).
        double urgencyFactor = 6.0 - deadline;
        
        // To prevent revenue from completely overpowering urgency if revenues are huge,
        // we scale the urgency factor up by a reasonable constant multiplier (e.g., 1000).
        // In a real logistical regression model, this would be the learned coefficient.
        double score = (revenue * REVENUE_WEIGHT) + (urgencyFactor * 1000 * URGENCY_WEIGHT);
        
        return score;
    }
}
