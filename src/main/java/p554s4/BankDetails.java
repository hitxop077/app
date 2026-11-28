package p554s4;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: renamed from: s4.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0010Jx\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0010J\u0010\u0010\u001d\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b)\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b*\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b+\u0010\u0010R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b-\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b.\u0010\u0010¨\u0006/"}, d2 = {"Ls4/RFQ3AA8;", "Ls4/NUIvmoc;", "", "payeeName", "payeeAccountRefId", Constants.EVENTS_BANK_NAME, "ifsc", "maskedAccountNumber", "amount", Item.KEY_TAG, "", "recurranceDay", "payeeMobileNo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Ljava/lang/Integer;", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Ls4/RFQ3AA8;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPayeeName", "getPayeeAccountRefId", "getBankName", "getIfsc", "getMaskedAccountNumber", "getAmount", "getTag", "Ljava/lang/Integer;", "getRecurranceDay", "getPayeeMobileNo", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankDetails implements NUIvmoc {
    public static final int $stable = 0;

    @SerializedName("amount")
    private final String amount;

    @SerializedName("payeenBankName")
    private final String bankName;

    @SerializedName("payeeIfsc")
    private final String ifsc;

    @SerializedName("payeeMaskedAccountNumber")
    private final String maskedAccountNumber;

    @SerializedName("payeeAccountRefId")
    private final String payeeAccountRefId;

    @SerializedName("payeeMobileNo")
    private final String payeeMobileNo;

    @SerializedName("payeeName")
    private final String payeeName;

    @SerializedName("recurranceDay")
    private final Integer recurranceDay;

    @SerializedName("tags")
    private final String tag;

    public BankDetails(String payeeName, String payeeAccountRefId, String str, String str2, String str3, String str4, String str5, Integer num, String str6) {
        Intrinsics.checkNotNullParameter(payeeName, "payeeName");
        Intrinsics.checkNotNullParameter(payeeAccountRefId, "payeeAccountRefId");
        this.payeeName = payeeName;
        this.payeeAccountRefId = payeeAccountRefId;
        this.bankName = str;
        this.ifsc = str2;
        this.maskedAccountNumber = str3;
        this.amount = str4;
        this.tag = str5;
        this.recurranceDay = num;
        this.payeeMobileNo = str6;
    }

    public static /* synthetic */ BankDetails copy$default(BankDetails bankDetails, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, String str8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bankDetails.payeeName;
        }
        if ((i10 & 2) != 0) {
            str2 = bankDetails.payeeAccountRefId;
        }
        if ((i10 & 4) != 0) {
            str3 = bankDetails.bankName;
        }
        if ((i10 & 8) != 0) {
            str4 = bankDetails.ifsc;
        }
        if ((i10 & 16) != 0) {
            str5 = bankDetails.maskedAccountNumber;
        }
        if ((i10 & 32) != 0) {
            str6 = bankDetails.amount;
        }
        if ((i10 & 64) != 0) {
            str7 = bankDetails.tag;
        }
        if ((i10 & 128) != 0) {
            num = bankDetails.recurranceDay;
        }
        if ((i10 & 256) != 0) {
            str8 = bankDetails.payeeMobileNo;
        }
        Integer num2 = num;
        String str9 = str8;
        String str10 = str6;
        String str11 = str7;
        String str12 = str5;
        String str13 = str3;
        return bankDetails.copy(str, str2, str13, str4, str12, str10, str11, num2, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPayeeName() {
        return this.payeeName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPayeeAccountRefId() {
        return this.payeeAccountRefId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBankName() {
        return this.bankName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIfsc() {
        return this.ifsc;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getRecurranceDay() {
        return this.recurranceDay;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPayeeMobileNo() {
        return this.payeeMobileNo;
    }

    public final BankDetails copy(String payeeName, String payeeAccountRefId, String bankName, String ifsc, String maskedAccountNumber, String amount, String tag, Integer recurranceDay, String payeeMobileNo) {
        Intrinsics.checkNotNullParameter(payeeName, "payeeName");
        Intrinsics.checkNotNullParameter(payeeAccountRefId, "payeeAccountRefId");
        return new BankDetails(payeeName, payeeAccountRefId, bankName, ifsc, maskedAccountNumber, amount, tag, recurranceDay, payeeMobileNo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankDetails)) {
            return false;
        }
        BankDetails bankDetails = (BankDetails) other;
        return Intrinsics.areEqual(this.payeeName, bankDetails.payeeName) && Intrinsics.areEqual(this.payeeAccountRefId, bankDetails.payeeAccountRefId) && Intrinsics.areEqual(this.bankName, bankDetails.bankName) && Intrinsics.areEqual(this.ifsc, bankDetails.ifsc) && Intrinsics.areEqual(this.maskedAccountNumber, bankDetails.maskedAccountNumber) && Intrinsics.areEqual(this.amount, bankDetails.amount) && Intrinsics.areEqual(this.tag, bankDetails.tag) && Intrinsics.areEqual(this.recurranceDay, bankDetails.recurranceDay) && Intrinsics.areEqual(this.payeeMobileNo, bankDetails.payeeMobileNo);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    public final String getPayeeAccountRefId() {
        return this.payeeAccountRefId;
    }

    public final String getPayeeMobileNo() {
        return this.payeeMobileNo;
    }

    public final String getPayeeName() {
        return this.payeeName;
    }

    public final Integer getRecurranceDay() {
        return this.recurranceDay;
    }

    public final String getTag() {
        return this.tag;
    }

    public int hashCode() {
        int iHashCode = ((this.payeeName.hashCode() * 31) + this.payeeAccountRefId.hashCode()) * 31;
        String str = this.bankName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ifsc;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.maskedAccountNumber;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.amount;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tag;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.recurranceDay;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.payeeMobileNo;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "BankDetails(payeeName=" + this.payeeName + ", payeeAccountRefId=" + this.payeeAccountRefId + ", bankName=" + this.bankName + ", ifsc=" + this.ifsc + ", maskedAccountNumber=" + this.maskedAccountNumber + ", amount=" + this.amount + ", tag=" + this.tag + ", recurranceDay=" + this.recurranceDay + ", payeeMobileNo=" + this.payeeMobileNo + ")";
    }

    public /* synthetic */ BankDetails(String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : num, (i10 & 256) != 0 ? null : str8);
    }
}
