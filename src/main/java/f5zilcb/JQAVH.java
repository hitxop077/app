package f5zilcb;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class JQAVH {
    public static final W7Cnq5 aXYSYCVY = new W7Cnq5("LibraryVersion", "");
    public static final JQAVH eLbhX59K = new JQAVH();
    public final ConcurrentHashMap eszJ2B0a = new ConcurrentHashMap();

    public static JQAVH eszJ2B0a() {
        return eLbhX59K;
    }

    public String aXYSYCVY(String str) throws Throwable {
        String str2;
        InputStream resourceAsStream;
        VVpVRy.oZ7qYn(str, "Please provide a valid libraryName");
        ConcurrentHashMap concurrentHashMap = this.eszJ2B0a;
        if (concurrentHashMap.containsKey(str)) {
            return (String) concurrentHashMap.get(str);
        }
        Properties properties = new Properties();
        InputStream inputStream = null;
        property = null;
        String property = null;
        inputStream = null;
        try {
            try {
                resourceAsStream = JQAVH.class.getResourceAsStream(String.format("/%s.properties", str));
                try {
                    if (resourceAsStream != null) {
                        properties.load(resourceAsStream);
                        property = properties.getProperty("version", null);
                        W7Cnq5 w7Cnq5 = aXYSYCVY;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 12 + String.valueOf(property).length());
                        sb2.append(str);
                        sb2.append(" version is ");
                        sb2.append(property);
                        w7Cnq5.osx7Pl0E("LibraryVersion", sb2.toString());
                    } else {
                        W7Cnq5 w7Cnq6 = aXYSYCVY;
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 43);
                        sb3.append("Failed to get app version for libraryName: ");
                        sb3.append(str);
                        w7Cnq6.dUI84("LibraryVersion", sb3.toString());
                    }
                } catch (IOException e10) {
                    e = e10;
                    str2 = property;
                    inputStream = resourceAsStream;
                    W7Cnq5 w7Cnq7 = aXYSYCVY;
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 43);
                    sb4.append("Failed to get app version for libraryName: ");
                    sb4.append(str);
                    w7Cnq7.zDWsfFRp("LibraryVersion", sb4.toString(), e);
                    resourceAsStream = inputStream;
                    property = str2;
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = resourceAsStream;
                    if (inputStream != null) {
                        an89d.Bv3FS.eszJ2B0a(inputStream);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e11) {
            e = e11;
            str2 = null;
        }
        if (resourceAsStream != null) {
            an89d.Bv3FS.eszJ2B0a(resourceAsStream);
        }
        if (property == null) {
            aXYSYCVY.aXYSYCVY("LibraryVersion", ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
            property = "UNKNOWN";
        }
        this.eszJ2B0a.put(str, property);
        return property;
    }
}
