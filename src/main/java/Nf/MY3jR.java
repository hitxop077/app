package Nf;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR implements IJRDataModel {
    public static final int $stable = 0;
    private final String accRefId;
    private final String liteBalanceString;
    private final Ae.AAnYcst.N1vNRFSd toSelfUpiLiteState;

    public MY3jR() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ MY3jR copy$default(MY3jR mY3jR, String str, Ae.AAnYcst.N1vNRFSd n1vNRFSd, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mY3jR.accRefId;
        }
        if ((i10 & 2) != 0) {
            n1vNRFSd = mY3jR.toSelfUpiLiteState;
        }
        if ((i10 & 4) != 0) {
            str2 = mY3jR.liteBalanceString;
        }
        return mY3jR.copy(str, n1vNRFSd, str2);
    }

    public final String component1() {
        return this.accRefId;
    }

    public final Ae.AAnYcst.N1vNRFSd component2() {
        return this.toSelfUpiLiteState;
    }

    public final String component3() {
        return this.liteBalanceString;
    }

    public final MY3jR copy(String str, Ae.AAnYcst.N1vNRFSd n1vNRFSd, String str2) {
        return new MY3jR(str, n1vNRFSd, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.accRefId, mY3jR.accRefId) && this.toSelfUpiLiteState == mY3jR.toSelfUpiLiteState && Intrinsics.areEqual(this.liteBalanceString, mY3jR.liteBalanceString);
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getLiteBalanceString() {
        return this.liteBalanceString;
    }

    public final Ae.AAnYcst.N1vNRFSd getToSelfUpiLiteState() {
        return this.toSelfUpiLiteState;
    }

    public int hashCode() {
        String str = this.accRefId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Ae.AAnYcst.N1vNRFSd n1vNRFSd = this.toSelfUpiLiteState;
        int iHashCode2 = (iHashCode + (n1vNRFSd == null ? 0 : n1vNRFSd.hashCode())) * 31;
        String str2 = this.liteBalanceString;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ToSelfLiteItem(accRefId=" + this.accRefId + ", toSelfUpiLiteState=" + this.toSelfUpiLiteState + ", liteBalanceString=" + this.liteBalanceString + ")";
    }

    public MY3jR(String str, Ae.AAnYcst.N1vNRFSd n1vNRFSd, String str2) {
        this.accRefId = str;
        this.toSelfUpiLiteState = n1vNRFSd;
        this.liteBalanceString = str2;
    }

    public /* synthetic */ MY3jR(String str, Ae.AAnYcst.N1vNRFSd n1vNRFSd, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : n1vNRFSd, (i10 & 4) != 0 ? null : str2);
    }
}
