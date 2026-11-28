package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/StoreCashRedeemRules;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "percentage", "", "maxPoints", "minOrderAmount", "message", "", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)V", "getPercentage", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getMaxPoints", "getMinOrderAmount", "getMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)Lnet/one97/paytm/nativesdk/common/model/StoreCashRedeemRules;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StoreCashRedeemRules extends BaseDataModel {
    public static final int $stable = 0;

    @SerializedName("maxPoints")
    private final Double maxPoints;

    @SerializedName("message")
    private final String message;

    @SerializedName("minOrderAmount")
    private final Double minOrderAmount;

    @SerializedName("percentage")
    private final Double percentage;

    public StoreCashRedeemRules(Double d10, Double d11, Double d12, String str) {
        this.percentage = d10;
        this.maxPoints = d11;
        this.minOrderAmount = d12;
        this.message = str;
    }

    public static /* synthetic */ StoreCashRedeemRules copy$default(StoreCashRedeemRules storeCashRedeemRules, Double d10, Double d11, Double d12, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = storeCashRedeemRules.percentage;
        }
        if ((i10 & 2) != 0) {
            d11 = storeCashRedeemRules.maxPoints;
        }
        if ((i10 & 4) != 0) {
            d12 = storeCashRedeemRules.minOrderAmount;
        }
        if ((i10 & 8) != 0) {
            str = storeCashRedeemRules.message;
        }
        return storeCashRedeemRules.copy(d10, d11, d12, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getPercentage() {
        return this.percentage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getMaxPoints() {
        return this.maxPoints;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getMinOrderAmount() {
        return this.minOrderAmount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final StoreCashRedeemRules copy(Double percentage, Double maxPoints, Double minOrderAmount, String message) {
        return new StoreCashRedeemRules(percentage, maxPoints, minOrderAmount, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreCashRedeemRules)) {
            return false;
        }
        StoreCashRedeemRules storeCashRedeemRules = (StoreCashRedeemRules) other;
        return Intrinsics.areEqual((Object) this.percentage, (Object) storeCashRedeemRules.percentage) && Intrinsics.areEqual((Object) this.maxPoints, (Object) storeCashRedeemRules.maxPoints) && Intrinsics.areEqual((Object) this.minOrderAmount, (Object) storeCashRedeemRules.minOrderAmount) && Intrinsics.areEqual(this.message, storeCashRedeemRules.message);
    }

    public final Double getMaxPoints() {
        return this.maxPoints;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Double getMinOrderAmount() {
        return this.minOrderAmount;
    }

    public final Double getPercentage() {
        return this.percentage;
    }

    public int hashCode() {
        Double d10 = this.percentage;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        Double d11 = this.maxPoints;
        int iHashCode2 = (iHashCode + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.minOrderAmount;
        int iHashCode3 = (iHashCode2 + (d12 == null ? 0 : d12.hashCode())) * 31;
        String str = this.message;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "StoreCashRedeemRules(percentage=" + this.percentage + ", maxPoints=" + this.maxPoints + ", minOrderAmount=" + this.minOrderAmount + ", message=" + this.message + ")";
    }
}
