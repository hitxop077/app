package net.one97.paytm.common.entity.busticket;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b.\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016R\u001e\u0010\u000b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R\u001e\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0014\"\u0004\b(\u0010\u0016R\u001e\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0014\"\u0004\b*\u0010\u0016R\u001e\u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010\u0016R\u001e\u0010\u000f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0014\"\u0004\b.\u0010\u0016R\u001e\u0010\u0010\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0014\"\u0004\b0\u0010\u0016¨\u00061"}, d2 = {"Lnet/one97/paytm/common/entity/busticket/CJRBusTransactionModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "amount", "", "message", "paymentMode", "rrn", "issuingBankName", "userCreditExpectedDate", "maskedCardNumber", Constants.EXTRA_BANK_SCHEME, "refundType", "userMobileNo", "maskedVpa", "maskedBankAccountNumber", SDKConstants.PAY_METHOD, "refundAmount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAmount", "()Ljava/lang/String;", "setAmount", "(Ljava/lang/String;)V", "getMessage", "setMessage", "getPaymentMode", "setPaymentMode", "getRrn", "setRrn", "getIssuingBankName", "setIssuingBankName", "getUserCreditExpectedDate", "setUserCreditExpectedDate", "getMaskedCardNumber", "setMaskedCardNumber", "getCardScheme", "setCardScheme", "getRefundType", "setRefundType", "getUserMobileNo", "setUserMobileNo", "getMaskedVpa", "setMaskedVpa", "getMaskedBankAccountNumber", "setMaskedBankAccountNumber", "getPayMethod", "setPayMethod", "getRefundAmount", "setRefundAmount", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRBusTransactionModel implements IJRDataModel {

    @SerializedName("amount")
    private String amount;

    @SerializedName(Constants.EXTRA_BANK_SCHEME)
    private String cardScheme;

    @SerializedName("issuingBankName")
    private String issuingBankName;

    @SerializedName("maskedBankAccountNumber")
    private String maskedBankAccountNumber;

    @SerializedName("maskedCardNumber")
    private String maskedCardNumber;

    @SerializedName("maskedVpa")
    private String maskedVpa;

    @SerializedName("message")
    private String message;

    @SerializedName(SDKConstants.PAY_METHOD)
    private String payMethod;

    @SerializedName(AddMoneyConstants.PPB_PAYMENT_MODE)
    private String paymentMode;

    @SerializedName("refundAmount")
    private String refundAmount;

    @SerializedName("refundType")
    private String refundType;

    @SerializedName("rrn")
    private String rrn;

    @SerializedName("userCreditExpectedDate")
    private String userCreditExpectedDate;

    @SerializedName("userMobileNo")
    private String userMobileNo;

    public CJRBusTransactionModel(String amount, String message, String paymentMode, String rrn, String issuingBankName, String userCreditExpectedDate, String maskedCardNumber, String cardScheme, String refundType, String userMobileNo, String maskedVpa, String maskedBankAccountNumber, String payMethod, String refundAmount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(rrn, "rrn");
        Intrinsics.checkNotNullParameter(issuingBankName, "issuingBankName");
        Intrinsics.checkNotNullParameter(userCreditExpectedDate, "userCreditExpectedDate");
        Intrinsics.checkNotNullParameter(maskedCardNumber, "maskedCardNumber");
        Intrinsics.checkNotNullParameter(cardScheme, "cardScheme");
        Intrinsics.checkNotNullParameter(refundType, "refundType");
        Intrinsics.checkNotNullParameter(userMobileNo, "userMobileNo");
        Intrinsics.checkNotNullParameter(maskedVpa, "maskedVpa");
        Intrinsics.checkNotNullParameter(maskedBankAccountNumber, "maskedBankAccountNumber");
        Intrinsics.checkNotNullParameter(payMethod, "payMethod");
        Intrinsics.checkNotNullParameter(refundAmount, "refundAmount");
        this.amount = amount;
        this.message = message;
        this.paymentMode = paymentMode;
        this.rrn = rrn;
        this.issuingBankName = issuingBankName;
        this.userCreditExpectedDate = userCreditExpectedDate;
        this.maskedCardNumber = maskedCardNumber;
        this.cardScheme = cardScheme;
        this.refundType = refundType;
        this.userMobileNo = userMobileNo;
        this.maskedVpa = maskedVpa;
        this.maskedBankAccountNumber = maskedBankAccountNumber;
        this.payMethod = payMethod;
        this.refundAmount = refundAmount;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getCardScheme() {
        return this.cardScheme;
    }

    public final String getIssuingBankName() {
        return this.issuingBankName;
    }

    public final String getMaskedBankAccountNumber() {
        return this.maskedBankAccountNumber;
    }

    public final String getMaskedCardNumber() {
        return this.maskedCardNumber;
    }

    public final String getMaskedVpa() {
        return this.maskedVpa;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getPayMethod() {
        return this.payMethod;
    }

    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public final String getRefundAmount() {
        return this.refundAmount;
    }

    public final String getRefundType() {
        return this.refundType;
    }

    public final String getRrn() {
        return this.rrn;
    }

    public final String getUserCreditExpectedDate() {
        return this.userCreditExpectedDate;
    }

    public final String getUserMobileNo() {
        return this.userMobileNo;
    }

    public final void setAmount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.amount = str;
    }

    public final void setCardScheme(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cardScheme = str;
    }

    public final void setIssuingBankName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.issuingBankName = str;
    }

    public final void setMaskedBankAccountNumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.maskedBankAccountNumber = str;
    }

    public final void setMaskedCardNumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.maskedCardNumber = str;
    }

    public final void setMaskedVpa(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.maskedVpa = str;
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public final void setPayMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payMethod = str;
    }

    public final void setPaymentMode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.paymentMode = str;
    }

    public final void setRefundAmount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.refundAmount = str;
    }

    public final void setRefundType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.refundType = str;
    }

    public final void setRrn(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rrn = str;
    }

    public final void setUserCreditExpectedDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userCreditExpectedDate = str;
    }

    public final void setUserMobileNo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userMobileNo = str;
    }
}
