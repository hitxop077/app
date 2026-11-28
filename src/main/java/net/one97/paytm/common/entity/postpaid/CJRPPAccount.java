package net.one97.paytm.common.entity.postpaid;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\nR\"\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR \u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\b\"\u0004\b!\u0010\nR \u0010\"\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\b\"\u0004\b$\u0010\nR \u0010%\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\b\"\u0004\b'\u0010\nR \u0010(\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R \u0010.\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\b\"\u0004\b0\u0010\nR\"\u00101\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b2\u0010\u0018\"\u0004\b3\u0010\u001aR\"\u00104\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b5\u0010\u0018\"\u0004\b6\u0010\u001aR \u00107\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\b\"\u0004\b9\u0010\nR\"\u0010:\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010?\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lnet/one97/paytm/common/entity/postpaid/CJRPPAccount;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "rejectionReason", "", "getRejectionReason", "()Ljava/lang/String;", "setRejectionReason", "(Ljava/lang/String;)V", "isInvited", "setInvited", "isUserEligible", "", "()Z", "setUserEligible", "(Z)V", PaymentBankConstants.PB_ACCOUNT_STATUS, "getAccountStatus", "setAccountStatus", "authorisedCreditLimit", "", "getAuthorisedCreditLimit", "()Ljava/lang/Double;", "setAuthorisedCreditLimit", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "eligibleCreditLimit", "getEligibleCreditLimit", "setEligibleCreditLimit", "applicationStatus", "getApplicationStatus", "setApplicationStatus", "lenderDescription", "getLenderDescription", "setLenderDescription", "repaymentProductId", "getRepaymentProductId", "setRepaymentProductId", "billingDetails", "Lnet/one97/paytm/common/entity/postpaid/CJRPPBillingDetails;", "getBillingDetails", "()Lnet/one97/paytm/common/entity/postpaid/CJRPPBillingDetails;", "setBillingDetails", "(Lnet/one97/paytm/common/entity/postpaid/CJRPPBillingDetails;)V", SFMiYa.INTENT_EXTRA_DIGITAL_CREDIT_LENDER, "getLender", "setLender", "availableCreditLimit", "getAvailableCreditLimit", "setAvailableCreditLimit", "siEnhancedCreditLimit", "getSiEnhancedCreditLimit", "setSiEnhancedCreditLimit", "siStatus", "getSiStatus", "setSiStatus", "siMandatory", "getSiMandatory", "()Ljava/lang/Boolean;", "setSiMandatory", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRPPAccount extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName(PaymentBankConstants.PB_ACCOUNT_STATUS)
    private String accountStatus;

    @SerializedName("applicationStatus")
    private String applicationStatus;

    @SerializedName("authorisedCreditLimit")
    private Double authorisedCreditLimit;

    @SerializedName("availableCreditLimit")
    private Double availableCreditLimit;

    @SerializedName("billingDetails")
    private CJRPPBillingDetails billingDetails;

    @SerializedName("eligibleCreditLimit")
    private Double eligibleCreditLimit;

    @SerializedName("isInvited")
    private String isInvited;

    @SerializedName("isUserEligible")
    private boolean isUserEligible;

    @SerializedName(SFMiYa.INTENT_EXTRA_DIGITAL_CREDIT_LENDER)
    private String lender;

    @SerializedName("lenderDescription")
    private String lenderDescription;

    @SerializedName("rejectionReason")
    private String rejectionReason;

    @SerializedName("repaymentProductId")
    private String repaymentProductId;

    @SerializedName("siEnhancedCreditLimit")
    private Double siEnhancedCreditLimit;

    @SerializedName("siMandatory")
    private Boolean siMandatory;

    @SerializedName("siStatus")
    private String siStatus;

    public final String getAccountStatus() {
        return this.accountStatus;
    }

    public final String getApplicationStatus() {
        return this.applicationStatus;
    }

    public final Double getAuthorisedCreditLimit() {
        return this.authorisedCreditLimit;
    }

    public final Double getAvailableCreditLimit() {
        return this.availableCreditLimit;
    }

    public final CJRPPBillingDetails getBillingDetails() {
        return this.billingDetails;
    }

    public final Double getEligibleCreditLimit() {
        return this.eligibleCreditLimit;
    }

    public final String getLender() {
        return this.lender;
    }

    public final String getLenderDescription() {
        return this.lenderDescription;
    }

    public final String getRejectionReason() {
        return this.rejectionReason;
    }

    public final String getRepaymentProductId() {
        return this.repaymentProductId;
    }

    public final Double getSiEnhancedCreditLimit() {
        return this.siEnhancedCreditLimit;
    }

    public final Boolean getSiMandatory() {
        return this.siMandatory;
    }

    public final String getSiStatus() {
        return this.siStatus;
    }

    /* JADX INFO: renamed from: isInvited, reason: from getter */
    public final String getIsInvited() {
        return this.isInvited;
    }

    /* JADX INFO: renamed from: isUserEligible, reason: from getter */
    public final boolean getIsUserEligible() {
        return this.isUserEligible;
    }

    public final void setAccountStatus(String str) {
        this.accountStatus = str;
    }

    public final void setApplicationStatus(String str) {
        this.applicationStatus = str;
    }

    public final void setAuthorisedCreditLimit(Double d10) {
        this.authorisedCreditLimit = d10;
    }

    public final void setAvailableCreditLimit(Double d10) {
        this.availableCreditLimit = d10;
    }

    public final void setBillingDetails(CJRPPBillingDetails cJRPPBillingDetails) {
        this.billingDetails = cJRPPBillingDetails;
    }

    public final void setEligibleCreditLimit(Double d10) {
        this.eligibleCreditLimit = d10;
    }

    public final void setInvited(String str) {
        this.isInvited = str;
    }

    public final void setLender(String str) {
        this.lender = str;
    }

    public final void setLenderDescription(String str) {
        this.lenderDescription = str;
    }

    public final void setRejectionReason(String str) {
        this.rejectionReason = str;
    }

    public final void setRepaymentProductId(String str) {
        this.repaymentProductId = str;
    }

    public final void setSiEnhancedCreditLimit(Double d10) {
        this.siEnhancedCreditLimit = d10;
    }

    public final void setSiMandatory(Boolean bool) {
        this.siMandatory = bool;
    }

    public final void setSiStatus(String str) {
        this.siStatus = str;
    }

    public final void setUserEligible(boolean z10) {
        this.isUserEligible = z10;
    }
}
