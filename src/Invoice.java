import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private String title;
    private String customerAddress;
    private List<LineItem> items;

    public Invoice() {
        this.title = "INVOICE";
        this.customerAddress = "";
        this.items = new ArrayList<>();
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }

    public void addItem(LineItem item) {
        items.add(item);
    }

    public double getTotal() {
        double sum = 0.0;
        for (LineItem li : items) {
            sum += li.getLineTotal();
        }
        return sum;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(title).append("\n");
        sb.append("------------------------------\n");
        sb.append("Customer Address:\n");
        sb.append(customerAddress).append("\n");
        sb.append("------------------------------\n");
        sb.append(String.format("%-20s %-6s %8s\n", "Product", "Qty", "Line Total"));
        sb.append("------------------------------\n");
        for (LineItem li : items) {
            sb.append(String.format("%-20s %4d %12s\n",
                    li.getProduct().getName(),
                    li.getQuantity(),
                    String.format("$%.2f", li.getLineTotal())));
        }
        sb.append("------------------------------\n");
        sb.append(String.format("TOTAL AMOUNT DUE: %s\n", String.format("$%.2f", getTotal())));
        return sb.toString();
    }
}