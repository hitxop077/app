package androidx.compose.foundation.selection;

import androidx.compose.foundation.interaction.VVpVRy;
import androidx.compose.ui.node.Kuh1mAB7;
import androidx.compose.ui.semantics.W7Cnq5;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006*"}, d2 = {"Landroidx/compose/foundation/selection/TriStateToggleableElement;", "Landroidx/compose/ui/node/Kuh1mAB7;", "Landroidx/compose/foundation/selection/XbU7b;", "Ljoef5/MY3jR;", "state", "Landroidx/compose/foundation/interaction/VVpVRy;", "interactionSource", "Landroidx/compose/foundation/Kuh1mAB7;", "indicationNodeFactory", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "Landroidx/compose/ui/semantics/W7Cnq5;", "role", "Lkotlin/Function0;", "", "onClick", "<init>", "(Ljoef5/MY3jR;Landroidx/compose/foundation/interaction/VVpVRy;Landroidx/compose/foundation/Kuh1mAB7;ZLandroidx/compose/ui/semantics/W7Cnq5;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "q1ORKN", "()Landroidx/compose/foundation/selection/XbU7b;", "node", "uTIfLNK0", "(Landroidx/compose/foundation/selection/XbU7b;)V", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "zDWsfFRp", "Ljoef5/MY3jR;", "ivfTYNl", "Landroidx/compose/foundation/interaction/VVpVRy;", "osx7Pl0E", "Landroidx/compose/foundation/Kuh1mAB7;", "dUI84", "Z", "oZ7qYn", "Landroidx/compose/ui/semantics/W7Cnq5;", "rjljd6i", "Lkotlin/jvm/functions/Function0;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class TriStateToggleableElement extends Kuh1mAB7 {

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public final boolean enabled;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public final VVpVRy interactionSource;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    public final W7Cnq5 role;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public final androidx.compose.foundation.Kuh1mAB7 indicationNodeFactory;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    public final Function0 onClick;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public final joef5.MY3jR state;

    public /* synthetic */ TriStateToggleableElement(joef5.MY3jR mY3jR, VVpVRy vVpVRy, androidx.compose.foundation.Kuh1mAB7 kuh1mAB7, boolean z10, W7Cnq5 w7Cnq5, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(mY3jR, vVpVRy, kuh1mAB7, z10, w7Cnq5, function0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || TriStateToggleableElement.class != other.getClass()) {
            return false;
        }
        TriStateToggleableElement triStateToggleableElement = (TriStateToggleableElement) other;
        return this.state == triStateToggleableElement.state && Intrinsics.areEqual(this.interactionSource, triStateToggleableElement.interactionSource) && Intrinsics.areEqual(this.indicationNodeFactory, triStateToggleableElement.indicationNodeFactory) && this.enabled == triStateToggleableElement.enabled && Intrinsics.areEqual(this.role, triStateToggleableElement.role) && this.onClick == triStateToggleableElement.onClick;
    }

    public int hashCode() {
        int iHashCode = this.state.hashCode() * 31;
        VVpVRy vVpVRy = this.interactionSource;
        int iHashCode2 = (iHashCode + (vVpVRy != null ? vVpVRy.hashCode() : 0)) * 31;
        androidx.compose.foundation.Kuh1mAB7 kuh1mAB7 = this.indicationNodeFactory;
        int iHashCode3 = (((iHashCode2 + (kuh1mAB7 != null ? kuh1mAB7.hashCode() : 0)) * 31) + Boolean.hashCode(this.enabled)) * 31;
        W7Cnq5 w7Cnq5 = this.role;
        return ((iHashCode3 + (w7Cnq5 != null ? W7Cnq5.q1ORKN(w7Cnq5.uYRSwDm()) : 0)) * 31) + this.onClick.hashCode();
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public XbU7b zDWsfFRp() {
        return new XbU7b(this.state, this.interactionSource, this.indicationNodeFactory, this.enabled, this.role, this.onClick, null);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void qLLw0g(XbU7b node) {
        node.mam7B(this.state, this.interactionSource, this.indicationNodeFactory, this.enabled, this.role, this.onClick);
    }

    public TriStateToggleableElement(joef5.MY3jR mY3jR, VVpVRy vVpVRy, androidx.compose.foundation.Kuh1mAB7 kuh1mAB7, boolean z10, W7Cnq5 w7Cnq5, Function0 function0) {
        this.state = mY3jR;
        this.interactionSource = vVpVRy;
        this.indicationNodeFactory = kuh1mAB7;
        this.enabled = z10;
        this.role = w7Cnq5;
        this.onClick = function0;
    }
}
