public abstract class CafeService implements IBillable, Comparable<CafeService> {
    private String serviceID;
    private String customerName;
    private ServiceType type;

    public CafeService(String serviceID, String customerName, ServiceType type) {
        this.serviceID = serviceID;
        this.customerName = customerName;
        this.type = type;
    }

    public String getServiceID() { return serviceID; }
    public String getCustomerName() { return customerName; }
    public ServiceType getType() { return type; }

    public abstract String getSummary();

    @Override
    public int compareTo(CafeService other) {
        if (this.calculateCost() > other.calculateCost()) return 1;
        if (this.calculateCost() < other.calculateCost()) return -1;
        return 0;
    }

    @Override
    public String toString() {
        return serviceID + " | " + type + " | " + customerName + " | $" + calculateCost();
    }
}