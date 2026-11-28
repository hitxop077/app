package hz7t3r41;

import coil3.NUIvmoc;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 {
    public final coil3.compose.RFQ3AA8 aXYSYCVY;
    public final NUIvmoc eLbhX59K;
    public final Object eszJ2B0a;

    public RFQ3AA8(Object obj, coil3.compose.RFQ3AA8 rfq3aa8, NUIvmoc nUIvmoc) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = rfq3aa8;
        this.eLbhX59K = nUIvmoc;
    }

    public final Object aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final coil3.compose.RFQ3AA8 eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && this.aXYSYCVY.aXYSYCVY(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K);
    }

    public final NUIvmoc eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((this.aXYSYCVY.hashCode() * 31) + this.aXYSYCVY.eLbhX59K(this.eszJ2B0a)) * 31) + this.eLbhX59K.hashCode();
    }
}
