package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LksRT6 extends IJRPaytmDataModel {

    @AAnYcst("clientId")
    private final String clientId;

    @AAnYcst("timestamp")
    private final String timestamp;

    public LksRT6() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ LksRT6 copy$default(LksRT6 lksRT6, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = lksRT6.clientId;
        }
        if ((i10 & 2) != 0) {
            str2 = lksRT6.timestamp;
        }
        return lksRT6.copy(str, str2);
    }

    public final String component1() {
        return this.clientId;
    }

    public final String component2() {
        return this.timestamp;
    }

    public final LksRT6 copy(String str, String str2) {
        return new LksRT6(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LksRT6)) {
            return false;
        }
        LksRT6 lksRT6 = (LksRT6) obj;
        return Intrinsics.areEqual(this.clientId, lksRT6.clientId) && Intrinsics.areEqual(this.timestamp, lksRT6.timestamp);
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        String str = this.clientId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.timestamp;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "EditSubscriptionResponseHead(clientId=" + this.clientId + ", timestamp=" + this.timestamp + ")";
    }

    public /* synthetic */ LksRT6(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }

    public LksRT6(String str, String str2) {
        this.clientId = str;
        this.timestamp = str2;
    }
}
