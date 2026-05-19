import java.util.*;
import java.time.LocalDateTime;

public class Main {
    static Map<String, Rider> riders = new HashMap<>();
    static Map<String, Driver> drivers = new HashMap<>();
    static Map<String, Ride> rides = new HashMap<>();
    static Map<String, City> cities = new HashMap<>();

    public static double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        return Math.round(Math.sqrt(Math.pow(lat1 - lat2, 2) + Math.pow(lon1 - lon2, 2)) * 111 * 100.0) / 100.0;
    }

    public static double calculateFare(double distance, double surge) {
        return Math.round((30 + distance * 12 * surge) * 100.0) / 100.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Ride Booking System Started ===\n");

        while (true) {
            System.out.println("\nRIDE BOOKING & SURGE PRICING SYSTEM");
            System.out.println("\n1.  Register Rider");
            System.out.println("2.  Register Driver");
            System.out.println("3.  Add New City");
            System.out.println("4.  Request Ride");
            System.out.println("5.  Complete Ride");
            System.out.println("6.  Update Driver Status & Location");
            System.out.println("7.  Show All Riders");
            System.out.println("8.  Show All Drivers");
            System.out.println("9.  Show Active Rides");
            System.out.println("10. Top Earning Drivers & Avg Surge");
            System.out.println("0.  Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter Rider Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    Rider rider = new Rider(name, phone, email);
                    riders.put(rider.riderId, rider);
                    System.out.println("Rider Registered Successfully! ID: " + rider.riderId);
                    break;

                case 2:
                    System.out.print("Enter Driver Name: ");
                    String dname = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String dphone = sc.nextLine();
                    System.out.print("Enter Vehicle Number: ");
                    String vno = sc.nextLine();
                    System.out.print("Enter Vehicle Type: ");
                    String vtype = sc.nextLine();
                    System.out.print("Enter City ID: ");
                    String cityId = sc.nextLine();

                    if (!cities.containsKey(cityId)) {
                        System.out.println("City not found!");
                        break;
                    }

                    Driver driver = new Driver(dname, dphone, vno, vtype, cityId);
                    drivers.put(driver.driverId, driver);
                    cities.get(cityId).availableDrivers++;
                    System.out.println("Driver Registered! ID: " + driver.driverId);
                    break;

                case 3:
                    System.out.print("Enter City Name: ");
                    String cityName = sc.nextLine();
                    City city = new City(cityName);
                    cities.put(city.cityId, city);
                    System.out.println("City Added! City ID: " + city.cityId);
                    break;

                case 4:
                    System.out.print("Enter Rider ID: ");
                    String riderId = sc.nextLine();
                    if (!riders.containsKey(riderId)) {
                        System.out.println("Rider not found!");
                        break;
                    }

                    System.out.print("Enter City ID: ");
                    String rideCityId = sc.nextLine();
                    if (!cities.containsKey(rideCityId)) {
                        System.out.println("City not found!");
                        break;
                    }

                    System.out.print("Pickup Latitude : ");
                    double pLat = sc.nextDouble();
                    System.out.print("Pickup Longitude: ");
                    double pLng = sc.nextDouble();
                    System.out.print("Dropoff Latitude : ");
                    double dLat = sc.nextDouble();
                    System.out.print("Dropoff Longitude: ");
                    double dLng = sc.nextDouble();
                    sc.nextLine();

                    Ride ride = new Ride();
                    ride.rideId = "RID" + UUID.randomUUID().toString().substring(0, 6);
                    ride.riderId = riderId;
                    ride.cityId = rideCityId;
                    ride.pickupLat = pLat; ride.pickupLng = pLng;
                    ride.dropoffLat = dLat; ride.dropoffLng = dLng;
                    ride.status = "REQUESTED";
                    ride.requestedAt = LocalDateTime.now();
                    ride.distanceKm = calculateDistance(pLat, pLng, dLat, dLng);


                    City currentCity = cities.get(rideCityId);
                    ride.surgeMultiplier = (currentCity.activeRides > currentCity.availableDrivers * 0.7) ? 1.8 : 1.0;
                    ride.finalFare = calculateFare(ride.distanceKm, ride.surgeMultiplier);

                    rides.put(ride.rideId, ride);
                    currentCity.activeRides++;

                    System.out.println("\nRide Requested! ID: " + ride.rideId);
                    System.out.printf("Distance: %.2f km | Surge: %.1fx | Estimated Fare: ₹%.2f\n",
                            ride.distanceKm, ride.surgeMultiplier, ride.finalFare);

                    for (Driver d : drivers.values()) {
                        if (d.cityId.equals(rideCityId) && d.status.equals("AVAILABLE")) {
                            ride.driverId = d.driverId;
                            ride.status = "ACCEPTED";
                            d.status = "BUSY";
                            System.out.println("Driver Assigned: " + d.name + " (" + d.driverId + ")");
                            break;
                        }
                    }
                    break;

                case 5:
                    System.out.print("Enter Ride ID to Complete: ");
                    String rideId = sc.nextLine();
                    Ride r = rides.get(rideId);
                    if (r != null && !r.status.equals("COMPLETED")) {
                        r.status = "COMPLETED";
                        r.completedAt = LocalDateTime.now();
                        if (r.driverId != null) {
                            Driver dr = drivers.get(r.driverId);
                            dr.status = "AVAILABLE";
                            dr.totalEarnings += r.finalFare;
                        }
                        cities.get(r.cityId).activeRides--;
                        System.out.println("Ride Completed Successfully! Final Fare: ₹" + r.finalFare);
                    } else {
                        System.out.println("Ride not found or already completed.");
                    }
                    break;

                case 6:
                    System.out.print("Enter Driver ID: ");
                    String did = sc.nextLine();
                    Driver drv = drivers.get(did);
                    if (drv != null) {
                        System.out.print("Enter Status (AVAILABLE/BUSY/OFFLINE): ");
                        drv.status = sc.nextLine().toUpperCase();
                        System.out.print("Enter Current Latitude : ");
                        drv.currentLat = sc.nextDouble();
                        System.out.print("Enter Current Longitude: ");
                        drv.currentLng = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("Driver information updated.");
                    } else {
                        System.out.println("Driver not found!");
                    }
                    break;

                case 7:
                    System.out.println("\n--- All Riders ---");
                    riders.forEach((id, rd) ->
                            System.out.println(id + " | " + rd.name + " | " + rd.phone + " | " + rd.email));
                    break;

                case 8:
                    System.out.println("\n--- All Drivers ---");
                    drivers.forEach((id, d) -> System.out.printf("%s | %s | %s | %s | %s | Earnings: ₹%.2f\n",
                            id, d.name, d.vehicleNumber, d.status, d.cityId, d.totalEarnings));
                    break;

                case 9:
                    System.out.println("\n--- Active Rides ---");
                    rides.values().stream()
                            .filter(ri -> !ri.status.equals("COMPLETED"))
                            .forEach(ri -> System.out.println(ri.rideId + " | Rider: " + ri.riderId +
                                    " | Status: " + ri.status + " | Surge: " + ri.surgeMultiplier + "x"));
                    break;

                case 10:
                    System.out.println("\nTOP EARNING DRIVERS");
                    drivers.values().stream()
                            .sorted((a, b) -> Double.compare(b.totalEarnings, a.totalEarnings))
                            .limit(5)
                            .forEach(d -> System.out.printf("%s | %s | ₹%.2f\n", d.driverId, d.name, d.totalEarnings));

                    System.out.println("\nAVERAGE SURGE PER CITY");
                    for (City c : cities.values()) {
                        double avgSurge = rides.values().stream()
                                .filter(ri -> ri.cityId.equals(c.cityId) && "COMPLETED".equals(ri.status))
                                .mapToDouble(ri -> ri.surgeMultiplier)
                                .average().orElse(0.0);
                        System.out.printf("City: %s | Avg Surge: %.2fx | Active Rides: %d\n",
                                c.name, avgSurge, c.activeRides);
                    }
                    break;

                case 0:
                    System.out.println("Thank you! Goodbye");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}