package net.one97.paytm.nativesdk.common.model;

import Jk.lHPv.dmEsJK;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003JJ\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0011\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006$"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/StoreCashBalanceInfo;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "availablePoints", "", "availableAmount", "Lnet/one97/paytm/nativesdk/common/model/StoreCashAmount;", "conversionRatio", "redeemDetails", "Lnet/one97/paytm/nativesdk/common/model/StoreCashRedeemDetails;", "issuanceDetails", "<init>", "(Ljava/lang/Double;Lnet/one97/paytm/nativesdk/common/model/StoreCashAmount;Ljava/lang/Double;Lnet/one97/paytm/nativesdk/common/model/StoreCashRedeemDetails;Lnet/one97/paytm/nativesdk/common/model/StoreCashRedeemDetails;)V", "getAvailablePoints", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getAvailableAmount", "()Lnet/one97/paytm/nativesdk/common/model/StoreCashAmount;", "getConversionRatio", "getRedeemDetails", "()Lnet/one97/paytm/nativesdk/common/model/StoreCashRedeemDetails;", "getIssuanceDetails", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Double;Lnet/one97/paytm/nativesdk/common/model/StoreCashAmount;Ljava/lang/Double;Lnet/one97/paytm/nativesdk/common/model/StoreCashRedeemDetails;Lnet/one97/paytm/nativesdk/common/model/StoreCashRedeemDetails;)Lnet/one97/paytm/nativesdk/common/model/StoreCashBalanceInfo;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StoreCashBalanceInfo extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("availableAmount")
    private final StoreCashAmount availableAmount;

    @SerializedName("availablePoints")
    private final Double availablePoints;

    @SerializedName("conversionRatio")
    private final Double conversionRatio;

    @SerializedName("issuanceDetails")
    private final StoreCashRedeemDetails issuanceDetails;

    @SerializedName("redeemDetails")
    private final StoreCashRedeemDetails redeemDetails;

    public StoreCashBalanceInfo(Double d10, StoreCashAmount storeCashAmount, Double d11, StoreCashRedeemDetails storeCashRedeemDetails, StoreCashRedeemDetails storeCashRedeemDetails2) {
        this.availablePoints = d10;
        this.availableAmount = storeCashAmount;
        this.conversionRatio = d11;
        this.redeemDetails = storeCashRedeemDetails;
        this.issuanceDetails = storeCashRedeemDetails2;
    }

    public static /* synthetic */ StoreCashBalanceInfo copy$default(StoreCashBalanceInfo storeCashBalanceInfo, Double d10, StoreCashAmount storeCashAmount, Double d11, StoreCashRedeemDetails storeCashRedeemDetails, StoreCashRedeemDetails storeCashRedeemDetails2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = storeCashBalanceInfo.availablePoints;
        }
        if ((i10 & 2) != 0) {
            storeCashAmount = storeCashBalanceInfo.availableAmount;
        }
        if ((i10 & 4) != 0) {
            d11 = storeCashBalanceInfo.conversionRatio;
        }
        if ((i10 & 8) != 0) {
            storeCashRedeemDetails = storeCashBalanceInfo.redeemDetails;
        }
        if ((i10 & 16) != 0) {
            storeCashRedeemDetails2 = storeCashBalanceInfo.issuanceDetails;
        }
        StoreCashRedeemDetails storeCashRedeemDetails3 = storeCashRedeemDetails2;
        Double d12 = d11;
        return storeCashBalanceInfo.copy(d10, storeCashAmount, d12, storeCashRedeemDetails, storeCashRedeemDetails3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getAvailablePoints() {
        return this.availablePoints;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StoreCashAmount getAvailableAmount() {
        return this.availableAmount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getConversionRatio() {
        return this.conversionRatio;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final StoreCashRedeemDetails getRedeemDetails() {
        return this.redeemDetails;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final StoreCashRedeemDetails getIssuanceDetails() {
        return this.issuanceDetails;
    }

    public final StoreCashBalanceInfo copy(Double availablePoints, StoreCashAmount availableAmount, Double conversionRatio, StoreCashRedeemDetails redeemDetails, StoreCashRedeemDetails issuanceDetails) {
        return new StoreCashBalanceInfo(availablePoints, availableAmount, conversionRatio, redeemDetails, issuanceDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreCashBalanceInfo)) {
            return false;
        }
        StoreCashBalanceInfo storeCashBalanceInfo = (StoreCashBalanceInfo) other;
        return Intrinsics.areEqual((Object) this.availablePoints, (Object) storeCashBalanceInfo.availablePoints) && Intrinsics.areEqual(this.availableAmount, storeCashBalanceInfo.availableAmount) && Intrinsics.areEqual((Object) this.conversionRatio, (Object) storeCashBalanceInfo.conversionRatio) && Intrinsics.areEqual(this.redeemDetails, storeCashBalanceInfo.redeemDetails) && Intrinsics.areEqual(this.issuanceDetails, storeCashBalanceInfo.issuanceDetails);
    }

    public final StoreCashAmount getAvailableAmount() {
        return this.availableAmount;
    }

    public final Double getAvailablePoints() {
        return this.availablePoints;
    }

    public final Double getConversionRatio() {
        return this.conversionRatio;
    }

    public final StoreCashRedeemDetails getIssuanceDetails() {
        return this.issuanceDetails;
    }

    public final StoreCashRedeemDetails getRedeemDetails() {
        return this.redeemDetails;
    }

    public int hashCode() {
        Double d10 = this.availablePoints;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        StoreCashAmount storeCashAmount = this.availableAmount;
        int iHashCode2 = (iHashCode + (storeCashAmount == null ? 0 : storeCashAmount.hashCode())) * 31;
        Double d11 = this.conversionRatio;
        int iHashCode3 = (iHashCode2 + (d11 == null ? 0 : d11.hashCode())) * 31;
        StoreCashRedeemDetails storeCashRedeemDetails = this.redeemDetails;
        int iHashCode4 = (iHashCode3 + (storeCashRedeemDetails == null ? 0 : storeCashRedeemDetails.hashCode())) * 31;
        StoreCashRedeemDetails storeCashRedeemDetails2 = this.issuanceDetails;
        return iHashCode4 + (storeCashRedeemDetails2 != null ? storeCashRedeemDetails2.hashCode() : 0);
    }

    public String toString() {
        return "StoreCashBalanceInfo(availablePoints=" + this.availablePoints + ", availableAmount=" + this.availableAmount + ", conversionRatio=" + this.conversionRatio + ", redeemDetails=" + this.redeemDetails + dmEsJK.yqbOooEE + this.issuanceDetails + ")";
    }
}
