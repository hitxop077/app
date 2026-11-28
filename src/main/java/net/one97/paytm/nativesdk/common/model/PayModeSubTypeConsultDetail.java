package net.one97.paytm.nativesdk.common.model;

import Jk.lHPv.dmEsJK;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\u0006HÆ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0006HÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009f\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0016\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0016\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0016\u0010\n\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0016\u0010\r\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0016\u0010\u000e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017¨\u0006<"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/PayModeSubTypeConsultDetail;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", SDKConstants.PAY_METHOD, "", "payModeSubType", "baseTransactionAmount", "Lnet/one97/paytm/nativesdk/common/model/AccountBalance;", "feeAmount", "taxAmount", "totalConvenienceCharges", "totalTransactionAmount", "text", "displayText", "convenienceCharges", "platformCharges", "payModeSubTypeConsultDetails", "", "", "convenienceFeeText", "platformFeeText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/AccountBalance;Lnet/one97/paytm/nativesdk/common/model/AccountBalance;Lnet/one97/paytm/nativesdk/common/model/AccountBalance;Lnet/one97/paytm/nativesdk/common/model/AccountBalance;Lnet/one97/paytm/nativesdk/common/model/AccountBalance;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/AccountBalance;Lnet/one97/paytm/nativesdk/common/model/AccountBalance;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getPayMethod", "()Ljava/lang/String;", "getPayModeSubType", "getBaseTransactionAmount", "()Lnet/one97/paytm/nativesdk/common/model/AccountBalance;", "getFeeAmount", "getTaxAmount", "getTotalConvenienceCharges", "getTotalTransactionAmount", "getText", "getDisplayText", "getConvenienceCharges", "getPlatformCharges", "getPayModeSubTypeConsultDetails", "()Ljava/util/List;", "getConvenienceFeeText", "getPlatformFeeText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayModeSubTypeConsultDetail extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("baseTransactionAmount")
    private final AccountBalance baseTransactionAmount;

    @SerializedName("convenienceCharges")
    private final AccountBalance convenienceCharges;

    @SerializedName("convenienceFeeText")
    private final String convenienceFeeText;

    @SerializedName("displayText")
    private final String displayText;

    @SerializedName("feeAmount")
    private final AccountBalance feeAmount;

    @SerializedName(SDKConstants.PAY_METHOD)
    private final String payMethod;

    @SerializedName("payModeSubType")
    private final String payModeSubType;

    @SerializedName("payModeSubTypeConsultDetails")
    private final List<Object> payModeSubTypeConsultDetails;

    @SerializedName("platformCharges")
    private final AccountBalance platformCharges;

    @SerializedName("platformFeeText")
    private final String platformFeeText;

    @SerializedName("taxAmount")
    private final AccountBalance taxAmount;

    @SerializedName("text")
    private final String text;

    @SerializedName("totalConvenienceCharges")
    private final AccountBalance totalConvenienceCharges;

    @SerializedName("totalTransactionAmount")
    private final AccountBalance totalTransactionAmount;

    public PayModeSubTypeConsultDetail(String payMethod, String payModeSubType, AccountBalance baseTransactionAmount, AccountBalance feeAmount, AccountBalance taxAmount, AccountBalance totalConvenienceCharges, AccountBalance totalTransactionAmount, String text, String displayText, AccountBalance convenienceCharges, AccountBalance platformCharges, List<? extends Object> payModeSubTypeConsultDetails, String str, String str2) {
        Intrinsics.checkNotNullParameter(payMethod, "payMethod");
        Intrinsics.checkNotNullParameter(payModeSubType, "payModeSubType");
        Intrinsics.checkNotNullParameter(baseTransactionAmount, "baseTransactionAmount");
        Intrinsics.checkNotNullParameter(feeAmount, "feeAmount");
        Intrinsics.checkNotNullParameter(taxAmount, "taxAmount");
        Intrinsics.checkNotNullParameter(totalConvenienceCharges, "totalConvenienceCharges");
        Intrinsics.checkNotNullParameter(totalTransactionAmount, "totalTransactionAmount");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        Intrinsics.checkNotNullParameter(convenienceCharges, "convenienceCharges");
        Intrinsics.checkNotNullParameter(platformCharges, "platformCharges");
        Intrinsics.checkNotNullParameter(payModeSubTypeConsultDetails, "payModeSubTypeConsultDetails");
        this.payMethod = payMethod;
        this.payModeSubType = payModeSubType;
        this.baseTransactionAmount = baseTransactionAmount;
        this.feeAmount = feeAmount;
        this.taxAmount = taxAmount;
        this.totalConvenienceCharges = totalConvenienceCharges;
        this.totalTransactionAmount = totalTransactionAmount;
        this.text = text;
        this.displayText = displayText;
        this.convenienceCharges = convenienceCharges;
        this.platformCharges = platformCharges;
        this.payModeSubTypeConsultDetails = payModeSubTypeConsultDetails;
        this.convenienceFeeText = str;
        this.platformFeeText = str2;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPayMethod() {
        return this.payMethod;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final AccountBalance getConvenienceCharges() {
        return this.convenienceCharges;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final AccountBalance getPlatformCharges() {
        return this.platformCharges;
    }

    public final List<Object> component12() {
        return this.payModeSubTypeConsultDetails;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getConvenienceFeeText() {
        return this.convenienceFeeText;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPlatformFeeText() {
        return this.platformFeeText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPayModeSubType() {
        return this.payModeSubType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AccountBalance getBaseTransactionAmount() {
        return this.baseTransactionAmount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AccountBalance getFeeAmount() {
        return this.feeAmount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AccountBalance getTaxAmount() {
        return this.taxAmount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AccountBalance getTotalConvenienceCharges() {
        return this.totalConvenienceCharges;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final AccountBalance getTotalTransactionAmount() {
        return this.totalTransactionAmount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDisplayText() {
        return this.displayText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayModeSubTypeConsultDetail)) {
            return false;
        }
        PayModeSubTypeConsultDetail payModeSubTypeConsultDetail = (PayModeSubTypeConsultDetail) other;
        return Intrinsics.areEqual(this.payMethod, payModeSubTypeConsultDetail.payMethod) && Intrinsics.areEqual(this.payModeSubType, payModeSubTypeConsultDetail.payModeSubType) && Intrinsics.areEqual(this.baseTransactionAmount, payModeSubTypeConsultDetail.baseTransactionAmount) && Intrinsics.areEqual(this.feeAmount, payModeSubTypeConsultDetail.feeAmount) && Intrinsics.areEqual(this.taxAmount, payModeSubTypeConsultDetail.taxAmount) && Intrinsics.areEqual(this.totalConvenienceCharges, payModeSubTypeConsultDetail.totalConvenienceCharges) && Intrinsics.areEqual(this.totalTransactionAmount, payModeSubTypeConsultDetail.totalTransactionAmount) && Intrinsics.areEqual(this.text, payModeSubTypeConsultDetail.text) && Intrinsics.areEqual(this.displayText, payModeSubTypeConsultDetail.displayText) && Intrinsics.areEqual(this.convenienceCharges, payModeSubTypeConsultDetail.convenienceCharges) && Intrinsics.areEqual(this.platformCharges, payModeSubTypeConsultDetail.platformCharges) && Intrinsics.areEqual(this.payModeSubTypeConsultDetails, payModeSubTypeConsultDetail.payModeSubTypeConsultDetails) && Intrinsics.areEqual(this.convenienceFeeText, payModeSubTypeConsultDetail.convenienceFeeText) && Intrinsics.areEqual(this.platformFeeText, payModeSubTypeConsultDetail.platformFeeText);
    }

    public final AccountBalance getBaseTransactionAmount() {
        return this.baseTransactionAmount;
    }

    public final AccountBalance getConvenienceCharges() {
        return this.convenienceCharges;
    }

    public final String getConvenienceFeeText() {
        return this.convenienceFeeText;
    }

    public final String getDisplayText() {
        return this.displayText;
    }

    public final AccountBalance getFeeAmount() {
        return this.feeAmount;
    }

    public final String getPayMethod() {
        return this.payMethod;
    }

    public final String getPayModeSubType() {
        return this.payModeSubType;
    }

    public final List<Object> getPayModeSubTypeConsultDetails() {
        return this.payModeSubTypeConsultDetails;
    }

    public final AccountBalance getPlatformCharges() {
        return this.platformCharges;
    }

    public final String getPlatformFeeText() {
        return this.platformFeeText;
    }

    public final AccountBalance getTaxAmount() {
        return this.taxAmount;
    }

    public final String getText() {
        return this.text;
    }

    public final AccountBalance getTotalConvenienceCharges() {
        return this.totalConvenienceCharges;
    }

    public final AccountBalance getTotalTransactionAmount() {
        return this.totalTransactionAmount;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((this.payMethod.hashCode() * 31) + this.payModeSubType.hashCode()) * 31) + this.baseTransactionAmount.hashCode()) * 31) + this.feeAmount.hashCode()) * 31) + this.taxAmount.hashCode()) * 31) + this.totalConvenienceCharges.hashCode()) * 31) + this.totalTransactionAmount.hashCode()) * 31) + this.text.hashCode()) * 31) + this.displayText.hashCode()) * 31) + this.convenienceCharges.hashCode()) * 31) + this.platformCharges.hashCode()) * 31) + this.payModeSubTypeConsultDetails.hashCode()) * 31;
        String str = this.convenienceFeeText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.platformFeeText;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PayModeSubTypeConsultDetail(payMethod=" + this.payMethod + ", payModeSubType=" + this.payModeSubType + ", baseTransactionAmount=" + this.baseTransactionAmount + ", feeAmount=" + this.feeAmount + ", taxAmount=" + this.taxAmount + ", totalConvenienceCharges=" + this.totalConvenienceCharges + ", totalTransactionAmount=" + this.totalTransactionAmount + ", text=" + this.text + ", displayText=" + this.displayText + ", convenienceCharges=" + this.convenienceCharges + ", platformCharges=" + this.platformCharges + ", payModeSubTypeConsultDetails=" + this.payModeSubTypeConsultDetails + ", convenienceFeeText=" + this.convenienceFeeText + ", platformFeeText=" + this.platformFeeText + ")";
    }

    public final PayModeSubTypeConsultDetail copy(String payMethod, String payModeSubType, AccountBalance baseTransactionAmount, AccountBalance feeAmount, AccountBalance taxAmount, AccountBalance totalConvenienceCharges, AccountBalance totalTransactionAmount, String text, String displayText, AccountBalance convenienceCharges, AccountBalance platformCharges, List<? extends Object> payModeSubTypeConsultDetails, String convenienceFeeText, String platformFeeText) {
        Intrinsics.checkNotNullParameter(payMethod, "payMethod");
        Intrinsics.checkNotNullParameter(payModeSubType, "payModeSubType");
        Intrinsics.checkNotNullParameter(baseTransactionAmount, "baseTransactionAmount");
        Intrinsics.checkNotNullParameter(feeAmount, dmEsJK.FjoHUYQBvshsUz);
        Intrinsics.checkNotNullParameter(taxAmount, "taxAmount");
        Intrinsics.checkNotNullParameter(totalConvenienceCharges, "totalConvenienceCharges");
        Intrinsics.checkNotNullParameter(totalTransactionAmount, "totalTransactionAmount");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        Intrinsics.checkNotNullParameter(convenienceCharges, "convenienceCharges");
        Intrinsics.checkNotNullParameter(platformCharges, "platformCharges");
        Intrinsics.checkNotNullParameter(payModeSubTypeConsultDetails, "payModeSubTypeConsultDetails");
        return new PayModeSubTypeConsultDetail(payMethod, payModeSubType, baseTransactionAmount, feeAmount, taxAmount, totalConvenienceCharges, totalTransactionAmount, text, displayText, convenienceCharges, platformCharges, payModeSubTypeConsultDetails, convenienceFeeText, platformFeeText);
    }
}
