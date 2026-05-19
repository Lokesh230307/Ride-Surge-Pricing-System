import java.time.LocalDateTime;

/**
 * @author admin
 **/
class Ride {
    String rideId;
    String riderId;
    String driverId;
    String cityId;
    double pickupLat, pickupLng;
    double dropoffLat, dropoffLng;
    String status;
    LocalDateTime requestedAt;
    LocalDateTime completedAt;
    double distanceKm;
    double baseFare;
    double surgeMultiplier;
    double finalFare;
}
