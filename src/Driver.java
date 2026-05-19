import java.time.LocalDateTime;
import java.util.UUID;

/**
 * @author admin
 **/
class Driver {
    private static int id=1;
    String driverId;
    String name;
    String phone;
    String vehicleNumber;
    String vehicleType;
    String status;
    double currentLat;
    double currentLng;
    double totalEarnings;
    String cityId;
    LocalDateTime createdAt;

    public Driver(String name, String phone, String vehicleNumber, String vehicleType, String cityId) {
        this.driverId = "DD" + id++;
        this.name = name;
        this.phone = phone;
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.status = "AVAILABLE";
        this.currentLat = 0.0;
        this.currentLng = 0.0;
        this.totalEarnings = 0.0;
        this.cityId = cityId;
        this.createdAt = LocalDateTime.now();
    }
}
