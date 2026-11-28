package net.one97.paytm.nativesdk.common.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.CJRWWalletKYCDetailsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/UserWalletFreezeDetails;", "", CJRWWalletKYCDetailsKeys.FREEZE_STATUS, "", CJRWWalletKYCDetailsKeys.FREEZE_REASON, "", "active", "", "mobileNumberLinked", "<init>", "(ILjava/lang/String;ZZ)V", "getFreezeStatus", "()I", "getFreezeReason", "()Ljava/lang/String;", "getActive", "()Z", "getMobileNumberLinked", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserWalletFreezeDetails {
    public static final int $stable = 0;
    private final boolean active;
    private final String freezeReason;
    private final int freezeStatus;
    private final boolean mobileNumberLinked;

    public UserWalletFreezeDetails(int i10, String freezeReason, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(freezeReason, "freezeReason");
        this.freezeStatus = i10;
        this.freezeReason = freezeReason;
        this.active = z10;
        this.mobileNumberLinked = z11;
    }

    public static /* synthetic */ UserWalletFreezeDetails copy$default(UserWalletFreezeDetails userWalletFreezeDetails, int i10, String str, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = userWalletFreezeDetails.freezeStatus;
        }
        if ((i11 & 2) != 0) {
            str = userWalletFreezeDetails.freezeReason;
        }
        if ((i11 & 4) != 0) {
            z10 = userWalletFreezeDetails.active;
        }
        if ((i11 & 8) != 0) {
            z11 = userWalletFreezeDetails.mobileNumberLinked;
        }
        return userWalletFreezeDetails.copy(i10, str, z10, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getFreezeStatus() {
        return this.freezeStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFreezeReason() {
        return this.freezeReason;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getActive() {
        return this.active;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getMobileNumberLinked() {
        return this.mobileNumberLinked;
    }

    public final UserWalletFreezeDetails copy(int freezeStatus, String freezeReason, boolean active, boolean mobileNumberLinked) {
        Intrinsics.checkNotNullParameter(freezeReason, "freezeReason");
        return new UserWalletFreezeDetails(freezeStatus, freezeReason, active, mobileNumberLinked);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserWalletFreezeDetails)) {
            return false;
        }
        UserWalletFreezeDetails userWalletFreezeDetails = (UserWalletFreezeDetails) other;
        return this.freezeStatus == userWalletFreezeDetails.freezeStatus && Intrinsics.areEqual(this.freezeReason, userWalletFreezeDetails.freezeReason) && this.active == userWalletFreezeDetails.active && this.mobileNumberLinked == userWalletFreezeDetails.mobileNumberLinked;
    }

    public final boolean getActive() {
        return this.active;
    }

    public final String getFreezeReason() {
        return this.freezeReason;
    }

    public final int getFreezeStatus() {
        return this.freezeStatus;
    }

    public final boolean getMobileNumberLinked() {
        return this.mobileNumberLinked;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.freezeStatus) * 31) + this.freezeReason.hashCode()) * 31) + Boolean.hashCode(this.active)) * 31) + Boolean.hashCode(this.mobileNumberLinked);
    }

    public String toString() {
        return "UserWalletFreezeDetails(freezeStatus=" + this.freezeStatus + ", freezeReason=" + this.freezeReason + ", active=" + this.active + ", mobileNumberLinked=" + this.mobileNumberLinked + ")";
    }
}
