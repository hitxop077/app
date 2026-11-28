package net.one97.storefront.view.customviews.bonusextension;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionContract;", "", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "", "extDays", "", "extCount", "extBeforeExpHrs", "<init>", "(ZIII)V", "getEnabled", "()Z", "getExtDays", "()I", "getExtCount", "getExtBeforeExpHrs", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BonusExtensionContract {
    public static final int $stable = 0;
    private final boolean enabled;
    private final int extBeforeExpHrs;
    private final int extCount;
    private final int extDays;

    public BonusExtensionContract(boolean z10, int i10, int i11, int i12) {
        this.enabled = z10;
        this.extDays = i10;
        this.extCount = i11;
        this.extBeforeExpHrs = i12;
    }

    public static /* synthetic */ BonusExtensionContract copy$default(BonusExtensionContract bonusExtensionContract, boolean z10, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            z10 = bonusExtensionContract.enabled;
        }
        if ((i13 & 2) != 0) {
            i10 = bonusExtensionContract.extDays;
        }
        if ((i13 & 4) != 0) {
            i11 = bonusExtensionContract.extCount;
        }
        if ((i13 & 8) != 0) {
            i12 = bonusExtensionContract.extBeforeExpHrs;
        }
        return bonusExtensionContract.copy(z10, i10, i11, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getExtDays() {
        return this.extDays;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getExtCount() {
        return this.extCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getExtBeforeExpHrs() {
        return this.extBeforeExpHrs;
    }

    public final BonusExtensionContract copy(boolean enabled, int extDays, int extCount, int extBeforeExpHrs) {
        return new BonusExtensionContract(enabled, extDays, extCount, extBeforeExpHrs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BonusExtensionContract)) {
            return false;
        }
        BonusExtensionContract bonusExtensionContract = (BonusExtensionContract) other;
        return this.enabled == bonusExtensionContract.enabled && this.extDays == bonusExtensionContract.extDays && this.extCount == bonusExtensionContract.extCount && this.extBeforeExpHrs == bonusExtensionContract.extBeforeExpHrs;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final int getExtBeforeExpHrs() {
        return this.extBeforeExpHrs;
    }

    public final int getExtCount() {
        return this.extCount;
    }

    public final int getExtDays() {
        return this.extDays;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.enabled) * 31) + Integer.hashCode(this.extDays)) * 31) + Integer.hashCode(this.extCount)) * 31) + Integer.hashCode(this.extBeforeExpHrs);
    }

    public String toString() {
        return "BonusExtensionContract(enabled=" + this.enabled + ", extDays=" + this.extDays + ", extCount=" + this.extCount + ", extBeforeExpHrs=" + this.extBeforeExpHrs + ")";
    }
}
