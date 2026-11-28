package p604to;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.transaction.Limits;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 extends SFMiYa implements Cloneable {
    private Double alertAmountThreshold;
    private String errCode;
    private Double maxLimit;
    private Double minLimit;
    private Double upiBioAuthMax;
    private Double upiMaxLimit;
    private Double upiRemainingLimit;

    public RFQ3AA8() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ RFQ3AA8 copy$default(RFQ3AA8 rfq3aa8, Double d10, Double d11, Double d12, Double d13, Double d14, String str, Double d15, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = rfq3aa8.minLimit;
        }
        if ((i10 & 2) != 0) {
            d11 = rfq3aa8.maxLimit;
        }
        if ((i10 & 4) != 0) {
            d12 = rfq3aa8.upiMaxLimit;
        }
        if ((i10 & 8) != 0) {
            d13 = rfq3aa8.upiRemainingLimit;
        }
        if ((i10 & 16) != 0) {
            d14 = rfq3aa8.alertAmountThreshold;
        }
        if ((i10 & 32) != 0) {
            str = rfq3aa8.errCode;
        }
        if ((i10 & 64) != 0) {
            d15 = rfq3aa8.upiBioAuthMax;
        }
        String str2 = str;
        Double d16 = d15;
        Double d17 = d14;
        Double d18 = d12;
        return rfq3aa8.copy(d10, d11, d18, d13, d17, str2, d16);
    }

    public Object clone() {
        return super.clone();
    }

    public final Double component1() {
        return this.minLimit;
    }

    public final Double component2() {
        return this.maxLimit;
    }

    public final Double component3() {
        return this.upiMaxLimit;
    }

    public final Double component4() {
        return this.upiRemainingLimit;
    }

    public final Double component5() {
        return this.alertAmountThreshold;
    }

    public final String component6() {
        return this.errCode;
    }

    public final Double component7() {
        return this.upiBioAuthMax;
    }

    public final RFQ3AA8 copy(Double d10, Double d11, Double d12, Double d13, Double d14, String str, Double d15) {
        return new RFQ3AA8(d10, d11, d12, d13, d14, str, d15);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual((Object) this.minLimit, (Object) rfq3aa8.minLimit) && Intrinsics.areEqual((Object) this.maxLimit, (Object) rfq3aa8.maxLimit) && Intrinsics.areEqual((Object) this.upiMaxLimit, (Object) rfq3aa8.upiMaxLimit) && Intrinsics.areEqual((Object) this.upiRemainingLimit, (Object) rfq3aa8.upiRemainingLimit) && Intrinsics.areEqual((Object) this.alertAmountThreshold, (Object) rfq3aa8.alertAmountThreshold) && Intrinsics.areEqual(this.errCode, rfq3aa8.errCode) && Intrinsics.areEqual((Object) this.upiBioAuthMax, (Object) rfq3aa8.upiBioAuthMax);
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
        return "LimitsModel(minLimit=" + this.minLimit + ", maxLimit=" + this.maxLimit + ", upiMaxLimit=" + this.upiMaxLimit + ", upiRemainingLimit=" + this.upiRemainingLimit + ", alertAmountThreshold=" + this.alertAmountThreshold + ", errCode=" + this.errCode + ", upiBioAuthMax=" + this.upiBioAuthMax + ")";
    }

    public /* synthetic */ RFQ3AA8(Double d10, Double d11, Double d12, Double d13, Double d14, String str, Double d15, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : d10, (i10 & 2) != 0 ? null : d11, (i10 & 4) != 0 ? null : d12, (i10 & 8) != 0 ? null : d13, (i10 & 16) != 0 ? null : d14, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : d15);
    }

    public RFQ3AA8(Double d10, Double d11, Double d12, Double d13, Double d14, String str, Double d15) {
        this.minLimit = d10;
        this.maxLimit = d11;
        this.upiMaxLimit = d12;
        this.upiRemainingLimit = d13;
        this.alertAmountThreshold = d14;
        this.errCode = str;
        this.upiBioAuthMax = d15;
    }

    public RFQ3AA8(Limits limits) {
        this(limits != null ? limits.getMinLimit() : null, limits != null ? limits.getMaxLimit() : null, limits != null ? limits.getUpiMaxLimit() : null, limits != null ? limits.getUpiRemainingLimit() : null, limits != null ? limits.getAlertAmountThreshold() : null, limits != null ? limits.getErrCode() : null, limits != null ? limits.getUpiBioAuthMax() : null);
    }
}
