public class PrintJob extends CafeService {
    private int pages;

    private static ServiceType determineColorType(boolean isColor) {
        if (isColor) {
            return ServiceType.PRINTING_COLOR;
        } else {
            return ServiceType.PRINTING_BW;
        }
    }

    public PrintJob(String id, String name, int pages, boolean isColor) {
        super(id, name, determineColorType(isColor));
        this.pages = pages;
    }

    @Override
    public double calculateCost() {
        double costPerPage;
        
        if (getType() == ServiceType.PRINTING_COLOR) {
            costPerPage = 0.50;
        } else {
            costPerPage = 0.10;
        }
        
        return pages * costPerPage;
    }

    @Override
    public String getSummary() {
        return "Printing: " + pages + " pages (" + getType() + ")";
    }
}