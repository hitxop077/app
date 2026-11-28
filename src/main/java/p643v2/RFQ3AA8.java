package p643v2;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 {
    public final boolean aXYSYCVY;
    public final boolean eszJ2B0a;

    public RFQ3AA8(boolean z10, boolean z11) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
    }

    public final boolean aXYSYCVY() {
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
        return this.eszJ2B0a == rfq3aa8.eszJ2B0a && this.aXYSYCVY == rfq3aa8.aXYSYCVY;
    }

    public final boolean eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "PayButtonExtraInfo(isOnBoardingVisibleDuringClick=" + this.eszJ2B0a + ", isShellUIVisible=" + this.aXYSYCVY + ")";
    }

    public /* synthetic */ RFQ3AA8(boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11);
    }
}
