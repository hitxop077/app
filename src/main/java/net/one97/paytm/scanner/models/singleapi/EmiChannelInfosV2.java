package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002Bs\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003Ju\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0004HÖ\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0018\u0010\f\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0018\u0010\r\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016¨\u0006,"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/EmiChannelInfosV2;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "planId", "", "tenureId", "interestRate", "ofMonths", "minAmount", "Lnet/one97/paytm/scanner/models/singleapi/MoneyV2;", "maxAmount", "perInstallment", "emiAmount", CJRQRScanResultModel.KEY_TOTAL_AMOUNT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/scanner/models/singleapi/MoneyV2;Lnet/one97/paytm/scanner/models/singleapi/MoneyV2;Ljava/lang/String;Lnet/one97/paytm/scanner/models/singleapi/MoneyV2;Lnet/one97/paytm/scanner/models/singleapi/MoneyV2;)V", "getPlanId", "()Ljava/lang/String;", "getTenureId", "getInterestRate", "getOfMonths", "getMinAmount", "()Lnet/one97/paytm/scanner/models/singleapi/MoneyV2;", "getMaxAmount", "getPerInstallment", "getEmiAmount", "getTotalAmount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EmiChannelInfosV2 extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName("emiAmount")
    private final MoneyV2 emiAmount;

    @SerializedName("interestRate")
    private final String interestRate;

    @SerializedName("maxAmount")
    private final MoneyV2 maxAmount;

    @SerializedName("minAmount")
    private final MoneyV2 minAmount;

    @SerializedName("ofMonths")
    private final String ofMonths;

    @SerializedName("perInstallment")
    private final String perInstallment;

    @SerializedName("planId")
    private final String planId;

    @SerializedName("tenureId")
    private final String tenureId;

    @SerializedName(CJRQRScanResultModel.KEY_TOTAL_AMOUNT)
    private final MoneyV2 totalAmount;

    public EmiChannelInfosV2() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ EmiChannelInfosV2 copy$default(EmiChannelInfosV2 emiChannelInfosV2, String str, String str2, String str3, String str4, MoneyV2 moneyV2, MoneyV2 moneyV3, String str5, MoneyV2 moneyV4, MoneyV2 moneyV5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = emiChannelInfosV2.planId;
        }
        if ((i10 & 2) != 0) {
            str2 = emiChannelInfosV2.tenureId;
        }
        if ((i10 & 4) != 0) {
            str3 = emiChannelInfosV2.interestRate;
        }
        if ((i10 & 8) != 0) {
            str4 = emiChannelInfosV2.ofMonths;
        }
        if ((i10 & 16) != 0) {
            moneyV2 = emiChannelInfosV2.minAmount;
        }
        if ((i10 & 32) != 0) {
            moneyV3 = emiChannelInfosV2.maxAmount;
        }
        if ((i10 & 64) != 0) {
            str5 = emiChannelInfosV2.perInstallment;
        }
        if ((i10 & 128) != 0) {
            moneyV4 = emiChannelInfosV2.emiAmount;
        }
        if ((i10 & 256) != 0) {
            moneyV5 = emiChannelInfosV2.totalAmount;
        }
        MoneyV2 moneyV6 = moneyV4;
        MoneyV2 moneyV7 = moneyV5;
        MoneyV2 moneyV8 = moneyV3;
        String str6 = str5;
        MoneyV2 moneyV9 = moneyV2;
        String str7 = str3;
        return emiChannelInfosV2.copy(str, str2, str7, str4, moneyV9, moneyV8, str6, moneyV6, moneyV7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlanId() {
        return this.planId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTenureId() {
        return this.tenureId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInterestRate() {
        return this.interestRate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOfMonths() {
        return this.ofMonths;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MoneyV2 getMinAmount() {
        return this.minAmount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MoneyV2 getMaxAmount() {
        return this.maxAmount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPerInstallment() {
        return this.perInstallment;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final MoneyV2 getEmiAmount() {
        return this.emiAmount;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final MoneyV2 getTotalAmount() {
        return this.totalAmount;
    }

    public final EmiChannelInfosV2 copy(String planId, String tenureId, String interestRate, String ofMonths, MoneyV2 minAmount, MoneyV2 maxAmount, String perInstallment, MoneyV2 emiAmount, MoneyV2 totalAmount) {
        return new EmiChannelInfosV2(planId, tenureId, interestRate, ofMonths, minAmount, maxAmount, perInstallment, emiAmount, totalAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmiChannelInfosV2)) {
            return false;
        }
        EmiChannelInfosV2 emiChannelInfosV2 = (EmiChannelInfosV2) other;
        return Intrinsics.areEqual(this.planId, emiChannelInfosV2.planId) && Intrinsics.areEqual(this.tenureId, emiChannelInfosV2.tenureId) && Intrinsics.areEqual(this.interestRate, emiChannelInfosV2.interestRate) && Intrinsics.areEqual(this.ofMonths, emiChannelInfosV2.ofMonths) && Intrinsics.areEqual(this.minAmount, emiChannelInfosV2.minAmount) && Intrinsics.areEqual(this.maxAmount, emiChannelInfosV2.maxAmount) && Intrinsics.areEqual(this.perInstallment, emiChannelInfosV2.perInstallment) && Intrinsics.areEqual(this.emiAmount, emiChannelInfosV2.emiAmount) && Intrinsics.areEqual(this.totalAmount, emiChannelInfosV2.totalAmount);
    }

    public final MoneyV2 getEmiAmount() {
        return this.emiAmount;
    }

    public final String getInterestRate() {
        return this.interestRate;
    }

    public final MoneyV2 getMaxAmount() {
        return this.maxAmount;
    }

    public final MoneyV2 getMinAmount() {
        return this.minAmount;
    }

    public final String getOfMonths() {
        return this.ofMonths;
    }

    public final String getPerInstallment() {
        return this.perInstallment;
    }

    public final String getPlanId() {
        return this.planId;
    }

    public final String getTenureId() {
        return this.tenureId;
    }

    public final MoneyV2 getTotalAmount() {
        return this.totalAmount;
    }

    public int hashCode() {
        String str = this.planId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tenureId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.interestRate;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ofMonths;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        MoneyV2 moneyV2 = this.minAmount;
        int iHashCode5 = (iHashCode4 + (moneyV2 == null ? 0 : moneyV2.hashCode())) * 31;
        MoneyV2 moneyV3 = this.maxAmount;
        int iHashCode6 = (iHashCode5 + (moneyV3 == null ? 0 : moneyV3.hashCode())) * 31;
        String str5 = this.perInstallment;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        MoneyV2 moneyV4 = this.emiAmount;
        int iHashCode8 = (iHashCode7 + (moneyV4 == null ? 0 : moneyV4.hashCode())) * 31;
        MoneyV2 moneyV5 = this.totalAmount;
        return iHashCode8 + (moneyV5 != null ? moneyV5.hashCode() : 0);
    }

    public String toString() {
        return "EmiChannelInfosV2(planId=" + this.planId + ", tenureId=" + this.tenureId + ", interestRate=" + this.interestRate + ", ofMonths=" + this.ofMonths + ", minAmount=" + this.minAmount + ", maxAmount=" + this.maxAmount + ", perInstallment=" + this.perInstallment + ", emiAmount=" + this.emiAmount + ", totalAmount=" + this.totalAmount + ")";
    }

    public /* synthetic */ EmiChannelInfosV2(String str, String str2, String str3, String str4, MoneyV2 moneyV2, MoneyV2 moneyV3, String str5, MoneyV2 moneyV4, MoneyV2 moneyV5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : moneyV2, (i10 & 32) != 0 ? null : moneyV3, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : moneyV4, (i10 & 256) != 0 ? null : moneyV5);
    }

    public EmiChannelInfosV2(String str, String str2, String str3, String str4, MoneyV2 moneyV2, MoneyV2 moneyV3, String str5, MoneyV2 moneyV4, MoneyV2 moneyV5) {
        this.planId = str;
        this.tenureId = str2;
        this.interestRate = str3;
        this.ofMonths = str4;
        this.minAmount = moneyV2;
        this.maxAmount = moneyV3;
        this.perInstallment = str5;
        this.emiAmount = moneyV4;
        this.totalAmount = moneyV5;
    }
}
