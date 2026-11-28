package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003JJ\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0002\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R \u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R \u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012¨\u0006%"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/UPISubPayModeConvFee;", "", "isUpiSubModeFeeEnable", "", "upiSavingAccFee", "", "convenienceUPICCFee", "convenienceUPIPPIFee", "convenienceUPICreditLineFee", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "setUpiSubModeFeeEnable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getUpiSavingAccFee", "()Ljava/lang/String;", "setUpiSavingAccFee", "(Ljava/lang/String;)V", "getConvenienceUPICCFee", "setConvenienceUPICCFee", "getConvenienceUPIPPIFee", "setConvenienceUPIPPIFee", "getConvenienceUPICreditLineFee", "setConvenienceUPICreditLineFee", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/nativesdk/common/model/UPISubPayModeConvFee;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UPISubPayModeConvFee {
    public static final int $stable = 8;

    @SerializedName("convenienceUPICCFee")
    private String convenienceUPICCFee;

    @SerializedName("convenienceUPICreditLineFee")
    private String convenienceUPICreditLineFee;

    @SerializedName("convenienceUPIPPIFee")
    private String convenienceUPIPPIFee;

    @SerializedName("isUpiSubModeFeeEnable")
    private Boolean isUpiSubModeFeeEnable;

    @SerializedName("upiSavingAccFee")
    private String upiSavingAccFee;

    public UPISubPayModeConvFee() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ UPISubPayModeConvFee copy$default(UPISubPayModeConvFee uPISubPayModeConvFee, Boolean bool, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = uPISubPayModeConvFee.isUpiSubModeFeeEnable;
        }
        if ((i10 & 2) != 0) {
            str = uPISubPayModeConvFee.upiSavingAccFee;
        }
        if ((i10 & 4) != 0) {
            str2 = uPISubPayModeConvFee.convenienceUPICCFee;
        }
        if ((i10 & 8) != 0) {
            str3 = uPISubPayModeConvFee.convenienceUPIPPIFee;
        }
        if ((i10 & 16) != 0) {
            str4 = uPISubPayModeConvFee.convenienceUPICreditLineFee;
        }
        String str5 = str4;
        String str6 = str2;
        return uPISubPayModeConvFee.copy(bool, str, str6, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsUpiSubModeFeeEnable() {
        return this.isUpiSubModeFeeEnable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUpiSavingAccFee() {
        return this.upiSavingAccFee;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getConvenienceUPICCFee() {
        return this.convenienceUPICCFee;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConvenienceUPIPPIFee() {
        return this.convenienceUPIPPIFee;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getConvenienceUPICreditLineFee() {
        return this.convenienceUPICreditLineFee;
    }

    public final UPISubPayModeConvFee copy(Boolean isUpiSubModeFeeEnable, String upiSavingAccFee, String convenienceUPICCFee, String convenienceUPIPPIFee, String convenienceUPICreditLineFee) {
        return new UPISubPayModeConvFee(isUpiSubModeFeeEnable, upiSavingAccFee, convenienceUPICCFee, convenienceUPIPPIFee, convenienceUPICreditLineFee);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UPISubPayModeConvFee)) {
            return false;
        }
        UPISubPayModeConvFee uPISubPayModeConvFee = (UPISubPayModeConvFee) other;
        return Intrinsics.areEqual(this.isUpiSubModeFeeEnable, uPISubPayModeConvFee.isUpiSubModeFeeEnable) && Intrinsics.areEqual(this.upiSavingAccFee, uPISubPayModeConvFee.upiSavingAccFee) && Intrinsics.areEqual(this.convenienceUPICCFee, uPISubPayModeConvFee.convenienceUPICCFee) && Intrinsics.areEqual(this.convenienceUPIPPIFee, uPISubPayModeConvFee.convenienceUPIPPIFee) && Intrinsics.areEqual(this.convenienceUPICreditLineFee, uPISubPayModeConvFee.convenienceUPICreditLineFee);
    }

    public final String getConvenienceUPICCFee() {
        return this.convenienceUPICCFee;
    }

    public final String getConvenienceUPICreditLineFee() {
        return this.convenienceUPICreditLineFee;
    }

    public final String getConvenienceUPIPPIFee() {
        return this.convenienceUPIPPIFee;
    }

    public final String getUpiSavingAccFee() {
        return this.upiSavingAccFee;
    }

    public int hashCode() {
        Boolean bool = this.isUpiSubModeFeeEnable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.upiSavingAccFee;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.convenienceUPICCFee;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.convenienceUPIPPIFee;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.convenienceUPICreditLineFee;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final Boolean isUpiSubModeFeeEnable() {
        return this.isUpiSubModeFeeEnable;
    }

    public final void setConvenienceUPICCFee(String str) {
        this.convenienceUPICCFee = str;
    }

    public final void setConvenienceUPICreditLineFee(String str) {
        this.convenienceUPICreditLineFee = str;
    }

    public final void setConvenienceUPIPPIFee(String str) {
        this.convenienceUPIPPIFee = str;
    }

    public final void setUpiSavingAccFee(String str) {
        this.upiSavingAccFee = str;
    }

    public final void setUpiSubModeFeeEnable(Boolean bool) {
        this.isUpiSubModeFeeEnable = bool;
    }

    public String toString() {
        return "UPISubPayModeConvFee(isUpiSubModeFeeEnable=" + this.isUpiSubModeFeeEnable + ", upiSavingAccFee=" + this.upiSavingAccFee + ", convenienceUPICCFee=" + this.convenienceUPICCFee + ", convenienceUPIPPIFee=" + this.convenienceUPIPPIFee + ", convenienceUPICreditLineFee=" + this.convenienceUPICreditLineFee + ")";
    }

    public UPISubPayModeConvFee(Boolean bool, String str, String str2, String str3, String str4) {
        this.isUpiSubModeFeeEnable = bool;
        this.upiSavingAccFee = str;
        this.convenienceUPICCFee = str2;
        this.convenienceUPIPPIFee = str3;
        this.convenienceUPICreditLineFee = str4;
    }

    public /* synthetic */ UPISubPayModeConvFee(Boolean bool, String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Boolean.FALSE : bool, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4);
    }
}
