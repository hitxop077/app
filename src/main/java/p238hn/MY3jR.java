package p238hn;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p482pn.ConsentStatus;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends IJRPaytmDataModel {
    private final ConsentStatus consentStatus;
    private final int statusCode;

    public /* synthetic */ MY3jR(int i10, ConsentStatus consentStatus, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? null : consentStatus);
    }

    public static /* synthetic */ MY3jR copy$default(MY3jR mY3jR, int i10, ConsentStatus consentStatus, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = mY3jR.statusCode;
        }
        if ((i11 & 2) != 0) {
            consentStatus = mY3jR.consentStatus;
        }
        return mY3jR.copy(i10, consentStatus);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final ConsentStatus component2() {
        return this.consentStatus;
    }

    public final MY3jR copy(int i10, ConsentStatus consentStatus) {
        return new MY3jR(i10, consentStatus);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return this.statusCode == mY3jR.statusCode && Intrinsics.areEqual(this.consentStatus, mY3jR.consentStatus);
    }

    public final ConsentStatus getConsentStatus() {
        return this.consentStatus;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.statusCode) * 31;
        ConsentStatus consentStatus = this.consentStatus;
        return iHashCode + (consentStatus == null ? 0 : consentStatus.hashCode());
    }

    public String toString() {
        return "UPSConsentStatus(statusCode=" + this.statusCode + ", consentStatus=" + this.consentStatus + ")";
    }

    public MY3jR(int i10, ConsentStatus consentStatus) {
        this.statusCode = i10;
        this.consentStatus = consentStatus;
    }
}
