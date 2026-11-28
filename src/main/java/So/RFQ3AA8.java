package So;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 {
    public final Drawable aXYSYCVY;
    public final int eszJ2B0a;

    public RFQ3AA8(int i10, Drawable drawable) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = drawable;
    }

    public final int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return this.eszJ2B0a == rfq3aa8.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY);
    }

    public final Drawable eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.eszJ2B0a) * 31;
        Drawable drawable = this.aXYSYCVY;
        return iHashCode + (drawable == null ? 0 : drawable.hashCode());
    }

    public String toString() {
        return "IPONoNetworkModel(ipoNoNetworkString=" + this.eszJ2B0a + ", ipoNoNetworkImage=" + this.aXYSYCVY + ")";
    }
}
