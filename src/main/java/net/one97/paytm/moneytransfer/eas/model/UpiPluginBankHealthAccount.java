package net.one97.paytm.moneytransfer.eas.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas.model.AXWzg4r, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JL\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010 R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010 R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010 R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b%\u0010\f\"\u0004\b&\u0010 R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/model/AXWzg4r;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "ifsc", CJRConstants.PASS_ACCT_TYPE, "status", "userType", "Lnet/one97/paytm/moneytransfer/eas/model/Jg4Z0Io9;", "msgInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/moneytransfer/eas/model/Jg4Z0Io9;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lnet/one97/paytm/moneytransfer/eas/model/Jg4Z0Io9;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/moneytransfer/eas/model/Jg4Z0Io9;)Lnet/one97/paytm/moneytransfer/eas/model/AXWzg4r;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getIfsc", "setIfsc", "(Ljava/lang/String;)V", "getAccountType", "setAccountType", "getStatus", "setStatus", "getUserType", "setUserType", "Lnet/one97/paytm/moneytransfer/eas/model/Jg4Z0Io9;", "getMsgInfo", "setMsgInfo", "(Lnet/one97/paytm/moneytransfer/eas/model/Jg4Z0Io9;)V", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPluginBankHealthAccount extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName(CJRConstants.PASS_ACCT_TYPE)
    private String accountType;

    @SerializedName("ifsc")
    private String ifsc;

    @SerializedName("msgInfo")
    private UpiPluginBankHealthMsgInfo msgInfo;

    @SerializedName("status")
    private String status;

    @SerializedName("userType")
    private String userType;

    public UpiPluginBankHealthAccount() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ UpiPluginBankHealthAccount copy$default(UpiPluginBankHealthAccount upiPluginBankHealthAccount, String str, String str2, String str3, String str4, UpiPluginBankHealthMsgInfo upiPluginBankHealthMsgInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiPluginBankHealthAccount.ifsc;
        }
        if ((i10 & 2) != 0) {
            str2 = upiPluginBankHealthAccount.accountType;
        }
        if ((i10 & 4) != 0) {
            str3 = upiPluginBankHealthAccount.status;
        }
        if ((i10 & 8) != 0) {
            str4 = upiPluginBankHealthAccount.userType;
        }
        if ((i10 & 16) != 0) {
            upiPluginBankHealthMsgInfo = upiPluginBankHealthAccount.msgInfo;
        }
        UpiPluginBankHealthMsgInfo upiPluginBankHealthMsgInfo2 = upiPluginBankHealthMsgInfo;
        String str5 = str3;
        return upiPluginBankHealthAccount.copy(str, str2, str5, str4, upiPluginBankHealthMsgInfo2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIfsc() {
        return this.ifsc;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccountType() {
        return this.accountType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUserType() {
        return this.userType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final UpiPluginBankHealthMsgInfo getMsgInfo() {
        return this.msgInfo;
    }

    public final UpiPluginBankHealthAccount copy(String ifsc, String accountType, String status, String userType, UpiPluginBankHealthMsgInfo msgInfo) {
        return new UpiPluginBankHealthAccount(ifsc, accountType, status, userType, msgInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPluginBankHealthAccount)) {
            return false;
        }
        UpiPluginBankHealthAccount upiPluginBankHealthAccount = (UpiPluginBankHealthAccount) other;
        return Intrinsics.areEqual(this.ifsc, upiPluginBankHealthAccount.ifsc) && Intrinsics.areEqual(this.accountType, upiPluginBankHealthAccount.accountType) && Intrinsics.areEqual(this.status, upiPluginBankHealthAccount.status) && Intrinsics.areEqual(this.userType, upiPluginBankHealthAccount.userType) && Intrinsics.areEqual(this.msgInfo, upiPluginBankHealthAccount.msgInfo);
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final UpiPluginBankHealthMsgInfo getMsgInfo() {
        return this.msgInfo;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getUserType() {
        return this.userType;
    }

    public int hashCode() {
        String str = this.ifsc;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.accountType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.status;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.userType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        UpiPluginBankHealthMsgInfo upiPluginBankHealthMsgInfo = this.msgInfo;
        return iHashCode4 + (upiPluginBankHealthMsgInfo != null ? upiPluginBankHealthMsgInfo.hashCode() : 0);
    }

    public final void setAccountType(String str) {
        this.accountType = str;
    }

    public final void setIfsc(String str) {
        this.ifsc = str;
    }

    public final void setMsgInfo(UpiPluginBankHealthMsgInfo upiPluginBankHealthMsgInfo) {
        this.msgInfo = upiPluginBankHealthMsgInfo;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setUserType(String str) {
        this.userType = str;
    }

    public String toString() {
        return "UpiPluginBankHealthAccount(ifsc=" + this.ifsc + ", accountType=" + this.accountType + ", status=" + this.status + ", userType=" + this.userType + ", msgInfo=" + this.msgInfo + ")";
    }

    public /* synthetic */ UpiPluginBankHealthAccount(String str, String str2, String str3, String str4, UpiPluginBankHealthMsgInfo upiPluginBankHealthMsgInfo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : upiPluginBankHealthMsgInfo);
    }

    public UpiPluginBankHealthAccount(String str, String str2, String str3, String str4, UpiPluginBankHealthMsgInfo upiPluginBankHealthMsgInfo) {
        this.ifsc = str;
        this.accountType = str2;
        this.status = str3;
        this.userType = str4;
        this.msgInfo = upiPluginBankHealthMsgInfo;
    }
}
