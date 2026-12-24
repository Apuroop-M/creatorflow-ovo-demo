import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * HashMap index providing O(1) average lookup by Deal ID and stage counts.
 */
public class DealMapIndex {
    private final Map<String, CreatorDeal> byId = new HashMap<>();
    private final Map<String, Integer> stageCounts = new HashMap<>();

    public void rebuild(List<CreatorDeal> deals) {
        byId.clear();
        stageCounts.clear();
        for (CreatorDeal deal : deals) {
            byId.put(deal.id.toUpperCase(), deal);
            stageCounts.merge(deal.stage, 1, Integer::sum);
        }
    }

    public CreatorDeal get(String dealId) {
        if (dealId == null) return null;
        return byId.get(dealId.toUpperCase().trim());
    }

    public int countByStage(String stage) {
        return stageCounts.getOrDefault(stage, 0);
    }

    public int size() {
        return byId.size();
    }
}
