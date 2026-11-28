package net.one97.paytm.nativesdk.Utils;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0017Jb\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\"\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0007\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\t\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\"\u0010\n\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\n\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006,"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/LastUsedPaymode;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", SDKConstants.KEY_PAYMODE, "", "accountNumber", CJRConstants.PASS_ACCT_TYPE, "ifsc", "isPaytmWallet", "", "isPaytmPostpaid", "isUpiCircle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getPaymode", "()Ljava/lang/String;", "setPaymode", "(Ljava/lang/String;)V", "getAccountNumber", "setAccountNumber", "getAccountType", "setAccountType", "getIfsc", "setIfsc", "()Ljava/lang/Boolean;", "setPaytmWallet", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setPaytmPostpaid", "setUpiCircle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lnet/one97/paytm/nativesdk/Utils/LastUsedPaymode;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LastUsedPaymode extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("accountNumber")
    private String accountNumber;

    @SerializedName(CJRConstants.PASS_ACCT_TYPE)
    private String accountType;

    @SerializedName("ifsc")
    private String ifsc;

    @SerializedName("isPaytmPostpaid")
    private Boolean isPaytmPostpaid;

    @SerializedName("isPaytmWallet")
    private Boolean isPaytmWallet;

    @SerializedName("isUpiCircle")
    private Boolean isUpiCircle;

    @SerializedName(SDKConstants.KEY_PAYMODE)
    private String paymode;

    public LastUsedPaymode() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ LastUsedPaymode copy$default(LastUsedPaymode lastUsedPaymode, String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, Boolean bool3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = lastUsedPaymode.paymode;
        }
        if ((i10 & 2) != 0) {
            str2 = lastUsedPaymode.accountNumber;
        }
        if ((i10 & 4) != 0) {
            str3 = lastUsedPaymode.accountType;
        }
        if ((i10 & 8) != 0) {
            str4 = lastUsedPaymode.ifsc;
        }
        if ((i10 & 16) != 0) {
            bool = lastUsedPaymode.isPaytmWallet;
        }
        if ((i10 & 32) != 0) {
            bool2 = lastUsedPaymode.isPaytmPostpaid;
        }
        if ((i10 & 64) != 0) {
            bool3 = lastUsedPaymode.isUpiCircle;
        }
        Boolean bool4 = bool2;
        Boolean bool5 = bool3;
        Boolean bool6 = bool;
        String str5 = str3;
        return lastUsedPaymode.copy(str, str2, str5, str4, bool6, bool4, bool5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPaymode() {
        return this.paymode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccountNumber() {
        return this.accountNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccountType() {
        return this.accountType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIfsc() {
        return this.ifsc;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsPaytmWallet() {
        return this.isPaytmWallet;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsPaytmPostpaid() {
        return this.isPaytmPostpaid;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsUpiCircle() {
        return this.isUpiCircle;
    }

    public final LastUsedPaymode copy(String paymode, String accountNumber, String accountType, String ifsc, Boolean isPaytmWallet, Boolean isPaytmPostpaid, Boolean isUpiCircle) {
        return new LastUsedPaymode(paymode, accountNumber, accountType, ifsc, isPaytmWallet, isPaytmPostpaid, isUpiCircle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LastUsedPaymode)) {
            return false;
        }
        LastUsedPaymode lastUsedPaymode = (LastUsedPaymode) other;
        return Intrinsics.areEqual(this.paymode, lastUsedPaymode.paymode) && Intrinsics.areEqual(this.accountNumber, lastUsedPaymode.accountNumber) && Intrinsics.areEqual(this.accountType, lastUsedPaymode.accountType) && Intrinsics.areEqual(this.ifsc, lastUsedPaymode.ifsc) && Intrinsics.areEqual(this.isPaytmWallet, lastUsedPaymode.isPaytmWallet) && Intrinsics.areEqual(this.isPaytmPostpaid, lastUsedPaymode.isPaytmPostpaid) && Intrinsics.areEqual(this.isUpiCircle, lastUsedPaymode.isUpiCircle);
    }

    public final String getAccountNumber() {
        return this.accountNumber;
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final String getPaymode() {
        return this.paymode;
    }

    public int hashCode() {
        String str = this.paymode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.accountNumber;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accountType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ifsc;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.isPaytmWallet;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isPaytmPostpaid;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isUpiCircle;
        return iHashCode6 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final Boolean isPaytmPostpaid() {
        return this.isPaytmPostpaid;
    }

    public final Boolean isPaytmWallet() {
        return this.isPaytmWallet;
    }

    public final Boolean isUpiCircle() {
        return this.isUpiCircle;
    }

    public final void setAccountNumber(String str) {
        this.accountNumber = str;
    }

    public final void setAccountType(String str) {
        this.accountType = str;
    }

    public final void setIfsc(String str) {
        this.ifsc = str;
    }

    public final void setPaymode(String str) {
        this.paymode = str;
    }

    public final void setPaytmPostpaid(Boolean bool) {
        this.isPaytmPostpaid = bool;
    }

    public final void setPaytmWallet(Boolean bool) {
        this.isPaytmWallet = bool;
    }

    public final void setUpiCircle(Boolean bool) {
        this.isUpiCircle = bool;
    }

    public String toString() {
        return "LastUsedPaymode(paymode=" + this.paymode + ", accountNumber=" + this.accountNumber + ", accountType=" + this.accountType + ", ifsc=" + this.ifsc + ", isPaytmWallet=" + this.isPaytmWallet + ", isPaytmPostpaid=" + this.isPaytmPostpaid + ", isUpiCircle=" + this.isUpiCircle + ")";
    }

    public /* synthetic */ LastUsedPaymode(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, Boolean bool3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : bool, (i10 & 32) != 0 ? null : bool2, (i10 & 64) != 0 ? null : bool3);
    }

    public LastUsedPaymode(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, Boolean bool3) {
        this.paymode = str;
        this.accountNumber = str2;
        this.accountType = str3;
        this.ifsc = str4;
        this.isPaytmWallet = bool;
        this.isPaytmPostpaid = bool2;
        this.isUpiCircle = bool3;
    }
}
