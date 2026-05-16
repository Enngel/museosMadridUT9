package tema9.museosMadrid.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.Map;

/**
 * Modelo que representa un Museo de Madrid.
 * Fuente: https://datos.madrid.es  — dataset "Museos"
 */
@Data
@Document(collection = "museos_madrid")
public class Museo {

    @Id
    private String id;

    @Field("id")
    private String idMadrid;

    private String title;       // Nombre del museo
    private String relation;    // URL ficha oficial

    // Subdocumento: { "street-address": "...", "postal-code": "28XXX" }
    private Map<String, Object> address;

    // Subdocumento: { "latitude": 40.xxx, "longitude": -3.xxx }
    private Map<String, Object> location;

    private Map<String, Object> organization;

    // ── Helpers para Thymeleaf ────────────────────────────────────────────

    public String getStreetAddress() {
        if (address == null) return "–";
        Object v = address.get("street-address");
        return v != null ? v.toString() : "–";
    }

    public String getPostalCode() {
        if (address == null) return "–";
        Object v = address.get("postal-code");
        return v != null ? v.toString() : "–";
    }

    public String getLatitude() {
        if (location == null) return null;
        Object v = location.get("latitude");
        return v != null ? v.toString() : null;
    }

    public String getLongitude() {
        if (location == null) return null;
        Object v = location.get("longitude");
        return v != null ? v.toString() : null;
    }

    public boolean hasCoordenadas() {
        return getLatitude() != null && getLongitude() != null;
    }

    public String getGoogleMapsUrl() {
        if (!hasCoordenadas()) return "#";
        return "https://www.google.com/maps?q=" + getLatitude() + "," + getLongitude();
    }
}
