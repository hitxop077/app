package fe722t;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final boolean eszJ2B0a;
    public final String zDWsfFRp;

    public XbU7b(boolean z10, String str, String str2, String str3) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = str3;
    }

    public final boolean aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return this.eszJ2B0a == xbU7b.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, xbU7b.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, xbU7b.zDWsfFRp);
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return this.zDWsfFRp.hashCode() + ((this.eLbhX59K.hashCode() + ((this.aXYSYCVY.hashCode() + (Boolean.hashCode(this.eszJ2B0a) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "HandshakeResult(success=" + this.eszJ2B0a + ", status=" + this.aXYSYCVY + ", identityToken=" + this.eLbhX59K + ", timestamp=" + this.zDWsfFRp + ")";
    }
}
