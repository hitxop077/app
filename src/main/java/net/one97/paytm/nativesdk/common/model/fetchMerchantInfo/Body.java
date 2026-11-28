package net.one97.paytm.nativesdk.common.model.fetchMerchantInfo;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.ResultInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003JV\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\t\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/fetchMerchantInfo/Body;", "", "appInvokeAllowed", "", "callbackUrl", "", "merchantInfoResp", "Lnet/one97/paytm/nativesdk/common/model/fetchMerchantInfo/MerchantInfoResp;", "mccCode", "isSubscription", SDKConstants.GA_KEY_RESULT_INFO, "Lnet/one97/paytm/nativesdk/common/model/ResultInfo;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/fetchMerchantInfo/MerchantInfoResp;Ljava/lang/String;Ljava/lang/Boolean;Lnet/one97/paytm/nativesdk/common/model/ResultInfo;)V", "getAppInvokeAllowed", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCallbackUrl", "()Ljava/lang/String;", "getMerchantInfoResp", "()Lnet/one97/paytm/nativesdk/common/model/fetchMerchantInfo/MerchantInfoResp;", "getMccCode", "getResultInfo", "()Lnet/one97/paytm/nativesdk/common/model/ResultInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/fetchMerchantInfo/MerchantInfoResp;Ljava/lang/String;Ljava/lang/Boolean;Lnet/one97/paytm/nativesdk/common/model/ResultInfo;)Lnet/one97/paytm/nativesdk/common/model/fetchMerchantInfo/Body;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Body {
    public static final int $stable = 8;

    @SerializedName("appInvokeAllowed")
    private final Boolean appInvokeAllowed;

    @SerializedName("callbackUrl")
    private final String callbackUrl;

    @SerializedName("isSubscription")
    private final Boolean isSubscription;

    @SerializedName("mccCode")
    private final String mccCode;

    @SerializedName("merchantInfoResp")
    private final MerchantInfoResp merchantInfoResp;
    private final ResultInfo resultInfo;

    public Body() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ Body copy$default(Body body, Boolean bool, String str, MerchantInfoResp merchantInfoResp, String str2, Boolean bool2, ResultInfo resultInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = body.appInvokeAllowed;
        }
        if ((i10 & 2) != 0) {
            str = body.callbackUrl;
        }
        if ((i10 & 4) != 0) {
            merchantInfoResp = body.merchantInfoResp;
        }
        if ((i10 & 8) != 0) {
            str2 = body.mccCode;
        }
        if ((i10 & 16) != 0) {
            bool2 = body.isSubscription;
        }
        if ((i10 & 32) != 0) {
            resultInfo = body.resultInfo;
        }
        Boolean bool3 = bool2;
        ResultInfo resultInfo2 = resultInfo;
        return body.copy(bool, str, merchantInfoResp, str2, bool3, resultInfo2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getAppInvokeAllowed() {
        return this.appInvokeAllowed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCallbackUrl() {
        return this.callbackUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MerchantInfoResp getMerchantInfoResp() {
        return this.merchantInfoResp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMccCode() {
        return this.mccCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsSubscription() {
        return this.isSubscription;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public final Body copy(Boolean appInvokeAllowed, String callbackUrl, MerchantInfoResp merchantInfoResp, String mccCode, Boolean isSubscription, ResultInfo resultInfo) {
        return new Body(appInvokeAllowed, callbackUrl, merchantInfoResp, mccCode, isSubscription, resultInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Body)) {
            return false;
        }
        Body body = (Body) other;
        return Intrinsics.areEqual(this.appInvokeAllowed, body.appInvokeAllowed) && Intrinsics.areEqual(this.callbackUrl, body.callbackUrl) && Intrinsics.areEqual(this.merchantInfoResp, body.merchantInfoResp) && Intrinsics.areEqual(this.mccCode, body.mccCode) && Intrinsics.areEqual(this.isSubscription, body.isSubscription) && Intrinsics.areEqual(this.resultInfo, body.resultInfo);
    }

    public final Boolean getAppInvokeAllowed() {
        return this.appInvokeAllowed;
    }

    public final String getCallbackUrl() {
        return this.callbackUrl;
    }

    public final String getMccCode() {
        return this.mccCode;
    }

    public final MerchantInfoResp getMerchantInfoResp() {
        return this.merchantInfoResp;
    }

    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public int hashCode() {
        Boolean bool = this.appInvokeAllowed;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.callbackUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        MerchantInfoResp merchantInfoResp = this.merchantInfoResp;
        int iHashCode3 = (iHashCode2 + (merchantInfoResp == null ? 0 : merchantInfoResp.hashCode())) * 31;
        String str2 = this.mccCode;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.isSubscription;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        ResultInfo resultInfo = this.resultInfo;
        return iHashCode5 + (resultInfo != null ? resultInfo.hashCode() : 0);
    }

    public final Boolean isSubscription() {
        return this.isSubscription;
    }

    public String toString() {
        return "Body(appInvokeAllowed=" + this.appInvokeAllowed + ", callbackUrl=" + this.callbackUrl + ", merchantInfoResp=" + this.merchantInfoResp + ", mccCode=" + this.mccCode + ", isSubscription=" + this.isSubscription + ", resultInfo=" + this.resultInfo + ")";
    }

    public Body(Boolean bool, String str, MerchantInfoResp merchantInfoResp, String str2, Boolean bool2, ResultInfo resultInfo) {
        this.appInvokeAllowed = bool;
        this.callbackUrl = str;
        this.merchantInfoResp = merchantInfoResp;
        this.mccCode = str2;
        this.isSubscription = bool2;
        this.resultInfo = resultInfo;
    }

    public /* synthetic */ Body(Boolean bool, String str, MerchantInfoResp merchantInfoResp, String str2, Boolean bool2, ResultInfo resultInfo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Boolean.FALSE : bool, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : merchantInfoResp, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? Boolean.FALSE : bool2, (i10 & 32) != 0 ? null : resultInfo);
    }
}
