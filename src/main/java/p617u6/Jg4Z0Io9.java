package p617u6;

import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Jg4Z0Io9 extends IJRPaytmDataModel {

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

    public Jg4Z0Io9() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ Jg4Z0Io9 copy$default(Jg4Z0Io9 jg4Z0Io9, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = jg4Z0Io9.clientId;
        }
        if ((i10 & 2) != 0) {
            str2 = jg4Z0Io9.signature;
        }
        if ((i10 & 4) != 0) {
            str3 = jg4Z0Io9.tokenType;
        }
        if ((i10 & 8) != 0) {
            str4 = jg4Z0Io9.version;
        }
        if ((i10 & 16) != 0) {
            str5 = jg4Z0Io9.timestamp;
        }
        if ((i10 & 32) != 0) {
            str6 = jg4Z0Io9.token;
        }
        String str7 = str5;
        String str8 = str6;
        return jg4Z0Io9.copy(str, str2, str3, str4, str7, str8);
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

    public final Jg4Z0Io9 copy(String str, String str2, String str3, String str4, String str5, String str6) {
        return new Jg4Z0Io9(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Jg4Z0Io9)) {
            return false;
        }
        Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) obj;
        return Intrinsics.areEqual(this.clientId, jg4Z0Io9.clientId) && Intrinsics.areEqual(this.signature, jg4Z0Io9.signature) && Intrinsics.areEqual(this.tokenType, jg4Z0Io9.tokenType) && Intrinsics.areEqual(this.version, jg4Z0Io9.version) && Intrinsics.areEqual(this.timestamp, jg4Z0Io9.timestamp) && Intrinsics.areEqual(this.token, jg4Z0Io9.token);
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

    public /* synthetic */ Jg4Z0Io9(String str, String str2, String str3, String str4, String str5, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6);
    }

    public String toString() {
        return "EditSubscriptionRequestHead(clientId=" + this.clientId + ", signature=" + this.signature + ", tokenType=" + this.tokenType + ", version=" + this.version + ", timestamp=" + this.timestamp + ", token=" + this.token + fsCaRAQgJwKsm.JqfkY;
    }

    public Jg4Z0Io9(String str, String str2, String str3, String str4, String str5, String str6) {
        this.clientId = str;
        this.signature = str2;
        this.tokenType = str3;
        this.version = str4;
        this.timestamp = str5;
        this.token = str6;
    }
}
