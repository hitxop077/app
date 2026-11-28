package Wi;

import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public final byte[] eLbhX59K;
    public final Integer eszJ2B0a;
    public final Map zDWsfFRp;

    public AAnYcst(Integer num, String str, byte[] bArr, Map map) {
        this.eszJ2B0a = num;
        this.aXYSYCVY = str;
        this.eLbhX59K = bArr;
        this.zDWsfFRp = map;
    }

    public final Map aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final Integer eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final byte[] eszJ2B0a() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "HttpResponse{statusCode=" + this.eszJ2B0a + ", statusMessage='" + this.aXYSYCVY + "', headers=" + this.zDWsfFRp + "}";
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
