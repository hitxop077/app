package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.transaction.Bv3FS, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B[\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000fJd\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0015J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010%R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\"\u001a\u0004\b&\u0010\u000f\"\u0004\b'\u0010%R$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\"\u001a\u0004\b(\u0010\u000f\"\u0004\b)\u0010%R$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\"\u001a\u0004\b*\u0010\u000f\"\u0004\b+\u0010%R$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\"\u001a\u0004\b,\u0010\u000f\"\u0004\b-\u0010%R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010.\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u00101R$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\"\u001a\u0004\b2\u0010\u000f\"\u0004\b3\u0010%¨\u00064"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/Bv3FS;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "", "minLimit", p497q7.SFMiYa.WX_MAX_LIMIT, "upiMaxLimit", "upiRemainingLimit", "alertAmountThreshold", "", "errCode", "upiBioAuthMax", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;)V", "component1", "()Ljava/lang/Double;", "component2", "component3", "component4", "component5", "component6", "()Ljava/lang/String;", "component7", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;)Lnet/one97/paytm/pluginupi/common/model/transaction/Bv3FS;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Double;", "getMinLimit", "setMinLimit", "(Ljava/lang/Double;)V", "getMaxLimit", "setMaxLimit", "getUpiMaxLimit", "setUpiMaxLimit", "getUpiRemainingLimit", "setUpiRemainingLimit", "getAlertAmountThreshold", "setAlertAmountThreshold", "Ljava/lang/String;", "getErrCode", "setErrCode", "(Ljava/lang/String;)V", "getUpiBioAuthMax", "setUpiBioAuthMax", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Limits extends net.one97.paytm.pluginupi.common.model.SFMiYa implements Cloneable {
    public static final int $stable = 8;

    @SerializedName("alertAmountThreshold")
    private Double alertAmountThreshold;

    @SerializedName("errCode")
    private String errCode;

    @SerializedName(p497q7.SFMiYa.WX_MAX_LIMIT)
    private Double maxLimit;

    @SerializedName(alternate = {"minLimit"}, value = "min")
    private Double minLimit;

    @SerializedName("upiBioAuthMax")
    private Double upiBioAuthMax;

    @SerializedName(alternate = {"upiMaxLimit"}, value = "max")
    private Double upiMaxLimit;

    @SerializedName("upiRemainingLimit")
    private Double upiRemainingLimit;

    public Limits() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ Limits copy$default(Limits limits, Double d10, Double d11, Double d12, Double d13, Double d14, String str, Double d15, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = limits.minLimit;
        }
        if ((i10 & 2) != 0) {
            d11 = limits.maxLimit;
        }
        if ((i10 & 4) != 0) {
            d12 = limits.upiMaxLimit;
        }
        if ((i10 & 8) != 0) {
            d13 = limits.upiRemainingLimit;
        }
        if ((i10 & 16) != 0) {
            d14 = limits.alertAmountThreshold;
        }
        if ((i10 & 32) != 0) {
            str = limits.errCode;
        }
        if ((i10 & 64) != 0) {
            d15 = limits.upiBioAuthMax;
        }
        String str2 = str;
        Double d16 = d15;
        Double d17 = d14;
        Double d18 = d12;
        return limits.copy(d10, d11, d18, d13, d17, str2, d16);
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getMinLimit() {
        return this.minLimit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getMaxLimit() {
        return this.maxLimit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getUpiMaxLimit() {
        return this.upiMaxLimit;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getUpiRemainingLimit() {
        return this.upiRemainingLimit;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getAlertAmountThreshold() {
        return this.alertAmountThreshold;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getErrCode() {
        return this.errCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getUpiBioAuthMax() {
        return this.upiBioAuthMax;
    }

    public final Limits copy(Double minLimit, Double maxLimit, Double upiMaxLimit, Double upiRemainingLimit, Double alertAmountThreshold, String errCode, Double upiBioAuthMax) {
        return new Limits(minLimit, maxLimit, upiMaxLimit, upiRemainingLimit, alertAmountThreshold, errCode, upiBioAuthMax);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Limits)) {
            return false;
        }
        Limits limits = (Limits) other;
        return Intrinsics.areEqual((Object) this.minLimit, (Object) limits.minLimit) && Intrinsics.areEqual((Object) this.maxLimit, (Object) limits.maxLimit) && Intrinsics.areEqual((Object) this.upiMaxLimit, (Object) limits.upiMaxLimit) && Intrinsics.areEqual((Object) this.upiRemainingLimit, (Object) limits.upiRemainingLimit) && Intrinsics.areEqual((Object) this.alertAmountThreshold, (Object) limits.alertAmountThreshold) && Intrinsics.areEqual(this.errCode, limits.errCode) && Intrinsics.areEqual((Object) this.upiBioAuthMax, (Object) limits.upiBioAuthMax);
    }

    public final Double getAlertAmountThreshold() {
        return this.alertAmountThreshold;
    }

    public final String getErrCode() {
        return this.errCode;
    }

    public final Double getMaxLimit() {
        return this.maxLimit;
    }

    public final Double getMinLimit() {
        return this.minLimit;
    }

    public final Double getUpiBioAuthMax() {
        return this.upiBioAuthMax;
    }

    public final Double getUpiMaxLimit() {
        return this.upiMaxLimit;
    }

    public final Double getUpiRemainingLimit() {
        return this.upiRemainingLimit;
    }

    public int hashCode() {
        Double d10 = this.minLimit;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        Double d11 = this.maxLimit;
        int iHashCode2 = (iHashCode + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.upiMaxLimit;
        int iHashCode3 = (iHashCode2 + (d12 == null ? 0 : d12.hashCode())) * 31;
        Double d13 = this.upiRemainingLimit;
        int iHashCode4 = (iHashCode3 + (d13 == null ? 0 : d13.hashCode())) * 31;
        Double d14 = this.alertAmountThreshold;
        int iHashCode5 = (iHashCode4 + (d14 == null ? 0 : d14.hashCode())) * 31;
        String str = this.errCode;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        Double d15 = this.upiBioAuthMax;
        return iHashCode6 + (d15 != null ? d15.hashCode() : 0);
    }

    public final void setAlertAmountThreshold(Double d10) {
        this.alertAmountThreshold = d10;
    }

    public final void setErrCode(String str) {
        this.errCode = str;
    }

    public final void setMaxLimit(Double d10) {
        this.maxLimit = d10;
    }

    public final void setMinLimit(Double d10) {
        this.minLimit = d10;
    }

    public final void setUpiBioAuthMax(Double d10) {
        this.upiBioAuthMax = d10;
    }

    public final void setUpiMaxLimit(Double d10) {
        this.upiMaxLimit = d10;
    }

    public final void setUpiRemainingLimit(Double d10) {
        this.upiRemainingLimit = d10;
    }

    public String toString() {
        return "Limits(minLimit=" + this.minLimit + ", maxLimit=" + this.maxLimit + ", upiMaxLimit=" + this.upiMaxLimit + ", upiRemainingLimit=" + this.upiRemainingLimit + ", alertAmountThreshold=" + this.alertAmountThreshold + ", errCode=" + this.errCode + ", upiBioAuthMax=" + this.upiBioAuthMax + ")";
    }

    public /* synthetic */ Limits(Double d10, Double d11, Double d12, Double d13, Double d14, String str, Double d15, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : d10, (i10 & 2) != 0 ? null : d11, (i10 & 4) != 0 ? null : d12, (i10 & 8) != 0 ? null : d13, (i10 & 16) != 0 ? null : d14, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : d15);
    }

    public Limits(Double d10, Double d11, Double d12, Double d13, Double d14, String str, Double d15) {
        this.minLimit = d10;
        this.maxLimit = d11;
        this.upiMaxLimit = d12;
        this.upiRemainingLimit = d13;
        this.alertAmountThreshold = d14;
        this.errCode = str;
        this.upiBioAuthMax = d15;
    }
}
