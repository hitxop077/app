package net.one97.paytm.nativesdk.common.model;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.showCode.ShowCodePushModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.TransactionInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b*\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010$J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J´\u0001\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u00108J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u00020\u000fHÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0016R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0016R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0016¨\u0006?"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/PGPostTxnUIModel;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "orderId", "", "merchantName", "merchantVerifiedName", ShowCodePushModel.SCPM_MERCHANT_LOGO_URL, "paymentInstrumentLogoUrl", "amount", "txnTimeStamp", "txnStatus", "txnInfo", "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/TransactionInfo;", "merchantCategory", "paymentCounter", "", "emiAccountNumber", "errorMsg", "paymentModes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/TransactionInfo;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOrderId", "()Ljava/lang/String;", "setOrderId", "(Ljava/lang/String;)V", "getMerchantName", "getMerchantVerifiedName", "getMerchantLogoUrl", "getPaymentInstrumentLogoUrl", "getAmount", "getTxnTimeStamp", "getTxnStatus", "getTxnInfo", "()Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/TransactionInfo;", "getMerchantCategory", "getPaymentCounter", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEmiAccountNumber", "getErrorMsg", "getPaymentModes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/TransactionInfo;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/nativesdk/common/model/PGPostTxnUIModel;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PGPostTxnUIModel extends BaseDataModel {
    public static final int $stable = 8;
    private final String amount;
    private final String emiAccountNumber;
    private final String errorMsg;
    private final String merchantCategory;
    private final String merchantLogoUrl;
    private final String merchantName;
    private final String merchantVerifiedName;
    private String orderId;
    private final Integer paymentCounter;
    private final String paymentInstrumentLogoUrl;
    private final String paymentModes;
    private final TransactionInfo txnInfo;
    private final String txnStatus;
    private final String txnTimeStamp;

    public /* synthetic */ PGPostTxnUIModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, TransactionInfo transactionInfo, String str9, Integer num, String str10, String str11, String str12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, transactionInfo, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str9, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : num, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str10, (i10 & 4096) != 0 ? null : str11, str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMerchantCategory() {
        return this.merchantCategory;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getPaymentCounter() {
        return this.paymentCounter;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getEmiAccountNumber() {
        return this.emiAccountNumber;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPaymentModes() {
        return this.paymentModes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMerchantName() {
        return this.merchantName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMerchantVerifiedName() {
        return this.merchantVerifiedName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMerchantLogoUrl() {
        return this.merchantLogoUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPaymentInstrumentLogoUrl() {
        return this.paymentInstrumentLogoUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTxnTimeStamp() {
        return this.txnTimeStamp;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTxnStatus() {
        return this.txnStatus;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TransactionInfo getTxnInfo() {
        return this.txnInfo;
    }

    public final PGPostTxnUIModel copy(String orderId, String merchantName, String merchantVerifiedName, String merchantLogoUrl, String paymentInstrumentLogoUrl, String amount, String txnTimeStamp, String txnStatus, TransactionInfo txnInfo, String merchantCategory, Integer paymentCounter, String emiAccountNumber, String errorMsg, String paymentModes) {
        Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
        return new PGPostTxnUIModel(orderId, merchantName, merchantVerifiedName, merchantLogoUrl, paymentInstrumentLogoUrl, amount, txnTimeStamp, txnStatus, txnInfo, merchantCategory, paymentCounter, emiAccountNumber, errorMsg, paymentModes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PGPostTxnUIModel)) {
            return false;
        }
        PGPostTxnUIModel pGPostTxnUIModel = (PGPostTxnUIModel) other;
        return Intrinsics.areEqual(this.orderId, pGPostTxnUIModel.orderId) && Intrinsics.areEqual(this.merchantName, pGPostTxnUIModel.merchantName) && Intrinsics.areEqual(this.merchantVerifiedName, pGPostTxnUIModel.merchantVerifiedName) && Intrinsics.areEqual(this.merchantLogoUrl, pGPostTxnUIModel.merchantLogoUrl) && Intrinsics.areEqual(this.paymentInstrumentLogoUrl, pGPostTxnUIModel.paymentInstrumentLogoUrl) && Intrinsics.areEqual(this.amount, pGPostTxnUIModel.amount) && Intrinsics.areEqual(this.txnTimeStamp, pGPostTxnUIModel.txnTimeStamp) && Intrinsics.areEqual(this.txnStatus, pGPostTxnUIModel.txnStatus) && Intrinsics.areEqual(this.txnInfo, pGPostTxnUIModel.txnInfo) && Intrinsics.areEqual(this.merchantCategory, pGPostTxnUIModel.merchantCategory) && Intrinsics.areEqual(this.paymentCounter, pGPostTxnUIModel.paymentCounter) && Intrinsics.areEqual(this.emiAccountNumber, pGPostTxnUIModel.emiAccountNumber) && Intrinsics.areEqual(this.errorMsg, pGPostTxnUIModel.errorMsg) && Intrinsics.areEqual(this.paymentModes, pGPostTxnUIModel.paymentModes);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getEmiAccountNumber() {
        return this.emiAccountNumber;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final String getMerchantCategory() {
        return this.merchantCategory;
    }

    public final String getMerchantLogoUrl() {
        return this.merchantLogoUrl;
    }

    public final String getMerchantName() {
        return this.merchantName;
    }

    public final String getMerchantVerifiedName() {
        return this.merchantVerifiedName;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final Integer getPaymentCounter() {
        return this.paymentCounter;
    }

    public final String getPaymentInstrumentLogoUrl() {
        return this.paymentInstrumentLogoUrl;
    }

    public final String getPaymentModes() {
        return this.paymentModes;
    }

    public final TransactionInfo getTxnInfo() {
        return this.txnInfo;
    }

    public final String getTxnStatus() {
        return this.txnStatus;
    }

    public final String getTxnTimeStamp() {
        return this.txnTimeStamp;
    }

    public int hashCode() {
        String str = this.orderId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.merchantName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.merchantVerifiedName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.merchantLogoUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.paymentInstrumentLogoUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.amount;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.txnTimeStamp;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.txnStatus;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        TransactionInfo transactionInfo = this.txnInfo;
        int iHashCode9 = (iHashCode8 + (transactionInfo == null ? 0 : transactionInfo.hashCode())) * 31;
        String str9 = this.merchantCategory;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num = this.paymentCounter;
        int iHashCode11 = (iHashCode10 + (num == null ? 0 : num.hashCode())) * 31;
        String str10 = this.emiAccountNumber;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.errorMsg;
        return ((iHashCode12 + (str11 != null ? str11.hashCode() : 0)) * 31) + this.paymentModes.hashCode();
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public String toString() {
        return "PGPostTxnUIModel(orderId=" + this.orderId + ", merchantName=" + this.merchantName + ", merchantVerifiedName=" + this.merchantVerifiedName + ", merchantLogoUrl=" + this.merchantLogoUrl + ", paymentInstrumentLogoUrl=" + this.paymentInstrumentLogoUrl + ", amount=" + this.amount + ", txnTimeStamp=" + this.txnTimeStamp + ", txnStatus=" + this.txnStatus + ", txnInfo=" + this.txnInfo + ", merchantCategory=" + this.merchantCategory + ", paymentCounter=" + this.paymentCounter + ", emiAccountNumber=" + this.emiAccountNumber + ", errorMsg=" + this.errorMsg + ", paymentModes=" + this.paymentModes + ")";
    }

    public PGPostTxnUIModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, TransactionInfo transactionInfo, String str9, Integer num, String str10, String str11, String paymentModes) {
        Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
        this.orderId = str;
        this.merchantName = str2;
        this.merchantVerifiedName = str3;
        this.merchantLogoUrl = str4;
        this.paymentInstrumentLogoUrl = str5;
        this.amount = str6;
        this.txnTimeStamp = str7;
        this.txnStatus = str8;
        this.txnInfo = transactionInfo;
        this.merchantCategory = str9;
        this.paymentCounter = num;
        this.emiAccountNumber = str10;
        this.errorMsg = str11;
        this.paymentModes = paymentModes;
    }
}
