package p254i8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PGzD6265 {
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    public PGzD6265(String networkType, String networkSubType) {
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        Intrinsics.checkNotNullParameter(networkSubType, "networkSubType");
        this.eszJ2B0a = networkType;
        this.aXYSYCVY = networkSubType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PGzD6265)) {
            return false;
        }
        PGzD6265 pGzD6265 = (PGzD6265) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, pGzD6265.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, pGzD6265.aXYSYCVY);
    }

    public final int hashCode() {
        return this.aXYSYCVY.hashCode() + (this.eszJ2B0a.hashCode() * 31);
    }

    public final String toString() {
        return "NetworkInfo(networkType=" + this.eszJ2B0a + ", networkSubType=" + this.aXYSYCVY + ")";
    }
}
