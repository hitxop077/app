package net.one97.paytm.upi.transaction.mandate.utils;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class GU39Hcg {
    public final Object aXYSYCVY;
    public final Lx1jI eLbhX59K;
    public final Bv3FS eszJ2B0a;
    public final boolean zDWsfFRp;

    public GU39Hcg(Bv3FS status, Object obj, Lx1jI lx1jI, boolean z10) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.eszJ2B0a = status;
        this.aXYSYCVY = obj;
        this.eLbhX59K = lx1jI;
        this.zDWsfFRp = z10;
    }

    public final Lx1jI aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final Bv3FS eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return this.eszJ2B0a == gU39Hcg.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, gU39Hcg.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, gU39Hcg.eLbhX59K) && this.zDWsfFRp == gU39Hcg.zDWsfFRp;
    }

    public final Object eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        Object obj = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Lx1jI lx1jI = this.eLbhX59K;
        return ((iHashCode2 + (lx1jI != null ? lx1jI.hashCode() : 0)) * 31) + Boolean.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "PresentationModel(status=" + this.eszJ2B0a + ", data=" + this.aXYSYCVY + ", error=" + this.eLbhX59K + ", isPaginatedLoading=" + this.zDWsfFRp + ")";
    }

    public /* synthetic */ GU39Hcg(Bv3FS bv3FS, Object obj, Lx1jI lx1jI, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bv3FS, (i10 & 2) != 0 ? null : obj, (i10 & 4) != 0 ? null : lx1jI, (i10 & 8) != 0 ? false : z10);
    }
}
