package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w extends IJRPaytmDataModel {

    @AAnYcst("clientId")
    private final String clientId;

    @AAnYcst("signature")
    private final String signature;

    @AAnYcst("timestamp")
    private final String timestamp;

    @AAnYcst("token")
    private final String token;

    @AAnYcst("tokenType")
    private final String tokenType;

    @AAnYcst("version")
    private final String version;

    public LNd998w() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ LNd998w copy$default(LNd998w lNd998w, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = lNd998w.clientId;
        }
        if ((i10 & 2) != 0) {
            str2 = lNd998w.signature;
        }
        if ((i10 & 4) != 0) {
            str3 = lNd998w.tokenType;
        }
        if ((i10 & 8) != 0) {
            str4 = lNd998w.version;
        }
        if ((i10 & 16) != 0) {
            str5 = lNd998w.timestamp;
        }
        if ((i10 & 32) != 0) {
            str6 = lNd998w.token;
        }
        String str7 = str5;
        String str8 = str6;
        return lNd998w.copy(str, str2, str3, str4, str7, str8);
    }

    public final String component1() {
        return this.clientId;
    }

    public final String component2() {
        return this.signature;
    }

    public final String component3() {
        return this.tokenType;
    }

    public final String component4() {
        return this.version;
    }

    public final String component5() {
        return this.timestamp;
    }

    public final String component6() {
        return this.token;
    }

    public final LNd998w copy(String str, String str2, String str3, String str4, String str5, String str6) {
        return new LNd998w(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.clientId, lNd998w.clientId) && Intrinsics.areEqual(this.signature, lNd998w.signature) && Intrinsics.areEqual(this.tokenType, lNd998w.tokenType) && Intrinsics.areEqual(this.version, lNd998w.version) && Intrinsics.areEqual(this.timestamp, lNd998w.timestamp) && Intrinsics.areEqual(this.token, lNd998w.token);
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getTokenType() {
        return this.tokenType;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.clientId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.signature;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.tokenType;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.version;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.timestamp;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.token;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "ActiveSubscriptionRequestHead(clientId=" + this.clientId + ", signature=" + this.signature + ", tokenType=" + this.tokenType + ", version=" + this.version + ", timestamp=" + this.timestamp + ", token=" + this.token + ")";
    }

    public /* synthetic */ LNd998w(String str, String str2, String str3, String str4, String str5, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6);
    }

    public LNd998w(String str, String str2, String str3, String str4, String str5, String str6) {
        this.clientId = str;
        this.signature = str2;
        this.tokenType = str3;
        this.version = str4;
        this.timestamp = str5;
        this.token = str6;
    }
}
