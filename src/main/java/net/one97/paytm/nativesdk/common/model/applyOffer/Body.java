package net.one97.paytm.nativesdk.common.model.applyOffer;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.common.model.ResultInfo;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.UnifiedOffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0014JD\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/applyOffer/Body;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", SDKConstants.KEY_UNIFIED_OFFERS_TOKEN, "", "paymentDetails", "", "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/UnifiedOffer;", SDKConstants.GA_KEY_RESULT_INFO, "Lnet/one97/paytm/nativesdk/common/model/ResultInfo;", "showErrorMessage", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Lnet/one97/paytm/nativesdk/common/model/ResultInfo;Ljava/lang/Boolean;)V", "getUnifiedOffersToken", "()Ljava/lang/String;", "getPaymentDetails", "()Ljava/util/List;", "getResultInfo", "()Lnet/one97/paytm/nativesdk/common/model/ResultInfo;", "getShowErrorMessage", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/util/List;Lnet/one97/paytm/nativesdk/common/model/ResultInfo;Ljava/lang/Boolean;)Lnet/one97/paytm/nativesdk/common/model/applyOffer/Body;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Body extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("paymentDetails")
    private final List<UnifiedOffer> paymentDetails;

    @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
    private final ResultInfo resultInfo;

    @SerializedName("showErrorMessage")
    private final Boolean showErrorMessage;

    @SerializedName(SDKConstants.KEY_UNIFIED_OFFERS_TOKEN)
    private final String unifiedOffersToken;

    public Body(String str, List<UnifiedOffer> list, ResultInfo resultInfo, Boolean bool) {
        this.unifiedOffersToken = str;
        this.paymentDetails = list;
        this.resultInfo = resultInfo;
        this.showErrorMessage = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Body copy$default(Body body, String str, List list, ResultInfo resultInfo, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = body.unifiedOffersToken;
        }
        if ((i10 & 2) != 0) {
            list = body.paymentDetails;
        }
        if ((i10 & 4) != 0) {
            resultInfo = body.resultInfo;
        }
        if ((i10 & 8) != 0) {
            bool = body.showErrorMessage;
        }
        return body.copy(str, list, resultInfo, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUnifiedOffersToken() {
        return this.unifiedOffersToken;
    }

    public final List<UnifiedOffer> component2() {
        return this.paymentDetails;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getShowErrorMessage() {
        return this.showErrorMessage;
    }

    public final Body copy(String unifiedOffersToken, List<UnifiedOffer> paymentDetails, ResultInfo resultInfo, Boolean showErrorMessage) {
        return new Body(unifiedOffersToken, paymentDetails, resultInfo, showErrorMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Body)) {
            return false;
        }
        Body body = (Body) other;
        return Intrinsics.areEqual(this.unifiedOffersToken, body.unifiedOffersToken) && Intrinsics.areEqual(this.paymentDetails, body.paymentDetails) && Intrinsics.areEqual(this.resultInfo, body.resultInfo) && Intrinsics.areEqual(this.showErrorMessage, body.showErrorMessage);
    }

    public final List<UnifiedOffer> getPaymentDetails() {
        return this.paymentDetails;
    }

    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public final Boolean getShowErrorMessage() {
        return this.showErrorMessage;
    }

    public final String getUnifiedOffersToken() {
        return this.unifiedOffersToken;
    }

    public int hashCode() {
        String str = this.unifiedOffersToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<UnifiedOffer> list = this.paymentDetails;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        ResultInfo resultInfo = this.resultInfo;
        int iHashCode3 = (iHashCode2 + (resultInfo == null ? 0 : resultInfo.hashCode())) * 31;
        Boolean bool = this.showErrorMessage;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "Body(unifiedOffersToken=" + this.unifiedOffersToken + ", paymentDetails=" + this.paymentDetails + ", resultInfo=" + this.resultInfo + ", showErrorMessage=" + this.showErrorMessage + ")";
    }
}
