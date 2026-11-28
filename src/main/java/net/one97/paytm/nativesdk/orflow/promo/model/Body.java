package net.one97.paytm.nativesdk.orflow.promo.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J9\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/model/Body;", "Ljava/io/Serializable;", SDKConstants.GA_KEY_RESULT_INFO, "Lnet/one97/paytm/nativesdk/orflow/promo/model/ResultInfo;", "cardHash", "", SDKConstants.CARD_NUMBER, "cardDetails", "Lnet/one97/paytm/nativesdk/orflow/promo/model/CardDetails;", "<init>", "(Lnet/one97/paytm/nativesdk/orflow/promo/model/ResultInfo;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/orflow/promo/model/CardDetails;)V", "getResultInfo", "()Lnet/one97/paytm/nativesdk/orflow/promo/model/ResultInfo;", "setResultInfo", "(Lnet/one97/paytm/nativesdk/orflow/promo/model/ResultInfo;)V", "getCardHash", "()Ljava/lang/String;", "setCardHash", "(Ljava/lang/String;)V", "getCardNumber", "setCardNumber", "getCardDetails", "()Lnet/one97/paytm/nativesdk/orflow/promo/model/CardDetails;", "setCardDetails", "(Lnet/one97/paytm/nativesdk/orflow/promo/model/CardDetails;)V", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Body implements Serializable {
    public static final int $stable = 8;
    private CardDetails cardDetails;
    private String cardHash;
    private String cardNumber;
    private ResultInfo resultInfo;

    public Body() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ Body copy$default(Body body, ResultInfo resultInfo, String str, String str2, CardDetails cardDetails, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            resultInfo = body.resultInfo;
        }
        if ((i10 & 2) != 0) {
            str = body.cardHash;
        }
        if ((i10 & 4) != 0) {
            str2 = body.cardNumber;
        }
        if ((i10 & 8) != 0) {
            cardDetails = body.cardDetails;
        }
        return body.copy(resultInfo, str, str2, cardDetails);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCardHash() {
        return this.cardHash;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCardNumber() {
        return this.cardNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CardDetails getCardDetails() {
        return this.cardDetails;
    }

    public final Body copy(ResultInfo resultInfo, String cardHash, String cardNumber, CardDetails cardDetails) {
        return new Body(resultInfo, cardHash, cardNumber, cardDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Body)) {
            return false;
        }
        Body body = (Body) other;
        return Intrinsics.areEqual(this.resultInfo, body.resultInfo) && Intrinsics.areEqual(this.cardHash, body.cardHash) && Intrinsics.areEqual(this.cardNumber, body.cardNumber) && Intrinsics.areEqual(this.cardDetails, body.cardDetails);
    }

    public final CardDetails getCardDetails() {
        return this.cardDetails;
    }

    public final String getCardHash() {
        return this.cardHash;
    }

    public final String getCardNumber() {
        return this.cardNumber;
    }

    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public int hashCode() {
        ResultInfo resultInfo = this.resultInfo;
        int iHashCode = (resultInfo == null ? 0 : resultInfo.hashCode()) * 31;
        String str = this.cardHash;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cardNumber;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CardDetails cardDetails = this.cardDetails;
        return iHashCode3 + (cardDetails != null ? cardDetails.hashCode() : 0);
    }

    public final void setCardDetails(CardDetails cardDetails) {
        this.cardDetails = cardDetails;
    }

    public final void setCardHash(String str) {
        this.cardHash = str;
    }

    public final void setCardNumber(String str) {
        this.cardNumber = str;
    }

    public final void setResultInfo(ResultInfo resultInfo) {
        this.resultInfo = resultInfo;
    }

    public String toString() {
        return "Body(resultInfo=" + this.resultInfo + ", cardHash=" + this.cardHash + ", cardNumber=" + this.cardNumber + ", cardDetails=" + this.cardDetails + ")";
    }

    public Body(ResultInfo resultInfo, String str, String str2, CardDetails cardDetails) {
        this.resultInfo = resultInfo;
        this.cardHash = str;
        this.cardNumber = str2;
        this.cardDetails = cardDetails;
    }

    public /* synthetic */ Body(ResultInfo resultInfo, String str, String str2, CardDetails cardDetails, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : resultInfo, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : cardDetails);
    }
}
