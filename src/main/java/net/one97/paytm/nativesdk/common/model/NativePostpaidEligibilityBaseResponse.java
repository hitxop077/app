package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003JJ\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0006HÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R \u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015¨\u0006("}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/NativePostpaidEligibilityBaseResponse;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "availableLimit", "", "usableLimit", PaymentBankConstants.PB_ACCOUNT_STATUS, "", "message", "ctaDeeplink", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAvailableLimit", "()Ljava/lang/Double;", "setAvailableLimit", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getUsableLimit", "setUsableLimit", "getAccountStatus", "()Ljava/lang/String;", "setAccountStatus", "(Ljava/lang/String;)V", "getMessage", "setMessage", "getCtaDeeplink", "setCtaDeeplink", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/nativesdk/common/model/NativePostpaidEligibilityBaseResponse;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NativePostpaidEligibilityBaseResponse extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName(PaymentBankConstants.PB_ACCOUNT_STATUS)
    private String accountStatus;

    @SerializedName("availableLimit")
    private Double availableLimit;

    @SerializedName("ctaDeeplink")
    private String ctaDeeplink;

    @SerializedName("message")
    private String message;

    @SerializedName("usableLimit")
    private Double usableLimit;

    public NativePostpaidEligibilityBaseResponse() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ NativePostpaidEligibilityBaseResponse copy$default(NativePostpaidEligibilityBaseResponse nativePostpaidEligibilityBaseResponse, Double d10, Double d11, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = nativePostpaidEligibilityBaseResponse.availableLimit;
        }
        if ((i10 & 2) != 0) {
            d11 = nativePostpaidEligibilityBaseResponse.usableLimit;
        }
        if ((i10 & 4) != 0) {
            str = nativePostpaidEligibilityBaseResponse.accountStatus;
        }
        if ((i10 & 8) != 0) {
            str2 = nativePostpaidEligibilityBaseResponse.message;
        }
        if ((i10 & 16) != 0) {
            str3 = nativePostpaidEligibilityBaseResponse.ctaDeeplink;
        }
        String str4 = str3;
        String str5 = str;
        return nativePostpaidEligibilityBaseResponse.copy(d10, d11, str5, str2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getAvailableLimit() {
        return this.availableLimit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getUsableLimit() {
        return this.usableLimit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccountStatus() {
        return this.accountStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCtaDeeplink() {
        return this.ctaDeeplink;
    }

    public final NativePostpaidEligibilityBaseResponse copy(Double availableLimit, Double usableLimit, String accountStatus, String message, String ctaDeeplink) {
        return new NativePostpaidEligibilityBaseResponse(availableLimit, usableLimit, accountStatus, message, ctaDeeplink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativePostpaidEligibilityBaseResponse)) {
            return false;
        }
        NativePostpaidEligibilityBaseResponse nativePostpaidEligibilityBaseResponse = (NativePostpaidEligibilityBaseResponse) other;
        return Intrinsics.areEqual((Object) this.availableLimit, (Object) nativePostpaidEligibilityBaseResponse.availableLimit) && Intrinsics.areEqual((Object) this.usableLimit, (Object) nativePostpaidEligibilityBaseResponse.usableLimit) && Intrinsics.areEqual(this.accountStatus, nativePostpaidEligibilityBaseResponse.accountStatus) && Intrinsics.areEqual(this.message, nativePostpaidEligibilityBaseResponse.message) && Intrinsics.areEqual(this.ctaDeeplink, nativePostpaidEligibilityBaseResponse.ctaDeeplink);
    }

    public final String getAccountStatus() {
        return this.accountStatus;
    }

    public final Double getAvailableLimit() {
        return this.availableLimit;
    }

    public final String getCtaDeeplink() {
        return this.ctaDeeplink;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Double getUsableLimit() {
        return this.usableLimit;
    }

    public int hashCode() {
        Double d10 = this.availableLimit;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        Double d11 = this.usableLimit;
        int iHashCode2 = (iHashCode + (d11 == null ? 0 : d11.hashCode())) * 31;
        String str = this.accountStatus;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ctaDeeplink;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setAccountStatus(String str) {
        this.accountStatus = str;
    }

    public final void setAvailableLimit(Double d10) {
        this.availableLimit = d10;
    }

    public final void setCtaDeeplink(String str) {
        this.ctaDeeplink = str;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setUsableLimit(Double d10) {
        this.usableLimit = d10;
    }

    public String toString() {
        return "NativePostpaidEligibilityBaseResponse(availableLimit=" + this.availableLimit + ", usableLimit=" + this.usableLimit + ", accountStatus=" + this.accountStatus + ", message=" + this.message + ", ctaDeeplink=" + this.ctaDeeplink + ")";
    }

    public /* synthetic */ NativePostpaidEligibilityBaseResponse(Double d10, Double d11, String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : d10, (i10 & 2) != 0 ? null : d11, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3);
    }

    public NativePostpaidEligibilityBaseResponse(Double d10, Double d11, String str, String str2, String str3) {
        this.availableLimit = d10;
        this.usableLimit = d11;
        this.accountStatus = str;
        this.message = str2;
        this.ctaDeeplink = str3;
    }
}
