public class CafeController {
    private final CafeManager model;

    public CafeController(CafeManager model) {
        this.model = model;
    }

    public void addComputerSession(String id, String name, String typeInput, String minutesStr) {
        int mins = convertStringToInt(minutesStr);
        if (typeInput.equals("GAMING")) {
            model.addService(new ComputerSession(id, name, ServiceType.GAMING, mins));
        } else {
            model.addService(new ComputerSession(id, name, ServiceType.BROWSING, mins));
        }
    }

    public void addScanningJob(String id, String name, String scansStr) {
        int scans = convertStringToInt(scansStr);
        model.addService(new ScanningJob(id, name, scans));
    }

    //Print Job logic ---
    public void addPrintJob(String id, String name, String pagesStr, boolean isColor) {
        int pages = convertStringToInt(pagesStr);
        model.addService(new PrintJob(id, name, pages, isColor));
    }

    //Food Order logic
    public void addFoodOrder(String id, String name, String foodItem, String priceStr) {
        double price;
        try {
            price = Double.parseDouble(priceStr.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid price for the food!");
        }
        model.addService(new FoodOrder(id, name, foodItem, price));
    }

    public void checkoutService(String id) {
        model.removeService(id);
    }

    private int convertStringToInt(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid number!");
        }
    }
}