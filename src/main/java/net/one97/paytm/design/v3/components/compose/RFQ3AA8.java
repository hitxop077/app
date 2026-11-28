package net.one97.paytm.design.v3.components.compose;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 {
    public static final int ivfTYNl = 0;
    public final Integer aXYSYCVY;
    public final Integer eLbhX59K;
    public final Integer eszJ2B0a;
    public final Integer zDWsfFRp;

    public RFQ3AA8(Integer num, Integer num2, Integer num3, Integer num4) {
        this.eszJ2B0a = num;
        this.aXYSYCVY = num2;
        this.eLbhX59K = num3;
        this.zDWsfFRp = num4;
    }

    public final Integer aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final Integer eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, rfq3aa8.zDWsfFRp);
    }

    public final Integer eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        Integer num = this.eszJ2B0a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.zDWsfFRp;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        return "ChipCustomColors(backgroundColor=" + this.eszJ2B0a + ", textColor=" + this.aXYSYCVY + ", iconColor=" + this.eLbhX59K + ", borderColor=" + this.zDWsfFRp + ")";
    }

    public final Integer zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public /* synthetic */ RFQ3AA8(Integer num, Integer num2, Integer num3, Integer num4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : num3, (i10 & 8) != 0 ? null : num4);
    }
}
