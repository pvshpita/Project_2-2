import java.util.LinkedHashMap;
import java.util.Map;

public class Coffee {
    private String name;
    private int basePrice;
    private boolean iced;
    private boolean sugar;
    private boolean takeaway;
    private Map<String, Integer> addOns;
    private String specialRequest;

    public Coffee(String name, int basePrice) {
        this.name = name;
        this.basePrice = basePrice;
        this.sugar = true;
        this.addOns = new LinkedHashMap<>();
        this.specialRequest = "";
    }

    public void setIced(boolean iced) { this.iced = iced; }
    public void setSugar(boolean sugar) { this.sugar = sugar; }
    public void setTakeaway(boolean takeaway) { this.takeaway = takeaway; }
    public void addAddOn(String name, int price) { addOns.put(name, price); }
    public void setSpecialRequest(String request) { this.specialRequest = request; }

    public int getTotalPrice() {
        int total = basePrice;
        if (iced) total += 30;
        if (takeaway) total += 20;
        for (int p : addOns.values()) total += p;
        if (!specialRequest.isBlank()) total += 20;
        return total;
    }

    public String getSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("Drink: ").append(name);
        sb.append("\nIced: ").append(iced ? "Yes" : "No");
        sb.append("\nSugar: ").append(sugar ? "Yes" : "No");
        sb.append("\nTakeaway: ").append(takeaway ? "Yes" : "No");
        sb.append("\nAdd-ons: ");
        sb.append(addOns.isEmpty() ? "None" : String.join(", ", addOns.keySet()));
        sb.append("\nSpecial Request: ");
        sb.append(specialRequest.isBlank() ? "None" : specialRequest);
        sb.append("\n\nTotal Price: ").append(getTotalPrice());
        return sb.toString();
    }
}