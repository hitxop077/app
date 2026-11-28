package net.one97.paytm.nativesdk.paymethods.model.processtransaction;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/OneClickInfo;", "Ljava/io/Serializable;", "oneClickToken", "", "cardAlias", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getOneClickToken", "()Ljava/lang/String;", "setOneClickToken", "(Ljava/lang/String;)V", "getCardAlias", "setCardAlias", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OneClickInfo implements Serializable {
    public static final int $stable = 8;
    private String cardAlias;
    private String oneClickToken;

    public OneClickInfo(String str, String str2) {
        this.oneClickToken = str;
        this.cardAlias = str2;
    }

    public static /* synthetic */ OneClickInfo copy$default(OneClickInfo oneClickInfo, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = oneClickInfo.oneClickToken;
        }
        if ((i10 & 2) != 0) {
            str2 = oneClickInfo.cardAlias;
        }
        return oneClickInfo.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOneClickToken() {
        return this.oneClickToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCardAlias() {
        return this.cardAlias;
    }

    public final OneClickInfo copy(String oneClickToken, String cardAlias) {
        return new OneClickInfo(oneClickToken, cardAlias);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneClickInfo)) {
            return false;
        }
        OneClickInfo oneClickInfo = (OneClickInfo) other;
        return Intrinsics.areEqual(this.oneClickToken, oneClickInfo.oneClickToken) && Intrinsics.areEqual(this.cardAlias, oneClickInfo.cardAlias);
    }

    public final String getCardAlias() {
        return this.cardAlias;
    }

    public final String getOneClickToken() {
        return this.oneClickToken;
    }

    public int hashCode() {
        String str = this.oneClickToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cardAlias;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setCardAlias(String str) {
        this.cardAlias = str;
    }

    public final void setOneClickToken(String str) {
        this.oneClickToken = str;
    }

    public String toString() {
        return "OneClickInfo(oneClickToken=" + this.oneClickToken + ", cardAlias=" + this.cardAlias + ")";
    }
}
