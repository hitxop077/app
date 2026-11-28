package net.one97.paytm.moneytransfer.eas.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas.model.XR9Xco, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u001aR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u001b\u0010\t\"\u0004\b\u001c\u0010\u001aR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001d\u0010\t\"\u0004\b\u001e\u0010\u001a¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/model/XR9Xco;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "ifsc", CJRConstants.PASS_ACCT_TYPE, "userType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/moneytransfer/eas/model/XR9Xco;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getIfsc", "setIfsc", "(Ljava/lang/String;)V", "getAccountType", "setAccountType", "getUserType", "setUserType", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPluginBankHealthRequest extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName(CJRConstants.PASS_ACCT_TYPE)
    private String accountType;

    @SerializedName("ifsc")
    private String ifsc;

    @SerializedName("userType")
    private String userType;

    public UpiPluginBankHealthRequest() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ UpiPluginBankHealthRequest copy$default(UpiPluginBankHealthRequest upiPluginBankHealthRequest, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiPluginBankHealthRequest.ifsc;
        }
        if ((i10 & 2) != 0) {
            str2 = upiPluginBankHealthRequest.accountType;
        }
        if ((i10 & 4) != 0) {
            str3 = upiPluginBankHealthRequest.userType;
        }
        return upiPluginBankHealthRequest.copy(str, str2, str3);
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
    public final String getUserType() {
        return this.userType;
    }

    public final UpiPluginBankHealthRequest copy(String ifsc, String accountType, String userType) {
        return new UpiPluginBankHealthRequest(ifsc, accountType, userType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPluginBankHealthRequest)) {
            return false;
        }
        UpiPluginBankHealthRequest upiPluginBankHealthRequest = (UpiPluginBankHealthRequest) other;
        return Intrinsics.areEqual(this.ifsc, upiPluginBankHealthRequest.ifsc) && Intrinsics.areEqual(this.accountType, upiPluginBankHealthRequest.accountType) && Intrinsics.areEqual(this.userType, upiPluginBankHealthRequest.userType);
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final String getUserType() {
        return this.userType;
    }

    public int hashCode() {
        String str = this.ifsc;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.accountType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.userType;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setAccountType(String str) {
        this.accountType = str;
    }

    public final void setIfsc(String str) {
        this.ifsc = str;
    }

    public final void setUserType(String str) {
        this.userType = str;
    }

    public String toString() {
        return "UpiPluginBankHealthRequest(ifsc=" + this.ifsc + ", accountType=" + this.accountType + ", userType=" + this.userType + ")";
    }

    public /* synthetic */ UpiPluginBankHealthRequest(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }

    public UpiPluginBankHealthRequest(String str, String str2, String str3) {
        this.ifsc = str;
        this.accountType = str2;
        this.userType = str3;
    }
}
