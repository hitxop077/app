package p086cn;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 {
    public final String aXYSYCVY;
    public final boolean eszJ2B0a;

    public RFQ3AA8(boolean z10, String str) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = str;
    }

    public final String aXYSYCVY() {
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
        return this.eszJ2B0a == rfq3aa8.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY);
    }

    public final boolean eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.eszJ2B0a) * 31;
        String str = this.aXYSYCVY;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "SmsBaseConditionState(canStart=" + this.eszJ2B0a + ", message=" + this.aXYSYCVY + ")";
    }

    public /* synthetic */ RFQ3AA8(boolean z10, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, (i10 & 2) != 0 ? null : str);
    }
}
