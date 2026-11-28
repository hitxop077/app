package net.one97.paytm.passbook.uthlisting.data.repo;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst {
    public final boolean aXYSYCVY;
    public final String eLbhX59K;
    public final Lx1jI eszJ2B0a;

    public AAnYcst(Lx1jI state, boolean z10, String str) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.eszJ2B0a = state;
        this.aXYSYCVY = z10;
        this.eLbhX59K = str;
    }

    public final String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final Lx1jI eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && this.aXYSYCVY == aAnYcst.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K);
    }

    public final boolean eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31;
        String str = this.eLbhX59K;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "UpdatesPage(state=" + this.eszJ2B0a + ", hasMoreUpdates=" + this.aXYSYCVY + ", nextFromUpdatedDate=" + this.eLbhX59K + ")";
    }

    public /* synthetic */ AAnYcst(Lx1jI lx1jI, boolean z10, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(lx1jI, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : str);
    }
}
