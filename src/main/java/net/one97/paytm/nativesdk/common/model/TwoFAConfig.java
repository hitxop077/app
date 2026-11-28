package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/TwoFAConfig;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "twoFAEnabled", "", "amount", "", "passCodeExist", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)V", "getTwoFAEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAmount", "()Ljava/lang/String;", "getPassCodeExist", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)Lnet/one97/paytm/nativesdk/common/model/TwoFAConfig;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TwoFAConfig extends BaseDataModel {
    public static final int $stable = 0;

    @SerializedName("amount")
    private final String amount;

    @SerializedName("passCodeExist")
    private final Boolean passCodeExist;

    @SerializedName("twoFAEnabled")
    private final Boolean twoFAEnabled;

    public TwoFAConfig(Boolean bool, String str, Boolean bool2) {
        this.twoFAEnabled = bool;
        this.amount = str;
        this.passCodeExist = bool2;
    }

    public static /* synthetic */ TwoFAConfig copy$default(TwoFAConfig twoFAConfig, Boolean bool, String str, Boolean bool2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = twoFAConfig.twoFAEnabled;
        }
        if ((i10 & 2) != 0) {
            str = twoFAConfig.amount;
        }
        if ((i10 & 4) != 0) {
            bool2 = twoFAConfig.passCodeExist;
        }
        return twoFAConfig.copy(bool, str, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getTwoFAEnabled() {
        return this.twoFAEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getPassCodeExist() {
        return this.passCodeExist;
    }

    public final TwoFAConfig copy(Boolean twoFAEnabled, String amount, Boolean passCodeExist) {
        return new TwoFAConfig(twoFAEnabled, amount, passCodeExist);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TwoFAConfig)) {
            return false;
        }
        TwoFAConfig twoFAConfig = (TwoFAConfig) other;
        return Intrinsics.areEqual(this.twoFAEnabled, twoFAConfig.twoFAEnabled) && Intrinsics.areEqual(this.amount, twoFAConfig.amount) && Intrinsics.areEqual(this.passCodeExist, twoFAConfig.passCodeExist);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final Boolean getPassCodeExist() {
        return this.passCodeExist;
    }

    public final Boolean getTwoFAEnabled() {
        return this.twoFAEnabled;
    }

    public int hashCode() {
        Boolean bool = this.twoFAEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.amount;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.passCodeExist;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "TwoFAConfig(twoFAEnabled=" + this.twoFAEnabled + ", amount=" + this.amount + ", passCodeExist=" + this.passCodeExist + ")";
    }
}
