package p653vc;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b3\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B·\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0017\u001a\u0004\b'\u0010\u0019\"\u0004\b(\u0010\u001bR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0017\u001a\u0004\b.\u0010\u0019\"\u0004\b/\u0010\u001bR$\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0017\u001a\u0004\b0\u0010\u0019\"\u0004\b1\u0010\u001bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b2\u0010\u0019\"\u0004\b3\u0010\u001bR$\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b4\u0010\u0019\"\u0004\b5\u0010\u001bR$\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b6\u0010\u0019\"\u0004\b7\u0010\u001bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b8\u0010\u0019\"\u0004\b9\u0010\u001bR\"\u0010\u0013\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b:\u0010\u0019\"\u0004\b;\u0010\u001bR\"\u0010\u0014\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b<\u0010\u0019\"\u0004\b=\u0010\u001b¨\u0006>"}, d2 = {"Lvc/N1vNRFSd;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "accountingAmount", "accountingTimestamp", "accountingType", "activeBalance", "Lvc/LNd998w;", "extendInfo", "orderId", "", "successful", TxnTagBottomSheetV3.TRANSACTION_TYPE, SDKConstants.KEY_MERCHANT_ID, "expiryTime", "formattedTxnTime", "redemptionText", "txnDate", "formattedAmountText", "formattedActiveBalanceText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvc/LNd998w;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getAccountingAmount", "()Ljava/lang/String;", "setAccountingAmount", "(Ljava/lang/String;)V", "getAccountingTimestamp", "setAccountingTimestamp", "getAccountingType", "setAccountingType", "getActiveBalance", "setActiveBalance", "Lvc/LNd998w;", "getExtendInfo", "()Lvc/LNd998w;", "setExtendInfo", "(Lvc/LNd998w;)V", "getOrderId", "setOrderId", "Ljava/lang/Boolean;", "getSuccessful", "()Ljava/lang/Boolean;", "setSuccessful", "(Ljava/lang/Boolean;)V", "getTransactionType", "setTransactionType", "getMerchantId", "setMerchantId", "getExpiryTime", "setExpiryTime", "getFormattedTxnTime", "setFormattedTxnTime", "getRedemptionText", "setRedemptionText", "getTxnDate", "setTxnDate", "getFormattedAmountText", "setFormattedAmountText", "getFormattedActiveBalanceText", "setFormattedActiveBalanceText", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class N1vNRFSd extends IJRPaytmDataModel implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("accountingAmount")
    private String accountingAmount;

    @SerializedName("accountingTimestamp")
    private String accountingTimestamp;

    @SerializedName("accountingType")
    private String accountingType;

    @SerializedName("activeBalance")
    private String activeBalance;

    @SerializedName("expiryTime")
    private String expiryTime;

    @SerializedName("extendInfo")
    private LNd998w extendInfo;

    @SerializedName("formattedActiveBalanceText")
    private String formattedActiveBalanceText;

    @SerializedName("formattedAmountText")
    private String formattedAmountText;

    @SerializedName("formattedTxnTime")
    private String formattedTxnTime;

    @SerializedName(SDKConstants.KEY_MERCHANT_ID)
    private String merchantId;

    @SerializedName("orderId")
    private String orderId;

    @SerializedName("redemptionText")
    private String redemptionText;

    @SerializedName("successful")
    private Boolean successful;

    @SerializedName(TxnTagBottomSheetV3.TRANSACTION_TYPE)
    private String transactionType;

    @SerializedName("txnDate")
    private String txnDate;

    public N1vNRFSd() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }

    public final String getAccountingAmount() {
        return this.accountingAmount;
    }

    public final String getAccountingTimestamp() {
        return this.accountingTimestamp;
    }

    public final String getAccountingType() {
        return this.accountingType;
    }

    public final String getActiveBalance() {
        return this.activeBalance;
    }

    public final String getExpiryTime() {
        return this.expiryTime;
    }

    public final LNd998w getExtendInfo() {
        return this.extendInfo;
    }

    public final String getFormattedActiveBalanceText() {
        return this.formattedActiveBalanceText;
    }

    public final String getFormattedAmountText() {
        return this.formattedAmountText;
    }

    public final String getFormattedTxnTime() {
        return this.formattedTxnTime;
    }

    public final String getMerchantId() {
        return this.merchantId;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getRedemptionText() {
        return this.redemptionText;
    }

    public final Boolean getSuccessful() {
        return this.successful;
    }

    public final String getTransactionType() {
        return this.transactionType;
    }

    public String getTxnDate() {
        return this.txnDate;
    }

    public final void setAccountingAmount(String str) {
        this.accountingAmount = str;
    }

    public final void setAccountingTimestamp(String str) {
        this.accountingTimestamp = str;
    }

    public final void setAccountingType(String str) {
        this.accountingType = str;
    }

    public final void setActiveBalance(String str) {
        this.activeBalance = str;
    }

    public final void setExpiryTime(String str) {
        this.expiryTime = str;
    }

    public final void setExtendInfo(LNd998w lNd998w) {
        this.extendInfo = lNd998w;
    }

    public final void setFormattedActiveBalanceText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formattedActiveBalanceText = str;
    }

    public final void setFormattedAmountText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formattedAmountText = str;
    }

    public final void setFormattedTxnTime(String str) {
        this.formattedTxnTime = str;
    }

    public final void setMerchantId(String str) {
        this.merchantId = str;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public final void setRedemptionText(String str) {
        this.redemptionText = str;
    }

    public final void setSuccessful(Boolean bool) {
        this.successful = bool;
    }

    public final void setTransactionType(String str) {
        this.transactionType = str;
    }

    public void setTxnDate(String str) {
        this.txnDate = str;
    }

    public /* synthetic */ N1vNRFSd(String str, String str2, String str3, String str4, LNd998w lNd998w, String str5, Boolean bool, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : lNd998w, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : bool, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : str7, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str8, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str9, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str10, (i10 & 4096) == 0 ? str11 : null, (i10 & 8192) != 0 ? "" : str12, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? "" : str13);
    }

    public N1vNRFSd(String str, String str2, String str3, String str4, LNd998w lNd998w, String str5, Boolean bool, String str6, String str7, String str8, String str9, String str10, String str11, String formattedAmountText, String formattedActiveBalanceText) {
        Intrinsics.checkNotNullParameter(formattedAmountText, "formattedAmountText");
        Intrinsics.checkNotNullParameter(formattedActiveBalanceText, "formattedActiveBalanceText");
        this.accountingAmount = str;
        this.accountingTimestamp = str2;
        this.accountingType = str3;
        this.activeBalance = str4;
        this.extendInfo = lNd998w;
        this.orderId = str5;
        this.successful = bool;
        this.transactionType = str6;
        this.merchantId = str7;
        this.expiryTime = str8;
        this.formattedTxnTime = str9;
        this.redemptionText = str10;
        this.txnDate = str11;
        this.formattedAmountText = formattedAmountText;
        this.formattedActiveBalanceText = formattedActiveBalanceText;
    }
}
