package Wg;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class LNd998w {
    public final Double aXYSYCVY;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean osx7Pl0E;
    public final boolean zDWsfFRp;

    public LNd998w(String amountInput, Double d10, boolean z10, boolean z11, boolean z12, boolean z13) {
        Intrinsics.checkNotNullParameter(amountInput, "amountInput");
        this.eszJ2B0a = amountInput;
        this.aXYSYCVY = d10;
        this.eLbhX59K = z10;
        this.zDWsfFRp = z11;
        this.ivfTYNl = z12;
        this.osx7Pl0E = z13;
    }

    public static /* synthetic */ LNd998w aXYSYCVY(LNd998w lNd998w, String str, Double d10, boolean z10, boolean z11, boolean z12, boolean z13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = lNd998w.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            d10 = lNd998w.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            z10 = lNd998w.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            z11 = lNd998w.zDWsfFRp;
        }
        if ((i10 & 16) != 0) {
            z12 = lNd998w.ivfTYNl;
        }
        if ((i10 & 32) != 0) {
            z13 = lNd998w.osx7Pl0E;
        }
        boolean z14 = z12;
        boolean z15 = z13;
        return lNd998w.eszJ2B0a(str, d10, z10, z11, z14, z15);
    }

    public final boolean dUI84() {
        return this.zDWsfFRp;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual((Object) this.aXYSYCVY, (Object) lNd998w.aXYSYCVY) && this.eLbhX59K == lNd998w.eLbhX59K && this.zDWsfFRp == lNd998w.zDWsfFRp && this.ivfTYNl == lNd998w.ivfTYNl && this.osx7Pl0E == lNd998w.osx7Pl0E;
    }

    public final LNd998w eszJ2B0a(String amountInput, Double d10, boolean z10, boolean z11, boolean z12, boolean z13) {
        Intrinsics.checkNotNullParameter(amountInput, "amountInput");
        return new LNd998w(amountInput, d10, z10, z11, z12, z13);
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        Double d10 = this.aXYSYCVY;
        return ((((((((iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + Boolean.hashCode(this.osx7Pl0E);
    }

    public final boolean ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final boolean oZ7qYn() {
        return this.ivfTYNl;
    }

    public final boolean osx7Pl0E() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "BudgetSetupUiState(amountInput=" + this.eszJ2B0a + ", averageMonthlySpend=" + this.aXYSYCVY + ", showAverageSpend=" + this.eLbhX59K + ", isLoadingAverage=" + this.zDWsfFRp + ", isSubmitting=" + this.ivfTYNl + ", requestFocusKeyboard=" + this.osx7Pl0E + ")";
    }

    public final Double zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public /* synthetic */ LNd998w(String str, Double d10, boolean z10, boolean z11, boolean z12, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : d10, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? true : z11, (i10 & 16) != 0 ? false : z12, (i10 & 32) != 0 ? true : z13);
    }
}
