package h7sblt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class GU39Hcg {
    public final float aXYSYCVY;
    public final float eLbhX59K;
    public final String eszJ2B0a;

    public GU39Hcg(String str, float f10, float f11) {
        this.eszJ2B0a = str;
        this.eLbhX59K = f11;
        this.aXYSYCVY = f10;
    }

    public boolean eszJ2B0a(String str) {
        if (this.eszJ2B0a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.eszJ2B0a.endsWith("\r")) {
            String str2 = this.eszJ2B0a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
