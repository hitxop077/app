package androidx.compose.ui.text;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class YcaGN {
    public final EY5bX aXYSYCVY;
    public final EY5bX eLbhX59K;
    public final EY5bX eszJ2B0a;
    public final EY5bX zDWsfFRp;

    public YcaGN(EY5bX eY5bX, EY5bX eY5bX2, EY5bX eY5bX3, EY5bX eY5bX4) {
        this.eszJ2B0a = eY5bX;
        this.aXYSYCVY = eY5bX2;
        this.eLbhX59K = eY5bX3;
        this.zDWsfFRp = eY5bX4;
    }

    public final EY5bX aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final EY5bX eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof YcaGN)) {
            return false;
        }
        YcaGN ycaGN = (YcaGN) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, ycaGN.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, ycaGN.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, ycaGN.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, ycaGN.zDWsfFRp);
    }

    public final EY5bX eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        EY5bX eY5bX = this.eszJ2B0a;
        int iHashCode = (eY5bX != null ? eY5bX.hashCode() : 0) * 31;
        EY5bX eY5bX2 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (eY5bX2 != null ? eY5bX2.hashCode() : 0)) * 31;
        EY5bX eY5bX3 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (eY5bX3 != null ? eY5bX3.hashCode() : 0)) * 31;
        EY5bX eY5bX4 = this.zDWsfFRp;
        return iHashCode3 + (eY5bX4 != null ? eY5bX4.hashCode() : 0);
    }

    public final EY5bX zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ YcaGN(EY5bX eY5bX, EY5bX eY5bX2, EY5bX eY5bX3, EY5bX eY5bX4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : eY5bX, (i10 & 2) != 0 ? null : eY5bX2, (i10 & 4) != 0 ? null : eY5bX3, (i10 & 8) != 0 ? null : eY5bX4);
    }
}
