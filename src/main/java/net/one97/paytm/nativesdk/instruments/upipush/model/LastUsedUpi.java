package net.one97.paytm.nativesdk.instruments.upipush.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b%\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0081\u0001\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0010¨\u0006/"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upipush/model/LastUsedUpi;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "maskedAccountNumber", "", "ifsc", "paymentMode", "senderAccRefId", "senderAccountType", "txnTime", "errorCode", "txnAmount", "txnStatus", HicDZW.KEY_TXN_CATEGORY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMaskedAccountNumber", "()Ljava/lang/String;", "setMaskedAccountNumber", "(Ljava/lang/String;)V", "getIfsc", "setIfsc", "getPaymentMode", "getSenderAccRefId", "getSenderAccountType", "getTxnTime", "getErrorCode", "getTxnAmount", "getTxnStatus", "getTxnCategory", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LastUsedUpi extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("errorCode")
    private final String errorCode;

    @SerializedName("ifscCode")
    private String ifsc;

    @SerializedName("maskedAccountNumber")
    private String maskedAccountNumber;

    @SerializedName("paymentMode")
    private final String paymentMode;

    @SerializedName("senderAccRefId")
    private final String senderAccRefId;

    @SerializedName("senderAccountType")
    private final String senderAccountType;

    @SerializedName("txnAmount")
    private final String txnAmount;

    @SerializedName(HicDZW.KEY_TXN_CATEGORY)
    private final String txnCategory;

    @SerializedName("txnStatus")
    private final String txnStatus;

    @SerializedName("txnTime")
    private final String txnTime;

    public LastUsedUpi() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public static /* synthetic */ LastUsedUpi copy$default(LastUsedUpi lastUsedUpi, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = lastUsedUpi.maskedAccountNumber;
        }
        if ((i10 & 2) != 0) {
            str2 = lastUsedUpi.ifsc;
        }
        if ((i10 & 4) != 0) {
            str3 = lastUsedUpi.paymentMode;
        }
        if ((i10 & 8) != 0) {
            str4 = lastUsedUpi.senderAccRefId;
        }
        if ((i10 & 16) != 0) {
            str5 = lastUsedUpi.senderAccountType;
        }
        if ((i10 & 32) != 0) {
            str6 = lastUsedUpi.txnTime;
        }
        if ((i10 & 64) != 0) {
            str7 = lastUsedUpi.errorCode;
        }
        if ((i10 & 128) != 0) {
            str8 = lastUsedUpi.txnAmount;
        }
        if ((i10 & 256) != 0) {
            str9 = lastUsedUpi.txnStatus;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str10 = lastUsedUpi.txnCategory;
        }
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        return lastUsedUpi.copy(str, str2, str3, str4, str15, str16, str13, str14, str11, str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTxnCategory() {
        return this.txnCategory;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIfsc() {
        return this.ifsc;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPaymentMode() {
        return this.paymentMode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSenderAccRefId() {
        return this.senderAccRefId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSenderAccountType() {
        return this.senderAccountType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTxnTime() {
        return this.txnTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTxnAmount() {
        return this.txnAmount;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTxnStatus() {
        return this.txnStatus;
    }

    public final LastUsedUpi copy(String maskedAccountNumber, String ifsc, String paymentMode, String senderAccRefId, String senderAccountType, String txnTime, String errorCode, String txnAmount, String txnStatus, String txnCategory) {
        return new LastUsedUpi(maskedAccountNumber, ifsc, paymentMode, senderAccRefId, senderAccountType, txnTime, errorCode, txnAmount, txnStatus, txnCategory);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LastUsedUpi)) {
            return false;
        }
        LastUsedUpi lastUsedUpi = (LastUsedUpi) other;
        return Intrinsics.areEqual(this.maskedAccountNumber, lastUsedUpi.maskedAccountNumber) && Intrinsics.areEqual(this.ifsc, lastUsedUpi.ifsc) && Intrinsics.areEqual(this.paymentMode, lastUsedUpi.paymentMode) && Intrinsics.areEqual(this.senderAccRefId, lastUsedUpi.senderAccRefId) && Intrinsics.areEqual(this.senderAccountType, lastUsedUpi.senderAccountType) && Intrinsics.areEqual(this.txnTime, lastUsedUpi.txnTime) && Intrinsics.areEqual(this.errorCode, lastUsedUpi.errorCode) && Intrinsics.areEqual(this.txnAmount, lastUsedUpi.txnAmount) && Intrinsics.areEqual(this.txnStatus, lastUsedUpi.txnStatus) && Intrinsics.areEqual(this.txnCategory, lastUsedUpi.txnCategory);
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public final String getSenderAccRefId() {
        return this.senderAccRefId;
    }

    public final String getSenderAccountType() {
        return this.senderAccountType;
    }

    public final String getTxnAmount() {
        return this.txnAmount;
    }

    public final String getTxnCategory() {
        return this.txnCategory;
    }

    public final String getTxnStatus() {
        return this.txnStatus;
    }

    public final String getTxnTime() {
        return this.txnTime;
    }

    public int hashCode() {
        String str = this.maskedAccountNumber;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ifsc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.paymentMode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.senderAccRefId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.senderAccountType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.txnTime;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.errorCode;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.txnAmount;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.txnStatus;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.txnCategory;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public final void setIfsc(String str) {
        this.ifsc = str;
    }

    public final void setMaskedAccountNumber(String str) {
        this.maskedAccountNumber = str;
    }

    public String toString() {
        return "LastUsedUpi(maskedAccountNumber=" + this.maskedAccountNumber + ", ifsc=" + this.ifsc + ", paymentMode=" + this.paymentMode + ", senderAccRefId=" + this.senderAccRefId + ", senderAccountType=" + this.senderAccountType + ", txnTime=" + this.txnTime + ", errorCode=" + this.errorCode + ", txnAmount=" + this.txnAmount + ", txnStatus=" + this.txnStatus + ", txnCategory=" + this.txnCategory + ")";
    }

    public /* synthetic */ LastUsedUpi(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10);
    }

    public LastUsedUpi(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.maskedAccountNumber = str;
        this.ifsc = str2;
        this.paymentMode = str3;
        this.senderAccRefId = str4;
        this.senderAccountType = str5;
        this.txnTime = str6;
        this.errorCode = str7;
        this.txnAmount = str8;
        this.txnStatus = str9;
        this.txnCategory = str10;
    }
}
