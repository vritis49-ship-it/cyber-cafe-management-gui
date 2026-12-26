public class ScanningJob extends CafeService {
    private int pageCount;
    private final double COST_PER_SCAN = 0.20;

    public ScanningJob(String id, String name, int pageCount) {
        super(id, name, ServiceType.SCANNING);
        this.pageCount = pageCount;
    }

    @Override
    public double calculateCost() {
        return pageCount * COST_PER_SCAN;
    }

    @Override
    public String getSummary() {
        return "Scanning: " + pageCount + " documents";
    }
}