package net.one97.paytm.passbook.uthlisting.spendbar.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\tHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016¨\u0006!"}, d2 = {"Lnet/one97/paytm/passbook/uthlisting/spendbar/model/SpendBarSegment;", "", "label", "", "amount", "", "fraction", "", "colorIndex", "", "isOthers", "", "<init>", "(Ljava/lang/String;DFIZ)V", "getLabel", "()Ljava/lang/String;", "getAmount", "()D", "getFraction", "()F", "getColorIndex", "()I", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SpendBarSegment {
    public static final int $stable = 0;
    private final double amount;
    private final int colorIndex;
    private final float fraction;
    private final boolean isOthers;
    private final String label;

    public SpendBarSegment(String label, double d10, float f10, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
        this.amount = d10;
        this.fraction = f10;
        this.colorIndex = i10;
        this.isOthers = z10;
    }

    public static /* synthetic */ SpendBarSegment copy$default(SpendBarSegment spendBarSegment, String str, double d10, float f10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = spendBarSegment.label;
        }
        if ((i11 & 2) != 0) {
            d10 = spendBarSegment.amount;
        }
        if ((i11 & 4) != 0) {
            f10 = spendBarSegment.fraction;
        }
        if ((i11 & 8) != 0) {
            i10 = spendBarSegment.colorIndex;
        }
        if ((i11 & 16) != 0) {
            z10 = spendBarSegment.isOthers;
        }
        boolean z11 = z10;
        float f11 = f10;
        return spendBarSegment.copy(str, d10, f11, i10, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getFraction() {
        return this.fraction;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getColorIndex() {
        return this.colorIndex;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsOthers() {
        return this.isOthers;
    }

    public final SpendBarSegment copy(String label, double amount, float fraction, int colorIndex, boolean isOthers) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new SpendBarSegment(label, amount, fraction, colorIndex, isOthers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpendBarSegment)) {
            return false;
        }
        SpendBarSegment spendBarSegment = (SpendBarSegment) other;
        return Intrinsics.areEqual(this.label, spendBarSegment.label) && Double.compare(this.amount, spendBarSegment.amount) == 0 && Float.compare(this.fraction, spendBarSegment.fraction) == 0 && this.colorIndex == spendBarSegment.colorIndex && this.isOthers == spendBarSegment.isOthers;
    }

    public final double getAmount() {
        return this.amount;
    }

    public final int getColorIndex() {
        return this.colorIndex;
    }

    public final float getFraction() {
        return this.fraction;
    }

    public final String getLabel() {
        return this.label;
    }

    public int hashCode() {
        return (((((((this.label.hashCode() * 31) + Double.hashCode(this.amount)) * 31) + Float.hashCode(this.fraction)) * 31) + Integer.hashCode(this.colorIndex)) * 31) + Boolean.hashCode(this.isOthers);
    }

    public final boolean isOthers() {
        return this.isOthers;
    }

    public String toString() {
        return "SpendBarSegment(label=" + this.label + ", amount=" + this.amount + ", fraction=" + this.fraction + ", colorIndex=" + this.colorIndex + ", isOthers=" + this.isOthers + ")";
    }

    public /* synthetic */ SpendBarSegment(String str, double d10, float f10, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, d10, f10, (i11 & 8) != 0 ? 0 : i10, (i11 & 16) != 0 ? false : z10);
    }
}
