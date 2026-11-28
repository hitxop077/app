package Gk;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LNd998w {
    public final N1vNRFSd aXYSYCVY;
    public final int eLbhX59K;
    public final List eszJ2B0a;
    public final Function1 zDWsfFRp;

    public LNd998w(List banks, N1vNRFSd popularHeader, int i10, Function1 onBankSelected) {
        Intrinsics.checkNotNullParameter(banks, "banks");
        Intrinsics.checkNotNullParameter(popularHeader, "popularHeader");
        Intrinsics.checkNotNullParameter(onBankSelected, "onBankSelected");
        this.eszJ2B0a = banks;
        this.aXYSYCVY = popularHeader;
        this.eLbhX59K = i10;
        this.zDWsfFRp = onBankSelected;
    }

    public final int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final Function1 eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && this.eLbhX59K == lNd998w.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, lNd998w.zDWsfFRp);
    }

    public final List eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode();
    }

    public String toString() {
        return "PopularBank(banks=" + this.eszJ2B0a + ", popularHeader=" + this.aXYSYCVY + ", maxRowItem=" + this.eLbhX59K + ", onBankSelected=" + this.zDWsfFRp + ")";
    }

    public final N1vNRFSd zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
