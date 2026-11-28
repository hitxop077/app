package Nf;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p524r4.HicDZW;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0014J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0014J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0014J\u0010\u0010\u001b\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0014J\u0010\u0010\u001e\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b \u0010!J\u0090\u0001\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0014J\u0010\u0010%\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b%\u0010\u001fJ\u001a\u0010(\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010-R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010*\u001a\u0004\b.\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b/\u0010\u0014R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010*\u001a\u0004\b0\u0010\u0014\"\u0004\b1\u0010-R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b2\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b3\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b4\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00105\u001a\u0004\b6\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010*\u001a\u0004\b7\u0010\u0014R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00108\u001a\u0004\b9\u0010\u001fR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010:\u001a\u0004\b;\u0010!\"\u0004\b<\u0010=¨\u0006>"}, d2 = {"LNf/AAnYcst;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", HicDZW.KEY_ACC_REF_ID, "titleOfAccount", CJRConstants.PASS_ACCT_TYPE, "bankLogoUrl", "branchAddress", "customerName", "ifsc", "", "mpinSet", "vpa", "", "type", "LNf/MY3jR;", "liteItem", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ILNf/MY3jR;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Z", "component9", "component10", "()I", "component11", "()LNf/MY3jR;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ILNf/MY3jR;)LNf/AAnYcst;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccRefId", "setAccRefId", "(Ljava/lang/String;)V", "getTitleOfAccount", "getAccountType", "getBankLogoUrl", "setBankLogoUrl", "getBranchAddress", "getCustomerName", "getIfsc", "Z", "getMpinSet", "getVpa", "I", "getType", "LNf/MY3jR;", "getLiteItem", "setLiteItem", "(LNf/MY3jR;)V", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AAnYcst implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName(HicDZW.KEY_ACC_REF_ID)
    private String accRefId;

    @SerializedName(CJRConstants.PASS_ACCT_TYPE)
    private final String accountType;

    @SerializedName("logo-url")
    private String bankLogoUrl;

    @SerializedName("branchAddress")
    private final String branchAddress;

    @SerializedName("name")
    private final String customerName;

    @SerializedName("ifsc")
    private final String ifsc;
    private MY3jR liteItem;

    @SerializedName("mpinSet")
    private final boolean mpinSet;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private final String titleOfAccount;
    private final int type;

    @SerializedName("vpa")
    private final String vpa;

    public AAnYcst(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, String str8, int i10, MY3jR mY3jR) {
        this.accRefId = str;
        this.titleOfAccount = str2;
        this.accountType = str3;
        this.bankLogoUrl = str4;
        this.branchAddress = str5;
        this.customerName = str6;
        this.ifsc = str7;
        this.mpinSet = z10;
        this.vpa = str8;
        this.type = i10;
        this.liteItem = mY3jR;
    }

    public static /* synthetic */ AAnYcst copy$default(AAnYcst aAnYcst, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, String str8, int i10, MY3jR mY3jR, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = aAnYcst.accRefId;
        }
        if ((i11 & 2) != 0) {
            str2 = aAnYcst.titleOfAccount;
        }
        if ((i11 & 4) != 0) {
            str3 = aAnYcst.accountType;
        }
        if ((i11 & 8) != 0) {
            str4 = aAnYcst.bankLogoUrl;
        }
        if ((i11 & 16) != 0) {
            str5 = aAnYcst.branchAddress;
        }
        if ((i11 & 32) != 0) {
            str6 = aAnYcst.customerName;
        }
        if ((i11 & 64) != 0) {
            str7 = aAnYcst.ifsc;
        }
        if ((i11 & 128) != 0) {
            z10 = aAnYcst.mpinSet;
        }
        if ((i11 & 256) != 0) {
            str8 = aAnYcst.vpa;
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            i10 = aAnYcst.type;
        }
        if ((i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            mY3jR = aAnYcst.liteItem;
        }
        int i12 = i10;
        MY3jR mY3jR2 = mY3jR;
        boolean z11 = z10;
        String str9 = str8;
        String str10 = str6;
        String str11 = str7;
        String str12 = str5;
        String str13 = str3;
        return aAnYcst.copy(str, str2, str13, str4, str12, str10, str11, z11, str9, i12, mY3jR2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final MY3jR getLiteItem() {
        return this.liteItem;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitleOfAccount() {
        return this.titleOfAccount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccountType() {
        return this.accountType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBranchAddress() {
        return this.branchAddress;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCustomerName() {
        return this.customerName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIfsc() {
        return this.ifsc;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getMpinSet() {
        return this.mpinSet;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getVpa() {
        return this.vpa;
    }

    public final AAnYcst copy(String accRefId, String titleOfAccount, String accountType, String bankLogoUrl, String branchAddress, String customerName, String ifsc, boolean mpinSet, String vpa, int type, MY3jR liteItem) {
        return new AAnYcst(accRefId, titleOfAccount, accountType, bankLogoUrl, branchAddress, customerName, ifsc, mpinSet, vpa, type, liteItem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) other;
        return Intrinsics.areEqual(this.accRefId, aAnYcst.accRefId) && Intrinsics.areEqual(this.titleOfAccount, aAnYcst.titleOfAccount) && Intrinsics.areEqual(this.accountType, aAnYcst.accountType) && Intrinsics.areEqual(this.bankLogoUrl, aAnYcst.bankLogoUrl) && Intrinsics.areEqual(this.branchAddress, aAnYcst.branchAddress) && Intrinsics.areEqual(this.customerName, aAnYcst.customerName) && Intrinsics.areEqual(this.ifsc, aAnYcst.ifsc) && this.mpinSet == aAnYcst.mpinSet && Intrinsics.areEqual(this.vpa, aAnYcst.vpa) && this.type == aAnYcst.type && Intrinsics.areEqual(this.liteItem, aAnYcst.liteItem);
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    public final String getBranchAddress() {
        return this.branchAddress;
    }

    public final String getCustomerName() {
        return this.customerName;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final MY3jR getLiteItem() {
        return this.liteItem;
    }

    public final boolean getMpinSet() {
        return this.mpinSet;
    }

    public final String getTitleOfAccount() {
        return this.titleOfAccount;
    }

    public final int getType() {
        return this.type;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public int hashCode() {
        String str = this.accRefId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleOfAccount;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accountType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bankLogoUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.branchAddress;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.customerName;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.ifsc;
        int iHashCode7 = (((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + Boolean.hashCode(this.mpinSet)) * 31;
        String str8 = this.vpa;
        int iHashCode8 = (((iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31) + Integer.hashCode(this.type)) * 31;
        MY3jR mY3jR = this.liteItem;
        return iHashCode8 + (mY3jR != null ? mY3jR.hashCode() : 0);
    }

    public final void setAccRefId(String str) {
        this.accRefId = str;
    }

    public final void setBankLogoUrl(String str) {
        this.bankLogoUrl = str;
    }

    public final void setLiteItem(MY3jR mY3jR) {
        this.liteItem = mY3jR;
    }

    public String toString() {
        return "ToSelfUIModel(accRefId=" + this.accRefId + ", titleOfAccount=" + this.titleOfAccount + ", accountType=" + this.accountType + ", bankLogoUrl=" + this.bankLogoUrl + ", branchAddress=" + this.branchAddress + ", customerName=" + this.customerName + pJAFbdR.IrIIIilCDgeymtg + this.ifsc + ", mpinSet=" + this.mpinSet + ", vpa=" + this.vpa + ", type=" + this.type + ", liteItem=" + this.liteItem + ")";
    }

    public /* synthetic */ AAnYcst(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, String str8, int i10, MY3jR mY3jR, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? null : str6, (i11 & 64) != 0 ? null : str7, (i11 & 128) != 0 ? false : z10, (i11 & 256) != 0 ? null : str8, i10, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : mY3jR);
    }
}
