package net.one97.paytm.recharge.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import java.util.HashMap;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\\\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR \u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nRB\u0010\u0017\u001a&\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u0018j\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u0001`\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\u001f\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R \u0010\"\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0011\"\u0004\b$\u0010\u0013R \u0010%\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010\u0013R \u0010(\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010\u0013R \u0010+\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0011\"\u0004\b-\u0010\u0013R\u001e\u0010.\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\b\"\u0004\b0\u0010\nR\u001e\u00101\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\b\"\u0004\b3\u0010\nR\u001e\u00104\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\b\"\u0004\b6\u0010\nR\u001e\u00107\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\b\"\u0004\b9\u0010\nR \u0010:\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0011\"\u0004\b<\u0010\u0013R \u0010=\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0011\"\u0004\b?\u0010\u0013R\u001e\u0010@\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\b\"\u0004\bB\u0010\nR\u001e\u0010C\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\b\"\u0004\bE\u0010\nR\u001e\u0010F\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\b\"\u0004\bH\u0010\nR\u001e\u0010I\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\b\"\u0004\bK\u0010\nR\u001e\u0010L\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\b\"\u0004\bN\u0010\nRB\u0010O\u001a&\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u0018j\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u0001`\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u001c\"\u0004\bQ\u0010\u001eR \u0010R\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0011\"\u0004\bT\u0010\u0013R \u0010U\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0011\"\u0004\bW\u0010\u0013R \u0010X\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u0011\"\u0004\bZ\u0010\u0013RB\u0010[\u001a&\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u0018j\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u0001`\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u001c\"\u0004\b]\u0010\u001eR\u001e\u0010^\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\b\"\u0004\b`\u0010\nR\u001e\u0010a\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\b\"\u0004\bc\u0010\nR\u001e\u0010d\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\b\"\u0004\bf\u0010\nRB\u0010g\u001a&\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u0018j\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u0001`\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\u001c\"\u0004\bi\u0010\u001eR\u001e\u0010j\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\b\"\u0004\bl\u0010\nR \u0010m\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010\u0011\"\u0004\bo\u0010\u0013R \u0010p\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010\u0011\"\u0004\br\u0010\u0013R\u001e\u0010s\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010\b\"\u0004\bu\u0010\n¨\u0006v"}, d2 = {"Lnet/one97/paytm/recharge/model/CJRMerchantLoanAccountItem;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "totalIncentives", "", "getTotalIncentives", "()D", "setTotalIncentives", "(D)V", "approvedLoanAmount", "getApprovedLoanAmount", "setApprovedLoanAmount", "accountNumber", "", "getAccountNumber", "()Ljava/lang/String;", "setAccountNumber", "(Ljava/lang/String;)V", "penaltyCollected", "getPenaltyCollected", "setPenaltyCollected", "billingDetails", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getBillingDetails", "()Ljava/util/HashMap;", "setBillingDetails", "(Ljava/util/HashMap;)V", "repaymentProductId", "getRepaymentProductId", "setRepaymentProductId", "installmentDueDays", "getInstallmentDueDays", "setInstallmentDueDays", "accountActivationDate", "getAccountActivationDate", "setAccountActivationDate", SDKConstants.KEY_MERCHANT_ID, "getMerchantId", "setMerchantId", PaymentBankConstants.PB_ACCOUNT_STATUS, "getAccountStatus", "setAccountStatus", "totalInterestApplied", "getTotalInterestApplied", "setTotalInterestApplied", "outstandingPrincipal", "getOutstandingPrincipal", "setOutstandingPrincipal", "totalIncentiveAmount", "getTotalIncentiveAmount", "setTotalIncentiveAmount", "interestCollected", "getInterestCollected", "setInterestCollected", SFMiYa.INTENT_EXTRA_DIGITAL_CREDIT_LENDER, "getLender", "setLender", "displayName", "getDisplayName", "setDisplayName", "excessAmount", "getExcessAmount", "setExcessAmount", "outstanding_loan_amount", "getOutstanding_loan_amount", "setOutstanding_loan_amount", "remaining_tenure", "getRemaining_tenure", "setRemaining_tenure", "total_loan_tenure", "getTotal_loan_tenure", "setTotal_loan_tenure", "remaining_loan", "getRemaining_loan", "setRemaining_loan", "meta_data", "getMeta_data", "setMeta_data", "dpd", "getDpd", "setDpd", "billingCycle", "getBillingCycle", "setBillingCycle", "nextIncentiveDate", "getNextIncentiveDate", "setNextIncentiveDate", "processingFee", "getProcessingFee", "setProcessingFee", "nextIncentiveAmount", "getNextIncentiveAmount", "setNextIncentiveAmount", "totalPenaltyApplied", "getTotalPenaltyApplied", "setTotalPenaltyApplied", "roiOffered", "getRoiOffered", "setRoiOffered", "standingInstructionDetails", "getStandingInstructionDetails", "setStandingInstructionDetails", "standardEdi", "getStandardEdi", "setStandardEdi", SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID, "getCustomerId", "setCustomerId", "nextIncentiveDay", "getNextIncentiveDay", "setNextIncentiveDay", "disbursedAmount", "getDisbursedAmount", "setDisbursedAmount", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRMerchantLoanAccountItem extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("account_activation_date")
    private String accountActivationDate;

    @SerializedName("account_number")
    private String accountNumber;

    @SerializedName("account_status")
    private String accountStatus;

    @SerializedName("approved_loan_amount")
    private double approvedLoanAmount;

    @SerializedName("billing_cycle")
    private String billingCycle;

    @SerializedName("billing_details")
    private HashMap<String, Object> billingDetails;

    @SerializedName(SFMiYa.CUSTOMER_ID_KEY)
    private String customerId;

    @SerializedName("disbursed_amount")
    private double disbursedAmount;

    @SerializedName("display_name")
    private String displayName;

    @SerializedName("dpd")
    private String dpd;

    @SerializedName("excess_amount")
    private double excessAmount;

    @SerializedName("installment_due_days")
    private String installmentDueDays;

    @SerializedName("interest_collected")
    private double interestCollected;

    @SerializedName(SFMiYa.INTENT_EXTRA_DIGITAL_CREDIT_LENDER)
    private String lender;

    @SerializedName("merchant_id")
    private String merchantId;

    @SerializedName("meta_data")
    private HashMap<String, Object> meta_data;

    @SerializedName("next_incentive_amount")
    private double nextIncentiveAmount;

    @SerializedName("next_incentive_date")
    private String nextIncentiveDate;

    @SerializedName("next_incentive_day")
    private String nextIncentiveDay;

    @SerializedName("outstanding_principal")
    private double outstandingPrincipal;

    @SerializedName("outstanding_loan_amount")
    private double outstanding_loan_amount;

    @SerializedName("penalty_collected")
    private double penaltyCollected;

    @SerializedName("processing_fee")
    private HashMap<String, Object> processingFee;

    @SerializedName("remaining_loan")
    private double remaining_loan;

    @SerializedName("remaining_tenure")
    private double remaining_tenure;

    @SerializedName("repayment_product_id")
    private String repaymentProductId;

    @SerializedName("roi_offered")
    private double roiOffered;

    @SerializedName("standard_edi")
    private double standardEdi;

    @SerializedName("standing_instruction_details")
    private HashMap<String, Object> standingInstructionDetails;

    @SerializedName("total_incentive_amount")
    private double totalIncentiveAmount;

    @SerializedName("totalIncentives")
    private double totalIncentives;

    @SerializedName("total_interest_applied")
    private double totalInterestApplied;

    @SerializedName("total_penalty_applied")
    private double totalPenaltyApplied;

    @SerializedName("total_loan_tenure")
    private double total_loan_tenure;

    public final String getAccountActivationDate() {
        return this.accountActivationDate;
    }

    public final String getAccountNumber() {
        return this.accountNumber;
    }

    public final String getAccountStatus() {
        return this.accountStatus;
    }

    public final double getApprovedLoanAmount() {
        return this.approvedLoanAmount;
    }

    public final String getBillingCycle() {
        return this.billingCycle;
    }

    public final HashMap<String, Object> getBillingDetails() {
        return this.billingDetails;
    }

    public final String getCustomerId() {
        return this.customerId;
    }

    public final double getDisbursedAmount() {
        return this.disbursedAmount;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getDpd() {
        return this.dpd;
    }

    public final double getExcessAmount() {
        return this.excessAmount;
    }

    public final String getInstallmentDueDays() {
        return this.installmentDueDays;
    }

    public final double getInterestCollected() {
        return this.interestCollected;
    }

    public final String getLender() {
        return this.lender;
    }

    public final String getMerchantId() {
        return this.merchantId;
    }

    public final HashMap<String, Object> getMeta_data() {
        return this.meta_data;
    }

    public final double getNextIncentiveAmount() {
        return this.nextIncentiveAmount;
    }

    public final String getNextIncentiveDate() {
        return this.nextIncentiveDate;
    }

    public final String getNextIncentiveDay() {
        return this.nextIncentiveDay;
    }

    public final double getOutstandingPrincipal() {
        return this.outstandingPrincipal;
    }

    public final double getOutstanding_loan_amount() {
        return this.outstanding_loan_amount;
    }

    public final double getPenaltyCollected() {
        return this.penaltyCollected;
    }

    public final HashMap<String, Object> getProcessingFee() {
        return this.processingFee;
    }

    public final double getRemaining_loan() {
        return this.remaining_loan;
    }

    public final double getRemaining_tenure() {
        return this.remaining_tenure;
    }

    public final String getRepaymentProductId() {
        return this.repaymentProductId;
    }

    public final double getRoiOffered() {
        return this.roiOffered;
    }

    public final double getStandardEdi() {
        return this.standardEdi;
    }

    public final HashMap<String, Object> getStandingInstructionDetails() {
        return this.standingInstructionDetails;
    }

    public final double getTotalIncentiveAmount() {
        return this.totalIncentiveAmount;
    }

    public final double getTotalIncentives() {
        return this.totalIncentives;
    }

    public final double getTotalInterestApplied() {
        return this.totalInterestApplied;
    }

    public final double getTotalPenaltyApplied() {
        return this.totalPenaltyApplied;
    }

    public final double getTotal_loan_tenure() {
        return this.total_loan_tenure;
    }

    public final void setAccountActivationDate(String str) {
        this.accountActivationDate = str;
    }

    public final void setAccountNumber(String str) {
        this.accountNumber = str;
    }

    public final void setAccountStatus(String str) {
        this.accountStatus = str;
    }

    public final void setApprovedLoanAmount(double d10) {
        this.approvedLoanAmount = d10;
    }

    public final void setBillingCycle(String str) {
        this.billingCycle = str;
    }

    public final void setBillingDetails(HashMap<String, Object> map) {
        this.billingDetails = map;
    }

    public final void setCustomerId(String str) {
        this.customerId = str;
    }

    public final void setDisbursedAmount(double d10) {
        this.disbursedAmount = d10;
    }

    public final void setDisplayName(String str) {
        this.displayName = str;
    }

    public final void setDpd(String str) {
        this.dpd = str;
    }

    public final void setExcessAmount(double d10) {
        this.excessAmount = d10;
    }

    public final void setInstallmentDueDays(String str) {
        this.installmentDueDays = str;
    }

    public final void setInterestCollected(double d10) {
        this.interestCollected = d10;
    }

    public final void setLender(String str) {
        this.lender = str;
    }

    public final void setMerchantId(String str) {
        this.merchantId = str;
    }

    public final void setMeta_data(HashMap<String, Object> map) {
        this.meta_data = map;
    }

    public final void setNextIncentiveAmount(double d10) {
        this.nextIncentiveAmount = d10;
    }

    public final void setNextIncentiveDate(String str) {
        this.nextIncentiveDate = str;
    }

    public final void setNextIncentiveDay(String str) {
        this.nextIncentiveDay = str;
    }

    public final void setOutstandingPrincipal(double d10) {
        this.outstandingPrincipal = d10;
    }

    public final void setOutstanding_loan_amount(double d10) {
        this.outstanding_loan_amount = d10;
    }

    public final void setPenaltyCollected(double d10) {
        this.penaltyCollected = d10;
    }

    public final void setProcessingFee(HashMap<String, Object> map) {
        this.processingFee = map;
    }

    public final void setRemaining_loan(double d10) {
        this.remaining_loan = d10;
    }

    public final void setRemaining_tenure(double d10) {
        this.remaining_tenure = d10;
    }

    public final void setRepaymentProductId(String str) {
        this.repaymentProductId = str;
    }

    public final void setRoiOffered(double d10) {
        this.roiOffered = d10;
    }

    public final void setStandardEdi(double d10) {
        this.standardEdi = d10;
    }

    public final void setStandingInstructionDetails(HashMap<String, Object> map) {
        this.standingInstructionDetails = map;
    }

    public final void setTotalIncentiveAmount(double d10) {
        this.totalIncentiveAmount = d10;
    }

    public final void setTotalIncentives(double d10) {
        this.totalIncentives = d10;
    }

    public final void setTotalInterestApplied(double d10) {
        this.totalInterestApplied = d10;
    }

    public final void setTotalPenaltyApplied(double d10) {
        this.totalPenaltyApplied = d10;
    }

    public final void setTotal_loan_tenure(double d10) {
        this.total_loan_tenure = d10;
    }
}
