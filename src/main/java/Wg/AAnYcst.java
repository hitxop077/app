package Wg;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst {
    public final List aXYSYCVY;
    public final boolean eLbhX59K;
    public final Double eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean zDWsfFRp;

    public AAnYcst(Double d10, List categories, boolean z10, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        this.eszJ2B0a = d10;
        this.aXYSYCVY = categories;
        this.eLbhX59K = z10;
        this.zDWsfFRp = z11;
        this.ivfTYNl = z12;
    }

    public static /* synthetic */ AAnYcst aXYSYCVY(AAnYcst aAnYcst, Double d10, List list, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = aAnYcst.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            list = aAnYcst.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            z10 = aAnYcst.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            z11 = aAnYcst.zDWsfFRp;
        }
        if ((i10 & 16) != 0) {
            z12 = aAnYcst.ivfTYNl;
        }
        boolean z13 = z12;
        boolean z14 = z10;
        return aAnYcst.eszJ2B0a(d10, list, z14, z11, z13);
    }

    public final List eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual((Object) this.eszJ2B0a, (Object) aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && this.eLbhX59K == aAnYcst.eLbhX59K && this.zDWsfFRp == aAnYcst.zDWsfFRp && this.ivfTYNl == aAnYcst.ivfTYNl;
    }

    public final AAnYcst eszJ2B0a(Double d10, List categories, boolean z10, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        return new AAnYcst(d10, categories, z10, z11, z12);
    }

    public int hashCode() {
        Double d10 = this.eszJ2B0a;
        return ((((((((d10 == null ? 0 : d10.hashCode()) * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl);
    }

    public final Double ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final boolean osx7Pl0E() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "BudgetLandingUiState(monthlyBudgetAmount=" + this.eszJ2B0a + ", categories=" + this.aXYSYCVY + ", isLoading=" + this.eLbhX59K + ", isRefreshing=" + this.zDWsfFRp + ", hasLoadError=" + this.ivfTYNl + ")";
    }

    public final boolean zDWsfFRp() {
        return this.ivfTYNl;
    }

    public /* synthetic */ AAnYcst(Double d10, List list, boolean z10, boolean z11, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : d10, (i10 & 2) != 0 ? CollectionsKt.emptyList() : list, (i10 & 4) != 0 ? true : z10, (i10 & 8) != 0 ? false : z11, (i10 & 16) != 0 ? false : z12);
    }
}
