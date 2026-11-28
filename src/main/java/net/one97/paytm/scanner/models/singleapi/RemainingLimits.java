package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003J2\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0004HÖ\u0001R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\r¨\u0006!"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/RemainingLimits;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "limitType", "", "remainingLimit", "", "channelCode", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)V", "getLimitType", "()Ljava/lang/String;", "setLimitType", "(Ljava/lang/String;)V", "getRemainingLimit", "()Ljava/lang/Double;", "setRemainingLimit", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getChannelCode", "setChannelCode", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)Lnet/one97/paytm/scanner/models/singleapi/RemainingLimits;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RemainingLimits extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName("channelCode")
    private String channelCode;

    @SerializedName("limitType")
    private String limitType;

    @SerializedName("remainingLimit")
    private Double remainingLimit;

    public RemainingLimits(String str, Double d10, String str2) {
        this.limitType = str;
        this.remainingLimit = d10;
        this.channelCode = str2;
    }

    public static /* synthetic */ RemainingLimits copy$default(RemainingLimits remainingLimits, String str, Double d10, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = remainingLimits.limitType;
        }
        if ((i10 & 2) != 0) {
            d10 = remainingLimits.remainingLimit;
        }
        if ((i10 & 4) != 0) {
            str2 = remainingLimits.channelCode;
        }
        return remainingLimits.copy(str, d10, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLimitType() {
        return this.limitType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getRemainingLimit() {
        return this.remainingLimit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChannelCode() {
        return this.channelCode;
    }

    public final RemainingLimits copy(String limitType, Double remainingLimit, String channelCode) {
        return new RemainingLimits(limitType, remainingLimit, channelCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemainingLimits)) {
            return false;
        }
        RemainingLimits remainingLimits = (RemainingLimits) other;
        return Intrinsics.areEqual(this.limitType, remainingLimits.limitType) && Intrinsics.areEqual((Object) this.remainingLimit, (Object) remainingLimits.remainingLimit) && Intrinsics.areEqual(this.channelCode, remainingLimits.channelCode);
    }

    public final String getChannelCode() {
        return this.channelCode;
    }

    public final String getLimitType() {
        return this.limitType;
    }

    public final Double getRemainingLimit() {
        return this.remainingLimit;
    }

    public int hashCode() {
        String str = this.limitType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d10 = this.remainingLimit;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str2 = this.channelCode;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setChannelCode(String str) {
        this.channelCode = str;
    }

    public final void setLimitType(String str) {
        this.limitType = str;
    }

    public final void setRemainingLimit(Double d10) {
        this.remainingLimit = d10;
    }

    public String toString() {
        return "RemainingLimits(limitType=" + this.limitType + ", remainingLimit=" + this.remainingLimit + ", channelCode=" + this.channelCode + ")";
    }
}
