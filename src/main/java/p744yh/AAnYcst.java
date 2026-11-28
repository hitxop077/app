package p744yh;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst {
    public final MY3jR aXYSYCVY;
    public final Integer eLbhX59K;
    public final boolean eszJ2B0a;
    public final List zDWsfFRp;

    public AAnYcst(boolean z10, MY3jR mY3jR, Integer num, List list) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = num;
        this.zDWsfFRp = list;
    }

    public static /* synthetic */ AAnYcst aXYSYCVY(AAnYcst aAnYcst, boolean z10, MY3jR mY3jR, Integer num, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = aAnYcst.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            mY3jR = aAnYcst.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            num = aAnYcst.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            list = aAnYcst.zDWsfFRp;
        }
        return aAnYcst.eszJ2B0a(z10, mY3jR, num, list);
    }

    public final Integer eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.eszJ2B0a == aAnYcst.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp);
    }

    public final AAnYcst eszJ2B0a(boolean z10, MY3jR mY3jR, Integer num, List list) {
        return new AAnYcst(z10, mY3jR, num, list);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.eszJ2B0a) * 31;
        MY3jR mY3jR = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (mY3jR == null ? 0 : mY3jR.hashCode())) * 31;
        Integer num = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List list = this.zDWsfFRp;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final List ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final boolean osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "ReceiveMoneyPBState(isLoading=" + this.eszJ2B0a + ", error=" + this.aXYSYCVY + ", entries=" + this.eLbhX59K + ", receiveTransactionUIModel=" + this.zDWsfFRp + ")";
    }

    public final MY3jR zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public /* synthetic */ AAnYcst(boolean z10, MY3jR mY3jR, Integer num, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, (i10 & 2) != 0 ? null : mY3jR, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : list);
    }
}
