package C1;

import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy {
    public final URL aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;

    public VVpVRy(String str, URL url, String str2) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = url;
        this.eLbhX59K = str2;
    }

    public static VVpVRy eszJ2B0a(String str, URL url, String str2) {
        H1.W7Cnq5.osx7Pl0E(str, "VendorKey is null or empty");
        H1.W7Cnq5.zDWsfFRp(url, "ResourceURL is null");
        H1.W7Cnq5.osx7Pl0E(str2, "VerificationParameters is null or empty");
        return new VVpVRy(str, url, str2);
    }

    public URL aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public JSONObject ivfTYNl() {
        JSONObject jSONObject = new JSONObject();
        H1.RFQ3AA8.rjljd6i(jSONObject, "vendorKey", this.eszJ2B0a);
        H1.RFQ3AA8.rjljd6i(jSONObject, "resourceUrl", this.aXYSYCVY.toString());
        H1.RFQ3AA8.rjljd6i(jSONObject, "verificationParameters", this.eLbhX59K);
        return jSONObject;
    }

    public String zDWsfFRp() {
        return this.eLbhX59K;
    }
}
