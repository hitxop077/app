package p727y;

import I.MY3jR;
import K.LNd998w;
import org.json.JSONObject;
import p756z.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class HicDZW {
    public static final MY3jR eszJ2B0a = new LNd998w().zPJpxWz(MY3jR.eszJ2B0a).rjljd6i();

    public static HicDZW aXYSYCVY(String str, String str2, String str3, String str4, long j10) {
        return new AAnYcst(str, str2, rjljd6i(str3), str4, j10);
    }

    public static HicDZW eszJ2B0a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        return aXYSYCVY(jSONObject.getString("rolloutId"), jSONObject.getString("parameterKey"), jSONObject.getString("parameterValue"), jSONObject.getString("variantId"), jSONObject.getLong("templateVersion"));
    }

    public static String rjljd6i(String str) {
        return str.length() > 256 ? str.substring(0, 256) : str;
    }

    public abstract String dUI84();

    public abstract String eLbhX59K();

    public abstract String ivfTYNl();

    public ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd oZ7qYn() {
        return ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.eszJ2B0a().zDWsfFRp(ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst.eszJ2B0a().eLbhX59K(dUI84()).aXYSYCVY(ivfTYNl()).eszJ2B0a()).aXYSYCVY(eLbhX59K()).eLbhX59K(zDWsfFRp()).ivfTYNl(osx7Pl0E()).eszJ2B0a();
    }

    public abstract long osx7Pl0E();

    public abstract String zDWsfFRp();
}
