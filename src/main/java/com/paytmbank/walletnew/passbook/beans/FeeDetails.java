package com.paytmbank.walletnew.passbook.beans;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0004HÖ\u0001R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR \u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR \u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR \u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000e¨\u0006$"}, d2 = {"Lcom/paytmbank/walletnew/passbook/beans/FeeDetails;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "convenienceFee", "", "totalGstCharge", "totalGstPercentage", "totalFeeAmount", "payAmount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConvenienceFee", "()Ljava/lang/String;", "setConvenienceFee", "(Ljava/lang/String;)V", "getTotalGstCharge", "setTotalGstCharge", "getTotalGstPercentage", "setTotalGstPercentage", "getTotalFeeAmount", "setTotalFeeAmount", "getPayAmount", "setPayAmount", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FeeDetails extends PBNetworkDataModel {

    @SerializedName("convenienceFee")
    private String convenienceFee;

    @SerializedName("payAmount")
    private String payAmount;

    @SerializedName("totalFeeAmount")
    private String totalFeeAmount;

    @SerializedName("totalGstCharge")
    private String totalGstCharge;

    @SerializedName("totalGstPercentage")
    private String totalGstPercentage;

    public FeeDetails() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ FeeDetails copy$default(FeeDetails feeDetails, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = feeDetails.convenienceFee;
        }
        if ((i10 & 2) != 0) {
            str2 = feeDetails.totalGstCharge;
        }
        if ((i10 & 4) != 0) {
            str3 = feeDetails.totalGstPercentage;
        }
        if ((i10 & 8) != 0) {
            str4 = feeDetails.totalFeeAmount;
        }
        if ((i10 & 16) != 0) {
            str5 = feeDetails.payAmount;
        }
        String str6 = str5;
        String str7 = str3;
        return feeDetails.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConvenienceFee() {
        return this.convenienceFee;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTotalGstCharge() {
        return this.totalGstCharge;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTotalGstPercentage() {
        return this.totalGstPercentage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTotalFeeAmount() {
        return this.totalFeeAmount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPayAmount() {
        return this.payAmount;
    }

    public final FeeDetails copy(String convenienceFee, String totalGstCharge, String totalGstPercentage, String totalFeeAmount, String payAmount) {
        return new FeeDetails(convenienceFee, totalGstCharge, totalGstPercentage, totalFeeAmount, payAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeeDetails)) {
            return false;
        }
        FeeDetails feeDetails = (FeeDetails) other;
        return Intrinsics.areEqual(this.convenienceFee, feeDetails.convenienceFee) && Intrinsics.areEqual(this.totalGstCharge, feeDetails.totalGstCharge) && Intrinsics.areEqual(this.totalGstPercentage, feeDetails.totalGstPercentage) && Intrinsics.areEqual(this.totalFeeAmount, feeDetails.totalFeeAmount) && Intrinsics.areEqual(this.payAmount, feeDetails.payAmount);
    }

    public final String getConvenienceFee() {
        return this.convenienceFee;
    }

    public final String getPayAmount() {
        return this.payAmount;
    }

    public final String getTotalFeeAmount() {
        return this.totalFeeAmount;
    }

    public final String getTotalGstCharge() {
        return this.totalGstCharge;
    }

    public final String getTotalGstPercentage() {
        return this.totalGstPercentage;
    }

    public int hashCode() {
        String str = this.convenienceFee;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.totalGstCharge;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.totalGstPercentage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.totalFeeAmount;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.payAmount;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setConvenienceFee(String str) {
        this.convenienceFee = str;
    }

    public final void setPayAmount(String str) {
        this.payAmount = str;
    }

    public final void setTotalFeeAmount(String str) {
        this.totalFeeAmount = str;
    }

    public final void setTotalGstCharge(String str) {
        this.totalGstCharge = str;
    }

    public final void setTotalGstPercentage(String str) {
        this.totalGstPercentage = str;
    }

    public String toString() {
        return "FeeDetails(convenienceFee=" + this.convenienceFee + ", totalGstCharge=" + this.totalGstCharge + ", totalGstPercentage=" + this.totalGstPercentage + ", totalFeeAmount=" + this.totalFeeAmount + ", payAmount=" + this.payAmount + ")";
    }

    public /* synthetic */ FeeDetails(String str, String str2, String str3, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5);
    }

    public FeeDetails(String str, String str2, String str3, String str4, String str5) {
        this.convenienceFee = str;
        this.totalGstCharge = str2;
        this.totalGstPercentage = str3;
        this.totalFeeAmount = str4;
        this.payAmount = str5;
    }
}
