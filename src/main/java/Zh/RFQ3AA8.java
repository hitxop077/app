package Zh;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class RFQ3AA8 {
    public boolean aXYSYCVY;
    public boolean eLbhX59K;
    public final String eszJ2B0a;
    public boolean zDWsfFRp;

    public RFQ3AA8(String tagName, boolean z10, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        this.eszJ2B0a = tagName;
        this.aXYSYCVY = z10;
        this.eLbhX59K = z11;
        this.zDWsfFRp = z12;
    }

    public final boolean aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final boolean eLbhX59K() {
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
        return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && this.aXYSYCVY == rfq3aa8.aXYSYCVY && this.eLbhX59K == rfq3aa8.eLbhX59K && this.zDWsfFRp == rfq3aa8.zDWsfFRp;
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "TransactionTagRVData(tagName=" + this.eszJ2B0a + ", isShowClickablePopup=" + this.aXYSYCVY + ", isShowLoader=" + this.eLbhX59K + ", isEditEnabled=" + this.zDWsfFRp + ")";
    }

    public final boolean zDWsfFRp() {
        return this.eLbhX59K;
    }

    public /* synthetic */ RFQ3AA8(String str, boolean z10, boolean z11, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? true : z12);
    }
}
