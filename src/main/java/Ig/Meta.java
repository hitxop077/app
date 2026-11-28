package Ig;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p524r4.HicDZW;

/* JADX INFO: renamed from: Ig.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJl\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0011J\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0017J\u001a\u0010\"\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b)\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010\u0017R\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b,\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b-\u0010\u0017R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b\r\u0010\u001b¨\u0006/"}, d2 = {"LIg/RFQ3AA8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", HicDZW.KEY_ACC_REF_ID, "bankAccountNumberLastFourDigit", "bankAccountNumberLastTwoDigit", "ifscCode", "accType", "", "expansionFactor", "instrumentTextClickFactor", "accountsFilterFactor", "", "isDefaultUpiAccount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIZ)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()I", "component7", "component8", "component9", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIZ)LIg/RFQ3AA8;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccRefId", "getBankAccountNumberLastFourDigit", "getBankAccountNumberLastTwoDigit", "getIfscCode", "getAccType", "I", "getExpansionFactor", "getInstrumentTextClickFactor", "getAccountsFilterFactor", "Z", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Meta extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName(HicDZW.KEY_ACC_REF_ID)
    private final String accRefId;

    @SerializedName("accType")
    private final String accType;

    @SerializedName("accountsFilterFactor")
    private final int accountsFilterFactor;

    @SerializedName("bankAccountNumberLastFourDigit")
    private final String bankAccountNumberLastFourDigit;

    @SerializedName("bankAccountNumberLastTwoDigit")
    private final String bankAccountNumberLastTwoDigit;

    @SerializedName("expansionFactor")
    private final int expansionFactor;

    @SerializedName("ifscCode")
    private final String ifscCode;

    @SerializedName("instrumentTextClickFactor")
    private final int instrumentTextClickFactor;

    @SerializedName("isDefaultUpiAccount")
    private final boolean isDefaultUpiAccount;

    public /* synthetic */ Meta(String str, String str2, String str3, String str4, String str5, int i10, int i11, int i12, boolean z10, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i13 & 4) != 0 ? null : str3, str4, str5, (i13 & 32) != 0 ? -1 : i10, (i13 & 64) != 0 ? -1 : i11, (i13 & 128) != 0 ? -1 : i12, z10);
    }

    public static /* synthetic */ Meta copy$default(Meta meta, String str, String str2, String str3, String str4, String str5, int i10, int i11, int i12, boolean z10, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = meta.accRefId;
        }
        if ((i13 & 2) != 0) {
            str2 = meta.bankAccountNumberLastFourDigit;
        }
        if ((i13 & 4) != 0) {
            str3 = meta.bankAccountNumberLastTwoDigit;
        }
        if ((i13 & 8) != 0) {
            str4 = meta.ifscCode;
        }
        if ((i13 & 16) != 0) {
            str5 = meta.accType;
        }
        if ((i13 & 32) != 0) {
            i10 = meta.expansionFactor;
        }
        if ((i13 & 64) != 0) {
            i11 = meta.instrumentTextClickFactor;
        }
        if ((i13 & 128) != 0) {
            i12 = meta.accountsFilterFactor;
        }
        if ((i13 & 256) != 0) {
            z10 = meta.isDefaultUpiAccount;
        }
        int i14 = i12;
        boolean z11 = z10;
        int i15 = i10;
        int i16 = i11;
        String str6 = str5;
        String str7 = str3;
        return meta.copy(str, str2, str7, str4, str6, i15, i16, i14, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBankAccountNumberLastFourDigit() {
        return this.bankAccountNumberLastFourDigit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBankAccountNumberLastTwoDigit() {
        return this.bankAccountNumberLastTwoDigit;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIfscCode() {
        return this.ifscCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAccType() {
        return this.accType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getExpansionFactor() {
        return this.expansionFactor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getInstrumentTextClickFactor() {
        return this.instrumentTextClickFactor;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getAccountsFilterFactor() {
        return this.accountsFilterFactor;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsDefaultUpiAccount() {
        return this.isDefaultUpiAccount;
    }

    public final Meta copy(String accRefId, String bankAccountNumberLastFourDigit, String bankAccountNumberLastTwoDigit, String ifscCode, String accType, int expansionFactor, int instrumentTextClickFactor, int accountsFilterFactor, boolean isDefaultUpiAccount) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(bankAccountNumberLastFourDigit, "bankAccountNumberLastFourDigit");
        Intrinsics.checkNotNullParameter(ifscCode, "ifscCode");
        Intrinsics.checkNotNullParameter(accType, "accType");
        return new Meta(accRefId, bankAccountNumberLastFourDigit, bankAccountNumberLastTwoDigit, ifscCode, accType, expansionFactor, instrumentTextClickFactor, accountsFilterFactor, isDefaultUpiAccount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Meta)) {
            return false;
        }
        Meta meta = (Meta) other;
        return Intrinsics.areEqual(this.accRefId, meta.accRefId) && Intrinsics.areEqual(this.bankAccountNumberLastFourDigit, meta.bankAccountNumberLastFourDigit) && Intrinsics.areEqual(this.bankAccountNumberLastTwoDigit, meta.bankAccountNumberLastTwoDigit) && Intrinsics.areEqual(this.ifscCode, meta.ifscCode) && Intrinsics.areEqual(this.accType, meta.accType) && this.expansionFactor == meta.expansionFactor && this.instrumentTextClickFactor == meta.instrumentTextClickFactor && this.accountsFilterFactor == meta.accountsFilterFactor && this.isDefaultUpiAccount == meta.isDefaultUpiAccount;
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getAccType() {
        return this.accType;
    }

    public final int getAccountsFilterFactor() {
        return this.accountsFilterFactor;
    }

    public final String getBankAccountNumberLastFourDigit() {
        return this.bankAccountNumberLastFourDigit;
    }

    public final String getBankAccountNumberLastTwoDigit() {
        return this.bankAccountNumberLastTwoDigit;
    }

    public final int getExpansionFactor() {
        return this.expansionFactor;
    }

    public final String getIfscCode() {
        return this.ifscCode;
    }

    public final int getInstrumentTextClickFactor() {
        return this.instrumentTextClickFactor;
    }

    public int hashCode() {
        int iHashCode = ((this.accRefId.hashCode() * 31) + this.bankAccountNumberLastFourDigit.hashCode()) * 31;
        String str = this.bankAccountNumberLastTwoDigit;
        return ((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.ifscCode.hashCode()) * 31) + this.accType.hashCode()) * 31) + Integer.hashCode(this.expansionFactor)) * 31) + Integer.hashCode(this.instrumentTextClickFactor)) * 31) + Integer.hashCode(this.accountsFilterFactor)) * 31) + Boolean.hashCode(this.isDefaultUpiAccount);
    }

    public final boolean isDefaultUpiAccount() {
        return this.isDefaultUpiAccount;
    }

    public String toString() {
        return "Meta(accRefId=" + this.accRefId + ", bankAccountNumberLastFourDigit=" + this.bankAccountNumberLastFourDigit + ", bankAccountNumberLastTwoDigit=" + this.bankAccountNumberLastTwoDigit + ", ifscCode=" + this.ifscCode + ", accType=" + this.accType + ", expansionFactor=" + this.expansionFactor + ", instrumentTextClickFactor=" + this.instrumentTextClickFactor + ", accountsFilterFactor=" + this.accountsFilterFactor + ", isDefaultUpiAccount=" + this.isDefaultUpiAccount + ")";
    }

    public Meta(String accRefId, String bankAccountNumberLastFourDigit, String str, String ifscCode, String accType, int i10, int i11, int i12, boolean z10) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(bankAccountNumberLastFourDigit, "bankAccountNumberLastFourDigit");
        Intrinsics.checkNotNullParameter(ifscCode, "ifscCode");
        Intrinsics.checkNotNullParameter(accType, "accType");
        this.accRefId = accRefId;
        this.bankAccountNumberLastFourDigit = bankAccountNumberLastFourDigit;
        this.bankAccountNumberLastTwoDigit = str;
        this.ifscCode = ifscCode;
        this.accType = accType;
        this.expansionFactor = i10;
        this.instrumentTextClickFactor = i11;
        this.accountsFilterFactor = i12;
        this.isDefaultUpiAccount = z10;
    }
}
