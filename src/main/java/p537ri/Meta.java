package p537ri;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import p524r4.HicDZW;

/* JADX INFO: renamed from: ri.JQAVH, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0012J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJv\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0012J\u0010\u0010!\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b!\u0010\u0017J\u001a\u0010$\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b)\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b*\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b\n\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b.\u0010\u0017R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b/\u0010\u0012R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00100\u001a\u0004\b1\u0010\u001d¨\u00062"}, d2 = {"Lri/JQAVH;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", HicDZW.KEY_ACC_REF_ID, "ifscCode", "lastFourDigit", PayUtility.LRN, "", "accountsFilterFactor", "", "isDefaultUpiAccount", "totalBalFactor", "checkBalanceActionCode", "Lri/RFQ3AA8;", "bioAuthInvite", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZILjava/lang/String;Lri/RFQ3AA8;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()I", "component6", "()Z", "component7", "component8", "component9", "()Lri/RFQ3AA8;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZILjava/lang/String;Lri/RFQ3AA8;)Lri/JQAVH;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccRefId", "getIfscCode", "getLastFourDigit", "getLrn", "I", "getAccountsFilterFactor", "Z", "getTotalBalFactor", "getCheckBalanceActionCode", "Lri/RFQ3AA8;", "getBioAuthInvite", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Meta extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName(HicDZW.KEY_ACC_REF_ID)
    private final String accRefId;

    @SerializedName("accountsFilterFactor")
    private final int accountsFilterFactor;

    @SerializedName("bioAuthInvite")
    private final BioAuthInvite bioAuthInvite;

    @SerializedName("checkBalanceActionCode")
    private final String checkBalanceActionCode;

    @SerializedName("ifscCode")
    private final String ifscCode;

    @SerializedName("isDefaultUpiAccount")
    private final boolean isDefaultUpiAccount;

    @SerializedName("lastFourDigit")
    private final String lastFourDigit;

    @SerializedName(PayUtility.LRN)
    private final String lrn;

    @SerializedName("totalBalFactor")
    private final int totalBalFactor;

    public Meta() {
        this(null, null, null, null, 0, false, 0, null, null, 511, null);
    }

    public static /* synthetic */ Meta copy$default(Meta meta, String str, String str2, String str3, String str4, int i10, boolean z10, int i11, String str5, BioAuthInvite rfq3aa8, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = meta.accRefId;
        }
        if ((i12 & 2) != 0) {
            str2 = meta.ifscCode;
        }
        if ((i12 & 4) != 0) {
            str3 = meta.lastFourDigit;
        }
        if ((i12 & 8) != 0) {
            str4 = meta.lrn;
        }
        if ((i12 & 16) != 0) {
            i10 = meta.accountsFilterFactor;
        }
        if ((i12 & 32) != 0) {
            z10 = meta.isDefaultUpiAccount;
        }
        if ((i12 & 64) != 0) {
            i11 = meta.totalBalFactor;
        }
        if ((i12 & 128) != 0) {
            str5 = meta.checkBalanceActionCode;
        }
        if ((i12 & 256) != 0) {
            rfq3aa8 = meta.bioAuthInvite;
        }
        String str6 = str5;
        BioAuthInvite rfq3aa9 = rfq3aa8;
        boolean z11 = z10;
        int i13 = i11;
        int i14 = i10;
        String str7 = str3;
        return meta.copy(str, str2, str7, str4, i14, z11, i13, str6, rfq3aa9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIfscCode() {
        return this.ifscCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLastFourDigit() {
        return this.lastFourDigit;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLrn() {
        return this.lrn;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getAccountsFilterFactor() {
        return this.accountsFilterFactor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsDefaultUpiAccount() {
        return this.isDefaultUpiAccount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getTotalBalFactor() {
        return this.totalBalFactor;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCheckBalanceActionCode() {
        return this.checkBalanceActionCode;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final BioAuthInvite getBioAuthInvite() {
        return this.bioAuthInvite;
    }

    public final Meta copy(String accRefId, String ifscCode, String lastFourDigit, String lrn, int accountsFilterFactor, boolean isDefaultUpiAccount, int totalBalFactor, String checkBalanceActionCode, BioAuthInvite bioAuthInvite) {
        return new Meta(accRefId, ifscCode, lastFourDigit, lrn, accountsFilterFactor, isDefaultUpiAccount, totalBalFactor, checkBalanceActionCode, bioAuthInvite);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Meta)) {
            return false;
        }
        Meta meta = (Meta) other;
        return Intrinsics.areEqual(this.accRefId, meta.accRefId) && Intrinsics.areEqual(this.ifscCode, meta.ifscCode) && Intrinsics.areEqual(this.lastFourDigit, meta.lastFourDigit) && Intrinsics.areEqual(this.lrn, meta.lrn) && this.accountsFilterFactor == meta.accountsFilterFactor && this.isDefaultUpiAccount == meta.isDefaultUpiAccount && this.totalBalFactor == meta.totalBalFactor && Intrinsics.areEqual(this.checkBalanceActionCode, meta.checkBalanceActionCode) && Intrinsics.areEqual(this.bioAuthInvite, meta.bioAuthInvite);
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final int getAccountsFilterFactor() {
        return this.accountsFilterFactor;
    }

    public final BioAuthInvite getBioAuthInvite() {
        return this.bioAuthInvite;
    }

    public final String getCheckBalanceActionCode() {
        return this.checkBalanceActionCode;
    }

    public final String getIfscCode() {
        return this.ifscCode;
    }

    public final String getLastFourDigit() {
        return this.lastFourDigit;
    }

    public final String getLrn() {
        return this.lrn;
    }

    public final int getTotalBalFactor() {
        return this.totalBalFactor;
    }

    public int hashCode() {
        String str = this.accRefId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ifscCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lastFourDigit;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lrn;
        int iHashCode4 = (((((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Integer.hashCode(this.accountsFilterFactor)) * 31) + Boolean.hashCode(this.isDefaultUpiAccount)) * 31) + Integer.hashCode(this.totalBalFactor)) * 31;
        String str5 = this.checkBalanceActionCode;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        BioAuthInvite rfq3aa8 = this.bioAuthInvite;
        return iHashCode5 + (rfq3aa8 != null ? rfq3aa8.hashCode() : 0);
    }

    public final boolean isDefaultUpiAccount() {
        return this.isDefaultUpiAccount;
    }

    public String toString() {
        return "Meta(accRefId=" + this.accRefId + ", ifscCode=" + this.ifscCode + ", lastFourDigit=" + this.lastFourDigit + ", lrn=" + this.lrn + ", accountsFilterFactor=" + this.accountsFilterFactor + ", isDefaultUpiAccount=" + this.isDefaultUpiAccount + ", totalBalFactor=" + this.totalBalFactor + ", checkBalanceActionCode=" + this.checkBalanceActionCode + ", bioAuthInvite=" + this.bioAuthInvite + ")";
    }

    public /* synthetic */ Meta(String str, String str2, String str3, String str4, int i10, boolean z10, int i11, String str5, BioAuthInvite rfq3aa8, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : str, (i12 & 2) != 0 ? null : str2, (i12 & 4) != 0 ? null : str3, (i12 & 8) != 0 ? null : str4, (i12 & 16) != 0 ? -1 : i10, (i12 & 32) != 0 ? false : z10, (i12 & 64) != 0 ? 0 : i11, (i12 & 128) != 0 ? null : str5, (i12 & 256) != 0 ? null : rfq3aa8);
    }

    public Meta(String str, String str2, String str3, String str4, int i10, boolean z10, int i11, String str5, BioAuthInvite rfq3aa8) {
        this.accRefId = str;
        this.ifscCode = str2;
        this.lastFourDigit = str3;
        this.lrn = str4;
        this.accountsFilterFactor = i10;
        this.isDefaultUpiAccount = z10;
        this.totalBalFactor = i11;
        this.checkBalanceActionCode = str5;
        this.bioAuthInvite = rfq3aa8;
    }
}
