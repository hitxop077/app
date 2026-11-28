package Fh;

import Jg.UthFilterValue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.beans.searchFilterV2.DateRange;
import net.one97.paytm.passbook.beans.searchFilterV2.UthFilter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LNd998w extends MY3jR {
    public final UthFilterValue aXYSYCVY;
    public final Double dUI84;
    public final boolean eLbhX59K;
    public final UthFilter eszJ2B0a;
    public final XbU7b ivfTYNl;
    public final DateRange oZ7qYn;
    public final Double osx7Pl0E;
    public String zDWsfFRp;

    public /* synthetic */ LNd998w(UthFilter uthFilter, UthFilterValue uthFilterValue, boolean z10, String str, XbU7b xbU7b, Double d10, Double d11, DateRange dateRange, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(uthFilter, uthFilterValue, z10, str, xbU7b, (i10 & 32) != 0 ? null : d10, (i10 & 64) != 0 ? null : d11, (i10 & 128) != 0 ? null : dateRange);
    }

    public static /* synthetic */ LNd998w aXYSYCVY(LNd998w lNd998w, UthFilter uthFilter, UthFilterValue uthFilterValue, boolean z10, String str, XbU7b xbU7b, Double d10, Double d11, DateRange dateRange, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            uthFilter = lNd998w.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            uthFilterValue = lNd998w.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            z10 = lNd998w.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            str = lNd998w.zDWsfFRp;
        }
        if ((i10 & 16) != 0) {
            xbU7b = lNd998w.ivfTYNl;
        }
        if ((i10 & 32) != 0) {
            d10 = lNd998w.osx7Pl0E;
        }
        if ((i10 & 64) != 0) {
            d11 = lNd998w.dUI84;
        }
        if ((i10 & 128) != 0) {
            dateRange = lNd998w.oZ7qYn;
        }
        Double d12 = d11;
        DateRange dateRange2 = dateRange;
        XbU7b xbU7b2 = xbU7b;
        Double d13 = d10;
        return lNd998w.eszJ2B0a(uthFilter, uthFilterValue, z10, str, xbU7b2, d13, d12, dateRange2);
    }

    public final String dUI84() {
        return this.zDWsfFRp;
    }

    public final DateRange eLbhX59K() {
        return this.oZ7qYn;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && this.eLbhX59K == lNd998w.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, lNd998w.zDWsfFRp) && this.ivfTYNl == lNd998w.ivfTYNl && Intrinsics.areEqual((Object) this.osx7Pl0E, (Object) lNd998w.osx7Pl0E) && Intrinsics.areEqual((Object) this.dUI84, (Object) lNd998w.dUI84) && Intrinsics.areEqual(this.oZ7qYn, lNd998w.oZ7qYn);
    }

    public final LNd998w eszJ2B0a(UthFilter uthFilter, UthFilterValue uthFilterValue, boolean z10, String title, XbU7b type, Double d10, Double d11, DateRange dateRange) {
        Intrinsics.checkNotNullParameter(uthFilter, "uthFilter");
        Intrinsics.checkNotNullParameter(uthFilterValue, "uthFilterValue");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        return new LNd998w(uthFilter, uthFilterValue, z10, title, type, d10, d11, dateRange);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31;
        Double d10 = this.osx7Pl0E;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.dUI84;
        int iHashCode3 = (iHashCode2 + (d11 == null ? 0 : d11.hashCode())) * 31;
        DateRange dateRange = this.oZ7qYn;
        return iHashCode3 + (dateRange != null ? dateRange.hashCode() : 0);
    }

    public final Double ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final XbU7b oZ7qYn() {
        return this.ivfTYNl;
    }

    public final boolean osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final UthFilter rjljd6i() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "ChipFilterData(uthFilter=" + this.eszJ2B0a + ", uthFilterValue=" + this.aXYSYCVY + ", selected=" + this.eLbhX59K + ", title=" + this.zDWsfFRp + ", type=" + this.ivfTYNl + ", minAmount=" + this.osx7Pl0E + ", maxAmount=" + this.dUI84 + ", dateRange=" + this.oZ7qYn + ")";
    }

    public final Double zDWsfFRp() {
        return this.dUI84;
    }

    public final UthFilterValue zPJpxWz() {
        return this.aXYSYCVY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LNd998w(UthFilter uthFilter, UthFilterValue uthFilterValue, boolean z10, String title, XbU7b type, Double d10, Double d11, DateRange dateRange) {
        super(null);
        Intrinsics.checkNotNullParameter(uthFilter, "uthFilter");
        Intrinsics.checkNotNullParameter(uthFilterValue, "uthFilterValue");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        this.eszJ2B0a = uthFilter;
        this.aXYSYCVY = uthFilterValue;
        this.eLbhX59K = z10;
        this.zDWsfFRp = title;
        this.ivfTYNl = type;
        this.osx7Pl0E = d10;
        this.dUI84 = d11;
        this.oZ7qYn = dateRange;
    }
}
