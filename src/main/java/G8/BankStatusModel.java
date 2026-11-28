package G8;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: G8.B7jyquGm, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003Bs\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001b\u0010\u001cR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001a\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b$\u0010\u001cR$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001a\u001a\u0004\b&\u0010\u0012\"\u0004\b'\u0010\u001cR$\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010 \"\u0004\b*\u0010\"R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001a\u001a\u0004\b+\u0010\u0012\"\u0004\b,\u0010\u001cR$\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001a\u001a\u0004\b(\u0010\u0012\"\u0004\b-\u0010\u001cR$\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001a\u001a\u0004\b#\u0010\u0012\"\u0004\b/\u0010\u001cR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010\u001a\u001a\u0004\b%\u0010\u0012\"\u0004\b1\u0010\u001c¨\u00062"}, d2 = {"LG8/B7jyquGm;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/paymentsBank/pblibalias/BankIJRPaytmBankDataModel;", "", "", PaymentBankConstants.PB_ACCOUNT_STATUS, "", "accountStatusCode", "accountStatusErrorMessage", "passCodeStatus", "passCodeExistStatusCode", "passCodeExistErrorMessage", "errorMessage", CJRConstants.PASS_ACCT_TYPE, "errorCode", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Ljava/lang/String;", "setAccountStatus", "(Ljava/lang/String;)V", "b", "Ljava/lang/Integer;", "getAccountStatusCode", "()Ljava/lang/Integer;", "setAccountStatusCode", "(Ljava/lang/Integer;)V", "c", "setAccountStatusErrorMessage", "d", "g", "setPassCodeStatus", "e", "getPassCodeExistStatusCode", "setPassCodeExistStatusCode", "f", "setPassCodeExistErrorMessage", "setErrorMessage", "h", "setAccountType", "i", "setErrorCode", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankStatusModel extends PBNetworkDataModel implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(PaymentBankConstants.PB_ACCOUNT_STATUS)
    private String accountStatus;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("accountStatusCode")
    private Integer accountStatusCode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("accountStatusErrorMessage")
    private String accountStatusErrorMessage;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("passCodeStatus")
    private String passCodeStatus;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("passCodeExistStatusCode")
    private Integer passCodeExistStatusCode;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("passCodeExistErrorMessage")
    private String passCodeExistErrorMessage;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("errorMessage")
    private String errorMessage;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(CJRConstants.PASS_ACCT_TYPE)
    private String accountType;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("errorCode")
    private String errorCode;

    public BankStatusModel() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAccountStatus() {
        return this.accountStatus;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAccountStatusErrorMessage() {
        return this.accountStatusErrorMessage;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getAccountType() {
        return this.accountType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankStatusModel)) {
            return false;
        }
        BankStatusModel bankStatusModel = (BankStatusModel) other;
        return Intrinsics.areEqual(this.accountStatus, bankStatusModel.accountStatus) && Intrinsics.areEqual(this.accountStatusCode, bankStatusModel.accountStatusCode) && Intrinsics.areEqual(this.accountStatusErrorMessage, bankStatusModel.accountStatusErrorMessage) && Intrinsics.areEqual(this.passCodeStatus, bankStatusModel.passCodeStatus) && Intrinsics.areEqual(this.passCodeExistStatusCode, bankStatusModel.passCodeExistStatusCode) && Intrinsics.areEqual(this.passCodeExistErrorMessage, bankStatusModel.passCodeExistErrorMessage) && Intrinsics.areEqual(this.errorMessage, bankStatusModel.errorMessage) && Intrinsics.areEqual(this.accountType, bankStatusModel.accountType) && Intrinsics.areEqual(this.errorCode, bankStatusModel.errorCode);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getPassCodeExistErrorMessage() {
        return this.passCodeExistErrorMessage;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getPassCodeStatus() {
        return this.passCodeStatus;
    }

    public int hashCode() {
        String str = this.accountStatus;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.accountStatusCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.accountStatusErrorMessage;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.passCodeStatus;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.passCodeExistStatusCode;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.passCodeExistErrorMessage;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.errorMessage;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.accountType;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.errorCode;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "BankStatusModel(accountStatus=" + this.accountStatus + ", accountStatusCode=" + this.accountStatusCode + ", accountStatusErrorMessage=" + this.accountStatusErrorMessage + ", passCodeStatus=" + this.passCodeStatus + ", passCodeExistStatusCode=" + this.passCodeExistStatusCode + ", passCodeExistErrorMessage=" + this.passCodeExistErrorMessage + ", errorMessage=" + this.errorMessage + ", accountType=" + this.accountType + ", errorCode=" + this.errorCode + ")";
    }

    public /* synthetic */ BankStatusModel(String str, Integer num, String str2, String str3, Integer num2, String str4, String str5, String str6, String str7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? -1 : num, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? -1 : num2, (i10 & 32) != 0 ? "" : str4, (i10 & 64) != 0 ? "" : str5, (i10 & 128) != 0 ? "" : str6, (i10 & 256) != 0 ? "" : str7);
    }

    public BankStatusModel(String str, Integer num, String str2, String str3, Integer num2, String str4, String str5, String str6, String str7) {
        this.accountStatus = str;
        this.accountStatusCode = num;
        this.accountStatusErrorMessage = str2;
        this.passCodeStatus = str3;
        this.passCodeExistStatusCode = num2;
        this.passCodeExistErrorMessage = str4;
        this.errorMessage = str5;
        this.accountType = str6;
        this.errorCode = str7;
    }
}
