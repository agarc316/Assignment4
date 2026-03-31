public class ManagementCompany {

    public static final int MAX_PROPERTIES = 5;

    private String name;
    private String taxId;
    private Property[] properties;
    private int propertyCount;

    public ManagementCompany(String name, String taxId) {
        this.name = name;
        this.taxId = taxId;
        properties = new Property[MAX_PROPERTIES];
        propertyCount = 0;
    }

    public ManagementCompany(ManagementCompany otherCompany) {
        this.name = otherCompany.name;
        this.taxId = otherCompany.taxId;
        this.propertyCount = otherCompany.propertyCount;

        this.properties = new Property[MAX_PROPERTIES];

        for (int i = 0; i < propertyCount; i++) {
            this.properties[i] = new Property(otherCompany.properties[i]);
        }
    }

    public int addProperty(Property p) {
        if (propertyCount == MAX_PROPERTIES) {
            return -1;
        }

        properties[propertyCount] = new Property(p);
        int index = propertyCount;
        propertyCount++;
        return index;
    }

    public double totalRent() {
        double total = 0;

        for (int i = 0; i < propertyCount; i++) {
            total += properties[i].getRentAmount();
        }

        return total;
    }

    public int getPropertyCount() {
        return propertyCount;
    }

    public String getName() {
        return name;
    }

    public String getTaxId() {
        return taxId;
    }

    public Property getProperty(int index) {
        if (index >= 0 && index < propertyCount) {
            return properties[index];
        }
        return null;
    }

    public String toString() {
        String result = "Management Company: " + name + " (Tax ID: " + taxId + ")\n";
        result += "Properties:\n";

        for (int i = 0; i < propertyCount; i++) {
            result += i + ": " + properties[i].toString() + "\n";
        }

        result += "Total Rent: $" + String.format("%.2f", totalRent());

        return result;
    }
}