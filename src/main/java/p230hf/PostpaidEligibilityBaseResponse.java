package p230hf;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: hf.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0019\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b \u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010!\u001a\u0004\b\u001d\u0010\u0011R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b#\u0010\u0011R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010\u0011R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010\u0011R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b)\u0010\u0011¨\u0006*"}, d2 = {"Lhf/MY3jR;", "", "", "availableLimit", "usableLimit", "outstandingBalance", "", PaymentBankConstants.PB_ACCOUNT_STATUS, "message", "action", SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID, "lenderLoanAccountNumber", "loanAccountNumber", "productType", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/Double;", "eLbhX59K", "()Ljava/lang/Double;", "aXYSYCVY", "osx7Pl0E", "ivfTYNl", "zDWsfFRp", "Ljava/lang/String;", "dUI84", "getCustomerId", "oZ7qYn", "getLenderLoanAccountNumber", "rjljd6i", "getLoanAccountNumber", "zPJpxWz", "getProductType", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PostpaidEligibilityBaseResponse {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("usableLimit")
    private final Double usableLimit;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata and from toString */
    @SerializedName(SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID)
    private final String customerId;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("outstandingBalance")
    private final Double outstandingBalance;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("availableLimit")
    private final Double availableLimit;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    @SerializedName("message")
    private final String message;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata and from toString */
    @SerializedName("lenderLoanAccountNumber")
    private final String lenderLoanAccountNumber;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata and from toString */
    @SerializedName("action")
    private final String action;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata and from toString */
    @SerializedName("loanAccountNumber")
    private final String loanAccountNumber;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    @SerializedName(PaymentBankConstants.PB_ACCOUNT_STATUS)
    private final String accountStatus;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata and from toString */
    @SerializedName("productType")
    private final String productType;

    public PostpaidEligibilityBaseResponse() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final Double getAvailableLimit() {
        return this.availableLimit;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostpaidEligibilityBaseResponse)) {
            return false;
        }
        PostpaidEligibilityBaseResponse postpaidEligibilityBaseResponse = (PostpaidEligibilityBaseResponse) other;
        return Intrinsics.areEqual((Object) this.availableLimit, (Object) postpaidEligibilityBaseResponse.availableLimit) && Intrinsics.areEqual((Object) this.usableLimit, (Object) postpaidEligibilityBaseResponse.usableLimit) && Intrinsics.areEqual((Object) this.outstandingBalance, (Object) postpaidEligibilityBaseResponse.outstandingBalance) && Intrinsics.areEqual(this.accountStatus, postpaidEligibilityBaseResponse.accountStatus) && Intrinsics.areEqual(this.message, postpaidEligibilityBaseResponse.message) && Intrinsics.areEqual(this.action, postpaidEligibilityBaseResponse.action) && Intrinsics.areEqual(this.customerId, postpaidEligibilityBaseResponse.customerId) && Intrinsics.areEqual(this.lenderLoanAccountNumber, postpaidEligibilityBaseResponse.lenderLoanAccountNumber) && Intrinsics.areEqual(this.loanAccountNumber, postpaidEligibilityBaseResponse.loanAccountNumber) && Intrinsics.areEqual(this.productType, postpaidEligibilityBaseResponse.productType);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getAccountStatus() {
        return this.accountStatus;
    }

    public int hashCode() {
        Double d10 = this.availableLimit;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        Double d11 = this.usableLimit;
        int iHashCode2 = (iHashCode + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.outstandingBalance;
        int iHashCode3 = (iHashCode2 + (d12 == null ? 0 : d12.hashCode())) * 31;
        String str = this.accountStatus;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.action;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.customerId;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.lenderLoanAccountNumber;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.loanAccountNumber;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.productType;
        return iHashCode9 + (str7 != null ? str7.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final Double getOutstandingBalance() {
        return this.outstandingBalance;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final Double getUsableLimit() {
        return this.usableLimit;
    }

    public String toString() {
        return "PostpaidEligibilityBaseResponse(availableLimit=" + this.availableLimit + ", usableLimit=" + this.usableLimit + ", outstandingBalance=" + this.outstandingBalance + ", accountStatus=" + this.accountStatus + ", message=" + this.message + ", action=" + this.action + ", customerId=" + this.customerId + ", lenderLoanAccountNumber=" + this.lenderLoanAccountNumber + ", loanAccountNumber=" + this.loanAccountNumber + ", productType=" + this.productType + ")";
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public PostpaidEligibilityBaseResponse(Double d10, Double d11, Double d12, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.availableLimit = d10;
        this.usableLimit = d11;
        this.outstandingBalance = d12;
        this.accountStatus = str;
        this.message = str2;
        this.action = str3;
        this.customerId = str4;
        this.lenderLoanAccountNumber = str5;
        this.loanAccountNumber = str6;
        this.productType = str7;
    }

    public /* synthetic */ PostpaidEligibilityBaseResponse(Double d10, Double d11, Double d12, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : d10, (i10 & 2) != 0 ? null : d11, (i10 & 4) != 0 ? null : d12, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? null : str4, (i10 & 128) != 0 ? null : str5, (i10 & 256) != 0 ? null : str6, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str7);
    }
}
