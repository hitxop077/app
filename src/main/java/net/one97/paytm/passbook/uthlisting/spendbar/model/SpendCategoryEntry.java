package net.one97.paytm.passbook.uthlisting.spendbar.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/passbook/uthlisting/spendbar/model/SpendCategoryEntry;", "", "label", "", "amount", "", "<init>", "(Ljava/lang/String;D)V", "getLabel", "()Ljava/lang/String;", "getAmount", "()D", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SpendCategoryEntry {
    public static final int $stable = 0;
    private final double amount;
    private final String label;

    public SpendCategoryEntry(String label, double d10) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
        this.amount = d10;
    }

    public static /* synthetic */ SpendCategoryEntry copy$default(SpendCategoryEntry spendCategoryEntry, String str, double d10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = spendCategoryEntry.label;
        }
        if ((i10 & 2) != 0) {
            d10 = spendCategoryEntry.amount;
        }
        return spendCategoryEntry.copy(str, d10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    public final SpendCategoryEntry copy(String label, double amount) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new SpendCategoryEntry(label, amount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpendCategoryEntry)) {
            return false;
        }
        SpendCategoryEntry spendCategoryEntry = (SpendCategoryEntry) other;
        return Intrinsics.areEqual(this.label, spendCategoryEntry.label) && Double.compare(this.amount, spendCategoryEntry.amount) == 0;
    }

    public final double getAmount() {
        return this.amount;
    }

    public final String getLabel() {
        return this.label;
    }

    public int hashCode() {
        return (this.label.hashCode() * 31) + Double.hashCode(this.amount);
    }

    public String toString() {
        return "SpendCategoryEntry(label=" + this.label + ", amount=" + this.amount + ")";
    }
}
