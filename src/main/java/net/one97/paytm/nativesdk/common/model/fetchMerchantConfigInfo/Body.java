package net.one97.paytm.nativesdk.common.model.fetchMerchantConfigInfo;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.instruments.netbanking.modal.ResultInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/fetchMerchantConfigInfo/Body;", "", "merchantStaticConfig", "Lnet/one97/paytm/nativesdk/common/model/fetchMerchantConfigInfo/MerchantStaticConfig;", "extraParamsMap", "", SDKConstants.GA_KEY_RESULT_INFO, "Lnet/one97/paytm/nativesdk/instruments/netbanking/modal/ResultInfo;", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/fetchMerchantConfigInfo/MerchantStaticConfig;Ljava/lang/String;Lnet/one97/paytm/nativesdk/instruments/netbanking/modal/ResultInfo;)V", "getMerchantStaticConfig", "()Lnet/one97/paytm/nativesdk/common/model/fetchMerchantConfigInfo/MerchantStaticConfig;", "setMerchantStaticConfig", "(Lnet/one97/paytm/nativesdk/common/model/fetchMerchantConfigInfo/MerchantStaticConfig;)V", "getExtraParamsMap", "()Ljava/lang/String;", "setExtraParamsMap", "(Ljava/lang/String;)V", "getResultInfo", "()Lnet/one97/paytm/nativesdk/instruments/netbanking/modal/ResultInfo;", "setResultInfo", "(Lnet/one97/paytm/nativesdk/instruments/netbanking/modal/ResultInfo;)V", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Body {
    public static final int $stable = 8;

    @SerializedName("extraParamsMap")
    private String extraParamsMap;

    @SerializedName("merchantStaticConfig")
    private MerchantStaticConfig merchantStaticConfig;

    @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
    private ResultInfo resultInfo;

    public Body() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ Body copy$default(Body body, MerchantStaticConfig merchantStaticConfig, String str, ResultInfo resultInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            merchantStaticConfig = body.merchantStaticConfig;
        }
        if ((i10 & 2) != 0) {
            str = body.extraParamsMap;
        }
        if ((i10 & 4) != 0) {
            resultInfo = body.resultInfo;
        }
        return body.copy(merchantStaticConfig, str, resultInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MerchantStaticConfig getMerchantStaticConfig() {
        return this.merchantStaticConfig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExtraParamsMap() {
        return this.extraParamsMap;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public final Body copy(MerchantStaticConfig merchantStaticConfig, String extraParamsMap, ResultInfo resultInfo) {
        return new Body(merchantStaticConfig, extraParamsMap, resultInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Body)) {
            return false;
        }
        Body body = (Body) other;
        return Intrinsics.areEqual(this.merchantStaticConfig, body.merchantStaticConfig) && Intrinsics.areEqual(this.extraParamsMap, body.extraParamsMap) && Intrinsics.areEqual(this.resultInfo, body.resultInfo);
    }

    public final String getExtraParamsMap() {
        return this.extraParamsMap;
    }

    public final MerchantStaticConfig getMerchantStaticConfig() {
        return this.merchantStaticConfig;
    }

    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public int hashCode() {
        MerchantStaticConfig merchantStaticConfig = this.merchantStaticConfig;
        int iHashCode = (merchantStaticConfig == null ? 0 : merchantStaticConfig.hashCode()) * 31;
        String str = this.extraParamsMap;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ResultInfo resultInfo = this.resultInfo;
        return iHashCode2 + (resultInfo != null ? resultInfo.hashCode() : 0);
    }

    public final void setExtraParamsMap(String str) {
        this.extraParamsMap = str;
    }

    public final void setMerchantStaticConfig(MerchantStaticConfig merchantStaticConfig) {
        this.merchantStaticConfig = merchantStaticConfig;
    }

    public final void setResultInfo(ResultInfo resultInfo) {
        this.resultInfo = resultInfo;
    }

    public String toString() {
        return "Body(merchantStaticConfig=" + this.merchantStaticConfig + ", extraParamsMap=" + this.extraParamsMap + ", resultInfo=" + this.resultInfo + ")";
    }

    public Body(MerchantStaticConfig merchantStaticConfig, String str, ResultInfo resultInfo) {
        this.merchantStaticConfig = merchantStaticConfig;
        this.extraParamsMap = str;
        this.resultInfo = resultInfo;
    }

    public /* synthetic */ Body(MerchantStaticConfig merchantStaticConfig, String str, ResultInfo resultInfo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new MerchantStaticConfig(null, null, null, null, null, 31, null) : merchantStaticConfig, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? new ResultInfo() : resultInfo);
    }
}
