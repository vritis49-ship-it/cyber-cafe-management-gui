public class ComputerSession extends CafeService {
    private int minutes;

    public ComputerSession(String id, String name, ServiceType type, int minutes) {
        super(id, name, type);
        this.minutes = minutes;
    }

    @Override
    public double calculateCost() {
        double hours = minutes / 60.0;
        double rate;
        
        // Strictly using if-else instead of ? :
        if (getType() == ServiceType.GAMING) {
            rate = 5.00;
        } else {
            rate = 3.00;
        }
        
        return hours * rate;
    }

    @Override
    public String getSummary() {
        return getType() + " (" + minutes + " mins)";
    }
}