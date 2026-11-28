package net.one97.paytm.dynamic.module.paytm_money;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/dynamic/module/paytm_money/UpiPushRequestParams;", "", "bankAccountString", "", "vpa", "merchantDetailString", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBankAccountString", "()Ljava/lang/String;", "setBankAccountString", "(Ljava/lang/String;)V", "getVpa", "getMerchantDetailString", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPushRequestParams {
    public static final int $stable = 8;

    @SerializedName("bankAccountString")
    private String bankAccountString;

    @SerializedName("merchantDetailString")
    private final String merchantDetailString;

    @SerializedName("vpa")
    private final String vpa;

    public UpiPushRequestParams(String bankAccountString, String vpa, String merchantDetailString) {
        Intrinsics.checkNotNullParameter(bankAccountString, "bankAccountString");
        Intrinsics.checkNotNullParameter(vpa, "vpa");
        Intrinsics.checkNotNullParameter(merchantDetailString, "merchantDetailString");
        this.bankAccountString = bankAccountString;
        this.vpa = vpa;
        this.merchantDetailString = merchantDetailString;
    }

    public static /* synthetic */ UpiPushRequestParams copy$default(UpiPushRequestParams upiPushRequestParams, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiPushRequestParams.bankAccountString;
        }
        if ((i10 & 2) != 0) {
            str2 = upiPushRequestParams.vpa;
        }
        if ((i10 & 4) != 0) {
            str3 = upiPushRequestParams.merchantDetailString;
        }
        return upiPushRequestParams.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBankAccountString() {
        return this.bankAccountString;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVpa() {
        return this.vpa;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMerchantDetailString() {
        return this.merchantDetailString;
    }

    public final UpiPushRequestParams copy(String bankAccountString, String vpa, String merchantDetailString) {
        Intrinsics.checkNotNullParameter(bankAccountString, "bankAccountString");
        Intrinsics.checkNotNullParameter(vpa, "vpa");
        Intrinsics.checkNotNullParameter(merchantDetailString, "merchantDetailString");
        return new UpiPushRequestParams(bankAccountString, vpa, merchantDetailString);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPushRequestParams)) {
            return false;
        }
        UpiPushRequestParams upiPushRequestParams = (UpiPushRequestParams) other;
        return Intrinsics.areEqual(this.bankAccountString, upiPushRequestParams.bankAccountString) && Intrinsics.areEqual(this.vpa, upiPushRequestParams.vpa) && Intrinsics.areEqual(this.merchantDetailString, upiPushRequestParams.merchantDetailString);
    }

    public final String getBankAccountString() {
        return this.bankAccountString;
    }

    public final String getMerchantDetailString() {
        return this.merchantDetailString;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public int hashCode() {
        return (((this.bankAccountString.hashCode() * 31) + this.vpa.hashCode()) * 31) + this.merchantDetailString.hashCode();
    }

    public final void setBankAccountString(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bankAccountString = str;
    }

    public String toString() {
        return "UpiPushRequestParams(bankAccountString=" + this.bankAccountString + ", vpa=" + this.vpa + ", merchantDetailString=" + this.merchantDetailString + ")";
    }
}
