package p312k5;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst {

    @SerializedName("userId")
    private String aXYSYCVY;

    @SerializedName(PayUtility.DEVICE_NAME)
    private String dUI84;

    @SerializedName("deviceId")
    private String eLbhX59K;

    @SerializedName("clientId")
    private String eszJ2B0a;

    @SerializedName("osVersion")
    private String ivfTYNl;

    @SerializedName("events")
    private List<Object> oZ7qYn;

    @SerializedName("deviceManufacturer")
    private String osx7Pl0E;

    @SerializedName("osType")
    private String zDWsfFRp;

    public void aXYSYCVY(String str) {
        this.eLbhX59K = str;
    }

    public void dUI84(String str) {
        this.ivfTYNl = str;
    }

    public void eLbhX59K(String str) {
        this.osx7Pl0E = str;
    }

    public void eszJ2B0a(String str) {
        this.eszJ2B0a = str;
    }

    public void ivfTYNl(List list) {
        this.oZ7qYn = list;
    }

    public void oZ7qYn(String str) {
        this.aXYSYCVY = str;
    }

    public void osx7Pl0E(String str) {
        this.zDWsfFRp = str;
    }

    public String toString() {
        return this.oZ7qYn.toString();
    }

    public void zDWsfFRp(String str) {
        this.dUI84 = str;
    }
}
