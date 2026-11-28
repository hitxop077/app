package androidx.compose.foundation.selection;

import androidx.compose.foundation.interaction.VVpVRy;
import androidx.compose.ui.node.Kuh1mAB7;
import androidx.compose.ui.semantics.W7Cnq5;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\t\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b$\u0010%R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006("}, d2 = {"Landroidx/compose/foundation/selection/ToggleableElement;", "Landroidx/compose/ui/node/Kuh1mAB7;", "Landroidx/compose/foundation/selection/N1vNRFSd;", "", "value", "Landroidx/compose/foundation/interaction/VVpVRy;", "interactionSource", "Landroidx/compose/foundation/Kuh1mAB7;", "indicationNodeFactory", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "Landroidx/compose/ui/semantics/W7Cnq5;", "role", "Lkotlin/Function1;", "", "onValueChange", "<init>", "(ZLandroidx/compose/foundation/interaction/VVpVRy;Landroidx/compose/foundation/Kuh1mAB7;ZLandroidx/compose/ui/semantics/W7Cnq5;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "q1ORKN", "()Landroidx/compose/foundation/selection/N1vNRFSd;", "node", "uTIfLNK0", "(Landroidx/compose/foundation/selection/N1vNRFSd;)V", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "zDWsfFRp", "Z", "ivfTYNl", "Landroidx/compose/foundation/interaction/VVpVRy;", "osx7Pl0E", "Landroidx/compose/foundation/Kuh1mAB7;", "dUI84", "oZ7qYn", "Landroidx/compose/ui/semantics/W7Cnq5;", "rjljd6i", "Lkotlin/jvm/functions/Function1;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ToggleableElement extends Kuh1mAB7 {

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public final boolean enabled;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public final VVpVRy interactionSource;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    public final W7Cnq5 role;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public final androidx.compose.foundation.Kuh1mAB7 indicationNodeFactory;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    public final Function1 onValueChange;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public final boolean value;

    public /* synthetic */ ToggleableElement(boolean z10, VVpVRy vVpVRy, androidx.compose.foundation.Kuh1mAB7 kuh1mAB7, boolean z11, W7Cnq5 w7Cnq5, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, vVpVRy, kuh1mAB7, z11, w7Cnq5, function1);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || ToggleableElement.class != other.getClass()) {
            return false;
        }
        ToggleableElement toggleableElement = (ToggleableElement) other;
        return this.value == toggleableElement.value && Intrinsics.areEqual(this.interactionSource, toggleableElement.interactionSource) && Intrinsics.areEqual(this.indicationNodeFactory, toggleableElement.indicationNodeFactory) && this.enabled == toggleableElement.enabled && Intrinsics.areEqual(this.role, toggleableElement.role) && this.onValueChange == toggleableElement.onValueChange;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.value) * 31;
        VVpVRy vVpVRy = this.interactionSource;
        int iHashCode2 = (iHashCode + (vVpVRy != null ? vVpVRy.hashCode() : 0)) * 31;
        androidx.compose.foundation.Kuh1mAB7 kuh1mAB7 = this.indicationNodeFactory;
        int iHashCode3 = (((iHashCode2 + (kuh1mAB7 != null ? kuh1mAB7.hashCode() : 0)) * 31) + Boolean.hashCode(this.enabled)) * 31;
        W7Cnq5 w7Cnq5 = this.role;
        return ((iHashCode3 + (w7Cnq5 != null ? W7Cnq5.q1ORKN(w7Cnq5.uYRSwDm()) : 0)) * 31) + this.onValueChange.hashCode();
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd zDWsfFRp() {
        return new N1vNRFSd(this.value, this.interactionSource, this.indicationNodeFactory, this.enabled, this.role, this.onValueChange, null);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void qLLw0g(N1vNRFSd node) {
        node.b1ka9(this.value, this.interactionSource, this.indicationNodeFactory, this.enabled, this.role, this.onValueChange);
    }

    public ToggleableElement(boolean z10, VVpVRy vVpVRy, androidx.compose.foundation.Kuh1mAB7 kuh1mAB7, boolean z11, W7Cnq5 w7Cnq5, Function1 function1) {
        this.value = z10;
        this.interactionSource = vVpVRy;
        this.indicationNodeFactory = kuh1mAB7;
        this.enabled = z11;
        this.role = w7Cnq5;
        this.onValueChange = function1;
    }
}
