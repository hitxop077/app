package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b)\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0014\u0010\t\"\u0004\b\u0015\u0010\u000bR$\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\"\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR$\u0010%\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0007\u001a\u0004\b\u0006\u0010\t\"\u0004\b$\u0010\u000bR$\u0010)\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0007\u001a\u0004\b'\u0010\t\"\u0004\b(\u0010\u000bR$\u0010-\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0007\u001a\u0004\b+\u0010\t\"\u0004\b,\u0010\u000bR$\u00101\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0007\u001a\u0004\b/\u0010\t\"\u0004\b0\u0010\u000bR$\u00104\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0019\u001a\u0004\b\r\u0010\u001b\"\u0004\b3\u0010\u001dR$\u00108\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010\u0007\u001a\u0004\b6\u0010\t\"\u0004\b7\u0010\u000bR$\u0010?\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lcom/paytmbank/walletnew/SbVH8J;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "<init>", "()V", "", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Ljava/lang/String;", "isInvited", "()Ljava/lang/String;", "setInvited", "(Ljava/lang/String;)V", "", "b", "Z", "c", "()Z", "setUserEligible", "(Z)V", "isUserEligible", "getAccountStatus", "setAccountStatus", PaymentBankConstants.PB_ACCOUNT_STATUS, "", "d", "Ljava/lang/Double;", "getAuthorisedCreditLimit", "()Ljava/lang/Double;", "setAuthorisedCreditLimit", "(Ljava/lang/Double;)V", "authorisedCreditLimit", "e", "getEligibleCreditLimit", "setEligibleCreditLimit", "eligibleCreditLimit", "f", "setApplicationStatus", "applicationStatus", "g", "getLenderDescription", "setLenderDescription", "lenderDescription", "h", "getRepaymentProductId", "setRepaymentProductId", "repaymentProductId", "i", "getLender", "setLender", p497q7.SFMiYa.INTENT_EXTRA_DIGITAL_CREDIT_LENDER, "j", "setAvailableCreditLimit", "availableCreditLimit", "k", "getSiStatus", "setSiStatus", "siStatus", "l", "Ljava/lang/Boolean;", "getSiMandatory", "()Ljava/lang/Boolean;", "setSiMandatory", "(Ljava/lang/Boolean;)V", "siMandatory", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SbVH8J extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("isInvited")
    private String isInvited;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @SerializedName("isUserEligible")
    private boolean isUserEligible;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName(PaymentBankConstants.PB_ACCOUNT_STATUS)
    private String accountStatus;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("authorisedCreditLimit")
    private Double authorisedCreditLimit;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("eligibleCreditLimit")
    private Double eligibleCreditLimit;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("applicationStatus")
    private String applicationStatus;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("lenderDescription")
    private String lenderDescription;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("repaymentProductId")
    private String repaymentProductId;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @SerializedName(p497q7.SFMiYa.INTENT_EXTRA_DIGITAL_CREDIT_LENDER)
    private String lender;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @SerializedName("availableCreditLimit")
    private Double availableCreditLimit;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @SerializedName("siStatus")
    private String siStatus;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @SerializedName("siMandatory")
    private Boolean siMandatory;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getApplicationStatus() {
        return this.applicationStatus;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Double getAvailableCreditLimit() {
        return this.availableCreditLimit;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsUserEligible() {
        return this.isUserEligible;
    }
}
