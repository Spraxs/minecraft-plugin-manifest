package eu.rubixcube.manifest;

import java.util.LinkedHashMap;
import java.util.Map;

/** The resource pack the plugin serves itself over HTTP, as configured in the pom. */
public class ResourcePack {

    /** The port the plugin listens on for the pack. */
    private int port;
    /** The path of the pack under that port, e.g. /radiation.zip. */
    private String path;

    Map<String, Object> toMap() {
        if (port < 1 || port > 65535) throw new IllegalStateException("The resource pack has no port between 1 and 65535");
        if (path == null || !path.startsWith("/")) throw new IllegalStateException("The resource pack's path does not start with /");
        final Map<String, Object> map = new LinkedHashMap<>();
        map.put("port", port);
        map.put("path", path);
        return map;
    }
}
