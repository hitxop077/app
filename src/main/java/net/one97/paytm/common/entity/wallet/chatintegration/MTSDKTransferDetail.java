package net.one97.paytm.common.entity.wallet.chatintegration;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b-\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B{\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010(\u001a\u00020\u0004HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u007f\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u00020\u0004HÖ\u0001J\t\u00108\u001a\u00020\u0006HÖ\u0001R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R \u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R \u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0016\"\u0004\b\u001f\u0010\u0018R \u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018R \u0010\f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0016\"\u0004\b#\u0010\u0018R \u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0016\"\u0004\b%\u0010\u0018R \u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0016\"\u0004\b'\u0010\u0018¨\u00069"}, d2 = {"Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKTransferDetail;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "transferMode", "", SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID, "", "mobileNumber", "ifsc", "vpa", SDKConstants.KEY_MERCHANT_ID, Constants.EVENTS_BANK_NAME, HicDZW.KEY_ACC_REF_ID, "userType", "maskedAccNo", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTransferMode", "()I", "setTransferMode", "(I)V", "getCustomerId", "()Ljava/lang/String;", "setCustomerId", "(Ljava/lang/String;)V", "getMobileNumber", "setMobileNumber", "getIfsc", "setIfsc", "getVpa", "getMerchantId", "setMerchantId", "getBankName", "setBankName", "getAccRefId", "setAccRefId", "getUserType", "setUserType", "getMaskedAccNo", "setMaskedAccNo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MTSDKTransferDetail extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName(HicDZW.KEY_ACC_REF_ID)
    private String accRefId;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private String bankName;

    @SerializedName(SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID)
    private String customerId;

    @SerializedName("ifsc")
    private String ifsc;

    @SerializedName("maskedAccNo")
    private String maskedAccNo;

    @SerializedName(SDKConstants.KEY_MERCHANT_ID)
    private String merchantId;

    @SerializedName("mobileNumber")
    private String mobileNumber;

    @SerializedName("transferMode")
    private int transferMode;

    @SerializedName("userType")
    private String userType;

    @SerializedName("vpa")
    private final String vpa;

    public /* synthetic */ MTSDKTransferDetail(int i10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : str5, (i11 & 64) != 0 ? null : str6, (i11 & 128) != 0 ? null : str7, (i11 & 256) != 0 ? null : str8, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str9);
    }

    public static /* synthetic */ MTSDKTransferDetail copy$default(MTSDKTransferDetail mTSDKTransferDetail, int i10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = mTSDKTransferDetail.transferMode;
        }
        if ((i11 & 2) != 0) {
            str = mTSDKTransferDetail.customerId;
        }
        if ((i11 & 4) != 0) {
            str2 = mTSDKTransferDetail.mobileNumber;
        }
        if ((i11 & 8) != 0) {
            str3 = mTSDKTransferDetail.ifsc;
        }
        if ((i11 & 16) != 0) {
            str4 = mTSDKTransferDetail.vpa;
        }
        if ((i11 & 32) != 0) {
            str5 = mTSDKTransferDetail.merchantId;
        }
        if ((i11 & 64) != 0) {
            str6 = mTSDKTransferDetail.bankName;
        }
        if ((i11 & 128) != 0) {
            str7 = mTSDKTransferDetail.accRefId;
        }
        if ((i11 & 256) != 0) {
            str8 = mTSDKTransferDetail.userType;
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str9 = mTSDKTransferDetail.maskedAccNo;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str4;
        String str15 = str5;
        return mTSDKTransferDetail.copy(i10, str, str2, str3, str14, str15, str12, str13, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTransferMode() {
        return this.transferMode;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMaskedAccNo() {
        return this.maskedAccNo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCustomerId() {
        return this.customerId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMobileNumber() {
        return this.mobileNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIfsc() {
        return this.ifsc;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVpa() {
        return this.vpa;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMerchantId() {
        return this.merchantId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBankName() {
        return this.bankName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getUserType() {
        return this.userType;
    }

    public final MTSDKTransferDetail copy(int transferMode, String customerId, String mobileNumber, String ifsc, String vpa, String merchantId, String bankName, String accRefId, String userType, String maskedAccNo) {
        return new MTSDKTransferDetail(transferMode, customerId, mobileNumber, ifsc, vpa, merchantId, bankName, accRefId, userType, maskedAccNo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MTSDKTransferDetail)) {
            return false;
        }
        MTSDKTransferDetail mTSDKTransferDetail = (MTSDKTransferDetail) other;
        return this.transferMode == mTSDKTransferDetail.transferMode && Intrinsics.areEqual(this.customerId, mTSDKTransferDetail.customerId) && Intrinsics.areEqual(this.mobileNumber, mTSDKTransferDetail.mobileNumber) && Intrinsics.areEqual(this.ifsc, mTSDKTransferDetail.ifsc) && Intrinsics.areEqual(this.vpa, mTSDKTransferDetail.vpa) && Intrinsics.areEqual(this.merchantId, mTSDKTransferDetail.merchantId) && Intrinsics.areEqual(this.bankName, mTSDKTransferDetail.bankName) && Intrinsics.areEqual(this.accRefId, mTSDKTransferDetail.accRefId) && Intrinsics.areEqual(this.userType, mTSDKTransferDetail.userType) && Intrinsics.areEqual(this.maskedAccNo, mTSDKTransferDetail.maskedAccNo);
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final String getCustomerId() {
        return this.customerId;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final String getMaskedAccNo() {
        return this.maskedAccNo;
    }

    public final String getMerchantId() {
        return this.merchantId;
    }

    public final String getMobileNumber() {
        return this.mobileNumber;
    }

    public final int getTransferMode() {
        return this.transferMode;
    }

    public final String getUserType() {
        return this.userType;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.transferMode) * 31;
        String str = this.customerId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mobileNumber;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ifsc;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.vpa;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.merchantId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.bankName;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.accRefId;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.userType;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.maskedAccNo;
        return iHashCode9 + (str9 != null ? str9.hashCode() : 0);
    }

    public final void setAccRefId(String str) {
        this.accRefId = str;
    }

    public final void setBankName(String str) {
        this.bankName = str;
    }

    public final void setCustomerId(String str) {
        this.customerId = str;
    }

    public final void setIfsc(String str) {
        this.ifsc = str;
    }

    public final void setMaskedAccNo(String str) {
        this.maskedAccNo = str;
    }

    public final void setMerchantId(String str) {
        this.merchantId = str;
    }

    public final void setMobileNumber(String str) {
        this.mobileNumber = str;
    }

    public final void setTransferMode(int i10) {
        this.transferMode = i10;
    }

    public final void setUserType(String str) {
        this.userType = str;
    }

    public String toString() {
        return "MTSDKTransferDetail(transferMode=" + this.transferMode + ", customerId=" + this.customerId + ", mobileNumber=" + this.mobileNumber + ", ifsc=" + this.ifsc + ", vpa=" + this.vpa + ", merchantId=" + this.merchantId + ", bankName=" + this.bankName + ", accRefId=" + this.accRefId + ", userType=" + this.userType + ", maskedAccNo=" + this.maskedAccNo + ")";
    }

    public MTSDKTransferDetail(int i10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.transferMode = i10;
        this.customerId = str;
        this.mobileNumber = str2;
        this.ifsc = str3;
        this.vpa = str4;
        this.merchantId = str5;
        this.bankName = str6;
        this.accRefId = str7;
        this.userType = str8;
        this.maskedAccNo = str9;
    }
}
