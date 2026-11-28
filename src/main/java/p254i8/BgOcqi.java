package p254i8;

import android.os.Build;
import com.google.gson.annotations.SerializedName;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class BgOcqi {

    @SerializedName("name")
    private String aXYSYCVY;

    @SerializedName("networktype")
    private String dUI84;

    @SerializedName("imei")
    private String eLbhX59K;

    @SerializedName(SFMiYa.KEY_MANUFACTURER)
    private String eszJ2B0a;

    @SerializedName("id")
    private String ivfTYNl;

    @SerializedName("osversion")
    private String osx7Pl0E;

    @SerializedName("ostype")
    private String zDWsfFRp;

    public final void aXYSYCVY(String str) {
        this.ivfTYNl = str;
    }

    public final String dUI84() {
        return this.zDWsfFRp;
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final String ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final void oZ7qYn() {
        this.eLbhX59K = null;
    }

    public final void osx7Pl0E(String str) {
        this.osx7Pl0E = str;
    }

    public final void rjljd6i() {
        this.aXYSYCVY = Build.MODEL;
    }

    public final void zDWsfFRp(String str) {
        this.eszJ2B0a = str;
    }

    public final void zPJpxWz() {
        this.zDWsfFRp = "android";
    }
}
