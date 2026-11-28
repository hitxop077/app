package p669w;

import java.io.File;
import p756z.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst extends AliKj1I {
    public final String aXYSYCVY;
    public final File eLbhX59K;
    public final ZKBAd eszJ2B0a;

    public AAnYcst(ZKBAd zKBAd, String str, File file) {
        if (zKBAd == null) {
            throw new NullPointerException("Null report");
        }
        this.eszJ2B0a = zKBAd;
        if (str == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.aXYSYCVY = str;
        if (file == null) {
            throw new NullPointerException("Null reportFile");
        }
        this.eLbhX59K = file;
    }

    @Override // p669w.AliKj1I
    public ZKBAd aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // p669w.AliKj1I
    public File eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AliKj1I) {
            AliKj1I aliKj1I = (AliKj1I) obj;
            if (this.eszJ2B0a.equals(aliKj1I.aXYSYCVY()) && this.aXYSYCVY.equals(aliKj1I.zDWsfFRp()) && this.eLbhX59K.equals(aliKj1I.eLbhX59K())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.eszJ2B0a + ", sessionId=" + this.aXYSYCVY + ", reportFile=" + this.eLbhX59K + "}";
    }

    @Override // p669w.AliKj1I
    public String zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
