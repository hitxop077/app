package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class U080F extends IJRPaytmDataModel {

    @AAnYcst("clientId")
    private final String clientId;

    @AAnYcst("timestamp")
    private final String timestamp;

    @AAnYcst("token")
    private final String token;

    @AAnYcst("tokenType")
    private final String tokenType;

    @AAnYcst("version")
    private final String version;

    public U080F() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ U080F copy$default(U080F u080f, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = u080f.version;
        }
        if ((i10 & 2) != 0) {
            str2 = u080f.timestamp;
        }
        if ((i10 & 4) != 0) {
            str3 = u080f.clientId;
        }
        if ((i10 & 8) != 0) {
            str4 = u080f.tokenType;
        }
        if ((i10 & 16) != 0) {
            str5 = u080f.token;
        }
        String str6 = str5;
        String str7 = str3;
        return u080f.copy(str, str2, str7, str4, str6);
    }

    public final String component1() {
        return this.version;
    }

    public final String component2() {
        return this.timestamp;
    }

    public final String component3() {
        return this.clientId;
    }

    public final String component4() {
        return this.tokenType;
    }

    public final String component5() {
        return this.token;
    }

    public final U080F copy(String str, String str2, String str3, String str4, String str5) {
        return new U080F(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U080F)) {
            return false;
        }
        U080F u080f = (U080F) obj;
        return Intrinsics.areEqual(this.version, u080f.version) && Intrinsics.areEqual(this.timestamp, u080f.timestamp) && Intrinsics.areEqual(this.clientId, u080f.clientId) && Intrinsics.areEqual(this.tokenType, u080f.tokenType) && Intrinsics.areEqual(this.token, u080f.token);
    }

    public final String getClientId() {
        return this.clientId;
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
        String str = this.version;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.timestamp;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.clientId;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.tokenType;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.token;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "AuthorisedEditSubscriptionRequestHead(version=" + this.version + ", timestamp=" + this.timestamp + ", clientId=" + this.clientId + ", tokenType=" + this.tokenType + ", token=" + this.token + ")";
    }

    public /* synthetic */ U080F(String str, String str2, String str3, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5);
    }

    public U080F(String str, String str2, String str3, String str4, String str5) {
        this.version = str;
        this.timestamp = str2;
        this.clientId = str3;
        this.tokenType = str4;
        this.token = str5;
    }
}
