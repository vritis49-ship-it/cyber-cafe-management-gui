import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class CafeManager {
    
    private final ObservableList<CafeService> services;

    public CafeManager() {
        this.services = FXCollections.observableArrayList();
    }

    public ObservableList<CafeService> getServices() {
        return services;
    }

    public void addService(CafeService s) {
        if (findService(s.getServiceID()) == null) {
            services.add(s);
        } else {
            throw new IllegalArgumentException("Error: ID already exists!");
        }
    }

    public CafeService findService(String id) {
        for (CafeService s : services) {
            if (s.getServiceID().trim().equalsIgnoreCase(id.trim())) {
                return s;
            }
        }
        return null;
    }

    public void removeService(String id) {
        CafeService s = findService(id);
        if (s != null) {
            services.remove(s);
        } else {
            throw new IllegalArgumentException("Service ID not found.");
        }
    }
}