package fe722t;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class PxxW8Q1 {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;

    public PxxW8Q1(String str, String str2, String str3) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
    }

    public final String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PxxW8Q1)) {
            return false;
        }
        PxxW8Q1 pxxW8Q1 = (PxxW8Q1) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, pxxW8Q1.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, pxxW8Q1.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, pxxW8Q1.eLbhX59K);
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return this.eLbhX59K.hashCode() + ((this.aXYSYCVY.hashCode() + (this.eszJ2B0a.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "VerifySignResult(signedHash=" + this.eszJ2B0a + ", hmac=" + this.aXYSYCVY + ", identityToken=" + this.eLbhX59K + ")";
    }
}
