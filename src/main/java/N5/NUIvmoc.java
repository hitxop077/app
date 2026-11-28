package N5;

import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class NUIvmoc {
    public final boolean aXYSYCVY;
    public final boolean eLbhX59K;
    public final boolean eszJ2B0a;

    public NUIvmoc(boolean z10, boolean z11, boolean z12) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = z12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NUIvmoc)) {
            return false;
        }
        NUIvmoc nUIvmoc = (NUIvmoc) obj;
        return this.eszJ2B0a == nUIvmoc.eszJ2B0a && this.aXYSYCVY == nUIvmoc.aXYSYCVY && this.eLbhX59K == nUIvmoc.eLbhX59K;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.eLbhX59K) + ((Boolean.hashCode(this.aXYSYCVY) + (Boolean.hashCode(this.eszJ2B0a) * 31)) * 31);
    }

    public final String toString() {
        return "NetworkConfig(checkPublicWifi=" + this.eszJ2B0a + ", checkProxy=" + this.aXYSYCVY + DxFIWmn.YCoyAPYuSYMEdJ + this.eLbhX59K + ")";
    }
}
