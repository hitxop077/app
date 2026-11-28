package net.one97.paytm.nativesdk.instruments.wallet.viewmodel;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import com.paytmbank.walletnew.utilitycommon.UtilsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletDetails;", "", UtilsConstants.WALLET_BALANCE, "", "walletName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", HawkEyeUtils.WALLET_BALANCE, "()Ljava/lang/String;", "getWalletName", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WalletDetails {
    public static final int $stable = 0;
    private final String walletBalance;
    private final String walletName;

    public WalletDetails(String walletBalance, String walletName) {
        Intrinsics.checkNotNullParameter(walletBalance, "walletBalance");
        Intrinsics.checkNotNullParameter(walletName, "walletName");
        this.walletBalance = walletBalance;
        this.walletName = walletName;
    }

    public static /* synthetic */ WalletDetails copy$default(WalletDetails walletDetails, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = walletDetails.walletBalance;
        }
        if ((i10 & 2) != 0) {
            str2 = walletDetails.walletName;
        }
        return walletDetails.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWalletBalance() {
        return this.walletBalance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWalletName() {
        return this.walletName;
    }

    public final WalletDetails copy(String walletBalance, String walletName) {
        Intrinsics.checkNotNullParameter(walletBalance, "walletBalance");
        Intrinsics.checkNotNullParameter(walletName, "walletName");
        return new WalletDetails(walletBalance, walletName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalletDetails)) {
            return false;
        }
        WalletDetails walletDetails = (WalletDetails) other;
        return Intrinsics.areEqual(this.walletBalance, walletDetails.walletBalance) && Intrinsics.areEqual(this.walletName, walletDetails.walletName);
    }

    public final String getWalletBalance() {
        return this.walletBalance;
    }

    public final String getWalletName() {
        return this.walletName;
    }

    public int hashCode() {
        return (this.walletBalance.hashCode() * 31) + this.walletName.hashCode();
    }

    public String toString() {
        return "WalletDetails(walletBalance=" + this.walletBalance + ", walletName=" + this.walletName + ")";
    }
}
