package net.one97.paytm.dynamic.module.paytm_money;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\f¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/dynamic/module/paytm_money/MerchantDetailString;", "", "mcc", "", "merchantDisplayName", "merchantLogo", "merchantName", "merchantVpa", "isAppInvokeAllowed", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMcc", "()Ljava/lang/String;", "getMerchantDisplayName", "getMerchantLogo", "getMerchantName", "getMerchantVpa", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MerchantDetailString {
    public static final int $stable = 0;

    @SerializedName("isAppInvokeAllowed")
    private final String isAppInvokeAllowed;

    @SerializedName("mcc")
    private final String mcc;

    @SerializedName("merchantDisplayName")
    private final String merchantDisplayName;

    @SerializedName("merchantLogo")
    private final String merchantLogo;

    @SerializedName("merchantName")
    private final String merchantName;

    @SerializedName("merchantVpa")
    private final String merchantVpa;

    public MerchantDetailString(String mcc, String merchantDisplayName, String merchantLogo, String merchantName, String merchantVpa, String isAppInvokeAllowed) {
        Intrinsics.checkNotNullParameter(mcc, "mcc");
        Intrinsics.checkNotNullParameter(merchantDisplayName, "merchantDisplayName");
        Intrinsics.checkNotNullParameter(merchantLogo, "merchantLogo");
        Intrinsics.checkNotNullParameter(merchantName, "merchantName");
        Intrinsics.checkNotNullParameter(merchantVpa, "merchantVpa");
        Intrinsics.checkNotNullParameter(isAppInvokeAllowed, "isAppInvokeAllowed");
        this.mcc = mcc;
        this.merchantDisplayName = merchantDisplayName;
        this.merchantLogo = merchantLogo;
        this.merchantName = merchantName;
        this.merchantVpa = merchantVpa;
        this.isAppInvokeAllowed = isAppInvokeAllowed;
    }

    public static /* synthetic */ MerchantDetailString copy$default(MerchantDetailString merchantDetailString, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = merchantDetailString.mcc;
        }
        if ((i10 & 2) != 0) {
            str2 = merchantDetailString.merchantDisplayName;
        }
        if ((i10 & 4) != 0) {
            str3 = merchantDetailString.merchantLogo;
        }
        if ((i10 & 8) != 0) {
            str4 = merchantDetailString.merchantName;
        }
        if ((i10 & 16) != 0) {
            str5 = merchantDetailString.merchantVpa;
        }
        if ((i10 & 32) != 0) {
            str6 = merchantDetailString.isAppInvokeAllowed;
        }
        String str7 = str5;
        String str8 = str6;
        return merchantDetailString.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMcc() {
        return this.mcc;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMerchantDisplayName() {
        return this.merchantDisplayName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMerchantLogo() {
        return this.merchantLogo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMerchantName() {
        return this.merchantName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMerchantVpa() {
        return this.merchantVpa;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIsAppInvokeAllowed() {
        return this.isAppInvokeAllowed;
    }

    public final MerchantDetailString copy(String mcc, String merchantDisplayName, String merchantLogo, String merchantName, String merchantVpa, String isAppInvokeAllowed) {
        Intrinsics.checkNotNullParameter(mcc, "mcc");
        Intrinsics.checkNotNullParameter(merchantDisplayName, "merchantDisplayName");
        Intrinsics.checkNotNullParameter(merchantLogo, "merchantLogo");
        Intrinsics.checkNotNullParameter(merchantName, "merchantName");
        Intrinsics.checkNotNullParameter(merchantVpa, "merchantVpa");
        Intrinsics.checkNotNullParameter(isAppInvokeAllowed, "isAppInvokeAllowed");
        return new MerchantDetailString(mcc, merchantDisplayName, merchantLogo, merchantName, merchantVpa, isAppInvokeAllowed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MerchantDetailString)) {
            return false;
        }
        MerchantDetailString merchantDetailString = (MerchantDetailString) other;
        return Intrinsics.areEqual(this.mcc, merchantDetailString.mcc) && Intrinsics.areEqual(this.merchantDisplayName, merchantDetailString.merchantDisplayName) && Intrinsics.areEqual(this.merchantLogo, merchantDetailString.merchantLogo) && Intrinsics.areEqual(this.merchantName, merchantDetailString.merchantName) && Intrinsics.areEqual(this.merchantVpa, merchantDetailString.merchantVpa) && Intrinsics.areEqual(this.isAppInvokeAllowed, merchantDetailString.isAppInvokeAllowed);
    }

    public final String getMcc() {
        return this.mcc;
    }

    public final String getMerchantDisplayName() {
        return this.merchantDisplayName;
    }

    public final String getMerchantLogo() {
        return this.merchantLogo;
    }

    public final String getMerchantName() {
        return this.merchantName;
    }

    public final String getMerchantVpa() {
        return this.merchantVpa;
    }

    public int hashCode() {
        return (((((((((this.mcc.hashCode() * 31) + this.merchantDisplayName.hashCode()) * 31) + this.merchantLogo.hashCode()) * 31) + this.merchantName.hashCode()) * 31) + this.merchantVpa.hashCode()) * 31) + this.isAppInvokeAllowed.hashCode();
    }

    public final String isAppInvokeAllowed() {
        return this.isAppInvokeAllowed;
    }

    public String toString() {
        return "MerchantDetailString(mcc=" + this.mcc + ", merchantDisplayName=" + this.merchantDisplayName + ", merchantLogo=" + this.merchantLogo + ", merchantName=" + this.merchantName + ", merchantVpa=" + this.merchantVpa + ", isAppInvokeAllowed=" + this.isAppInvokeAllowed + ")";
    }
}
