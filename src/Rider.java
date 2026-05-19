import java.time.LocalDateTime;
import java.util.UUID;

/**
 * @author admin
 **/
class Rider {
    private static int id=1;
    String riderId;
    String name;
    String phone;
    String email;

    public Rider(String name, String phone, String email) {
        this.riderId = "RR" + id++;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }
}
