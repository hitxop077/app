package net.one97.paytm.nativesdk.paymethods.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b7\b\u0007\u0018\u00002\u00020\u0001Bß\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001d\"\u0004\b'\u0010\u001fR \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010\u001fR \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001d\"\u0004\b+\u0010\u001fR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R \u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R \u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001d\"\u0004\b5\u0010\u001fR \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010>\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010>\u001a\u0004\b?\u0010;\"\u0004\b@\u0010=R \u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR \u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u001d\"\u0004\bE\u0010\u001fR \u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u001d\"\u0004\bG\u0010\u001fR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u001d\"\u0004\bI\u0010\u001fR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u001d\"\u0004\bK\u0010\u001f¨\u0006L"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/UpiCheckStatusResponse;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "txnStatus", "", "txnId", "amount", "rrn", "rc", SFAsyncDataSourceManager.DESTINATION_HEADER, "iconImageURL", "payerDetails", "Lnet/one97/paytm/nativesdk/paymethods/model/PayerDetails;", "payeeDetails", "Lnet/one97/paytm/nativesdk/paymethods/model/PayeeDetails;", "mid", "txnMetaInfo", "Lnet/one97/paytm/nativesdk/paymethods/model/TxnMetaInfo;", "referralFlag", "", "displayNewScreen", "bottomSheet", "Lnet/one97/paytm/nativesdk/paymethods/model/BottomSheet;", "isRetryableTxn", "requestId", "defaultMessage", "customErrorTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/paymethods/model/PayerDetails;Lnet/one97/paytm/nativesdk/paymethods/model/PayeeDetails;Ljava/lang/String;Lnet/one97/paytm/nativesdk/paymethods/model/TxnMetaInfo;Ljava/lang/Boolean;Ljava/lang/Boolean;Lnet/one97/paytm/nativesdk/paymethods/model/BottomSheet;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTxnStatus", "()Ljava/lang/String;", "setTxnStatus", "(Ljava/lang/String;)V", "getTxnId", "setTxnId", "getAmount", "setAmount", "getRrn", "setRrn", "getRc", "setRc", "getHeader", "setHeader", "getIconImageURL", "setIconImageURL", "getPayerDetails", "()Lnet/one97/paytm/nativesdk/paymethods/model/PayerDetails;", "setPayerDetails", "(Lnet/one97/paytm/nativesdk/paymethods/model/PayerDetails;)V", "getPayeeDetails", "()Lnet/one97/paytm/nativesdk/paymethods/model/PayeeDetails;", "setPayeeDetails", "(Lnet/one97/paytm/nativesdk/paymethods/model/PayeeDetails;)V", "getMid", "setMid", "getTxnMetaInfo", "()Lnet/one97/paytm/nativesdk/paymethods/model/TxnMetaInfo;", "setTxnMetaInfo", "(Lnet/one97/paytm/nativesdk/paymethods/model/TxnMetaInfo;)V", "getReferralFlag", "()Ljava/lang/Boolean;", "setReferralFlag", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getDisplayNewScreen", "setDisplayNewScreen", "getBottomSheet", "()Lnet/one97/paytm/nativesdk/paymethods/model/BottomSheet;", "setBottomSheet", "(Lnet/one97/paytm/nativesdk/paymethods/model/BottomSheet;)V", "setRetryableTxn", "getRequestId", "setRequestId", "getDefaultMessage", "setDefaultMessage", "getCustomErrorTitle", "setCustomErrorTitle", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiCheckStatusResponse extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("amount")
    private String amount;

    @SerializedName("bottomSheet")
    private BottomSheet bottomSheet;
    private transient String customErrorTitle;
    private String defaultMessage;

    @SerializedName("displayNewScreen")
    private Boolean displayNewScreen;

    @SerializedName(SFAsyncDataSourceManager.DESTINATION_HEADER)
    private String header;

    @SerializedName("iconImageURL")
    private String iconImageURL;

    @SerializedName("isRetryableTxn")
    private String isRetryableTxn;

    @SerializedName("mid")
    private String mid;

    @SerializedName("payeeDetails")
    private PayeeDetails payeeDetails;

    @SerializedName("payerDetails")
    private PayerDetails payerDetails;

    @SerializedName("rc")
    private String rc;

    @SerializedName("referralFlag")
    private Boolean referralFlag;

    @SerializedName("requestId")
    private String requestId;

    @SerializedName("rrn")
    private String rrn;

    @SerializedName("txnId")
    private String txnId;

    @SerializedName("txnMetaInfo")
    private TxnMetaInfo txnMetaInfo;

    @SerializedName("txnStatus")
    private String txnStatus;

    public UpiCheckStatusResponse() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final BottomSheet getBottomSheet() {
        return this.bottomSheet;
    }

    public final String getCustomErrorTitle() {
        return this.customErrorTitle;
    }

    public final String getDefaultMessage() {
        return this.defaultMessage;
    }

    public final Boolean getDisplayNewScreen() {
        return this.displayNewScreen;
    }

    public final String getHeader() {
        return this.header;
    }

    public final String getIconImageURL() {
        return this.iconImageURL;
    }

    public final String getMid() {
        return this.mid;
    }

    public final PayeeDetails getPayeeDetails() {
        return this.payeeDetails;
    }

    public final PayerDetails getPayerDetails() {
        return this.payerDetails;
    }

    public final String getRc() {
        return this.rc;
    }

    public final Boolean getReferralFlag() {
        return this.referralFlag;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getRrn() {
        return this.rrn;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public final TxnMetaInfo getTxnMetaInfo() {
        return this.txnMetaInfo;
    }

    public final String getTxnStatus() {
        return this.txnStatus;
    }

    /* JADX INFO: renamed from: isRetryableTxn, reason: from getter */
    public final String getIsRetryableTxn() {
        return this.isRetryableTxn;
    }

    public final void setAmount(String str) {
        this.amount = str;
    }

    public final void setBottomSheet(BottomSheet bottomSheet) {
        this.bottomSheet = bottomSheet;
    }

    public final void setCustomErrorTitle(String str) {
        this.customErrorTitle = str;
    }

    public final void setDefaultMessage(String str) {
        this.defaultMessage = str;
    }

    public final void setDisplayNewScreen(Boolean bool) {
        this.displayNewScreen = bool;
    }

    public final void setHeader(String str) {
        this.header = str;
    }

    public final void setIconImageURL(String str) {
        this.iconImageURL = str;
    }

    public final void setMid(String str) {
        this.mid = str;
    }

    public final void setPayeeDetails(PayeeDetails payeeDetails) {
        this.payeeDetails = payeeDetails;
    }

    public final void setPayerDetails(PayerDetails payerDetails) {
        this.payerDetails = payerDetails;
    }

    public final void setRc(String str) {
        this.rc = str;
    }

    public final void setReferralFlag(Boolean bool) {
        this.referralFlag = bool;
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final void setRetryableTxn(String str) {
        this.isRetryableTxn = str;
    }

    public final void setRrn(String str) {
        this.rrn = str;
    }

    public final void setTxnId(String str) {
        this.txnId = str;
    }

    public final void setTxnMetaInfo(TxnMetaInfo txnMetaInfo) {
        this.txnMetaInfo = txnMetaInfo;
    }

    public final void setTxnStatus(String str) {
        this.txnStatus = str;
    }

    public /* synthetic */ UpiCheckStatusResponse(String str, String str2, String str3, String str4, String str5, String str6, String str7, PayerDetails payerDetails, PayeeDetails payeeDetails, String str8, TxnMetaInfo txnMetaInfo, Boolean bool, Boolean bool2, BottomSheet bottomSheet, String str9, String str10, String str11, String str12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : payerDetails, (i10 & 256) != 0 ? null : payeeDetails, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str8, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : txnMetaInfo, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? Boolean.FALSE : bool, (i10 & 4096) != 0 ? Boolean.FALSE : bool2, (i10 & 8192) != 0 ? null : bottomSheet, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str9, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str10, (i10 & 65536) != 0 ? null : str11, (i10 & 131072) != 0 ? null : str12);
    }

    public UpiCheckStatusResponse(String str, String str2, String str3, String str4, String str5, String str6, String str7, PayerDetails payerDetails, PayeeDetails payeeDetails, String str8, TxnMetaInfo txnMetaInfo, Boolean bool, Boolean bool2, BottomSheet bottomSheet, String str9, String str10, String str11, String str12) {
        this.txnStatus = str;
        this.txnId = str2;
        this.amount = str3;
        this.rrn = str4;
        this.rc = str5;
        this.header = str6;
        this.iconImageURL = str7;
        this.payerDetails = payerDetails;
        this.payeeDetails = payeeDetails;
        this.mid = str8;
        this.txnMetaInfo = txnMetaInfo;
        this.referralFlag = bool;
        this.displayNewScreen = bool2;
        this.bottomSheet = bottomSheet;
        this.isRetryableTxn = str9;
        this.requestId = str10;
        this.defaultMessage = str11;
        this.customErrorTitle = str12;
    }
}
