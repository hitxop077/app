package androidx.compose.foundation.gestures;

import androidx.compose.foundation.TPlO3;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002BK\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\n\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\r\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010$R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, d2 = {"Landroidx/compose/foundation/gestures/AnchoredDraggableElement;", "T", "Landroidx/compose/ui/node/Kuh1mAB7;", "Landroidx/compose/foundation/gestures/LNd998w;", "Landroidx/compose/foundation/gestures/N1vNRFSd;", "state", "Landroidx/compose/foundation/gestures/AliKj1I;", "orientation", "", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "reverseDirection", "Landroidx/compose/foundation/interaction/VVpVRy;", "interactionSource", "startDragImmediately", "Landroidx/compose/foundation/TPlO3;", "overscrollEffect", "<init>", "(Landroidx/compose/foundation/gestures/N1vNRFSd;Landroidx/compose/foundation/gestures/AliKj1I;ZLjava/lang/Boolean;Landroidx/compose/foundation/interaction/VVpVRy;ZLandroidx/compose/foundation/TPlO3;)V", "q1ORKN", "()Landroidx/compose/foundation/gestures/LNd998w;", "node", "", "uTIfLNK0", "(Landroidx/compose/foundation/gestures/LNd998w;)V", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "zDWsfFRp", "Landroidx/compose/foundation/gestures/N1vNRFSd;", "ivfTYNl", "Landroidx/compose/foundation/gestures/AliKj1I;", "osx7Pl0E", "Z", "dUI84", "Ljava/lang/Boolean;", "oZ7qYn", "Landroidx/compose/foundation/interaction/VVpVRy;", "rjljd6i", "zPJpxWz", "Landroidx/compose/foundation/TPlO3;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class AnchoredDraggableElement<T> extends androidx.compose.ui.node.Kuh1mAB7 {

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public final Boolean reverseDirection;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public final AliKj1I orientation;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    public final androidx.compose.foundation.interaction.VVpVRy interactionSource;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public final boolean enabled;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    public final boolean startDragImmediately;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public final N1vNRFSd state;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata */
    public final TPlO3 overscrollEffect;

    public AnchoredDraggableElement(N1vNRFSd n1vNRFSd, AliKj1I aliKj1I, boolean z10, Boolean bool, androidx.compose.foundation.interaction.VVpVRy vVpVRy, boolean z11, TPlO3 tPlO3) {
        this.state = n1vNRFSd;
        this.orientation = aliKj1I;
        this.enabled = z10;
        this.reverseDirection = bool;
        this.interactionSource = vVpVRy;
        this.startDragImmediately = z11;
        this.overscrollEffect = tPlO3;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnchoredDraggableElement)) {
            return false;
        }
        AnchoredDraggableElement anchoredDraggableElement = (AnchoredDraggableElement) other;
        return Intrinsics.areEqual(this.state, anchoredDraggableElement.state) && this.orientation == anchoredDraggableElement.orientation && this.enabled == anchoredDraggableElement.enabled && Intrinsics.areEqual(this.reverseDirection, anchoredDraggableElement.reverseDirection) && Intrinsics.areEqual(this.interactionSource, anchoredDraggableElement.interactionSource) && this.startDragImmediately == anchoredDraggableElement.startDragImmediately && Intrinsics.areEqual(this.overscrollEffect, anchoredDraggableElement.overscrollEffect);
    }

    public int hashCode() {
        int iHashCode = ((((this.state.hashCode() * 31) + this.orientation.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31;
        Boolean bool = this.reverseDirection;
        int iHashCode2 = (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31;
        androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.interactionSource;
        int iHashCode3 = (((iHashCode2 + (vVpVRy != null ? vVpVRy.hashCode() : 0)) * 31) + Boolean.hashCode(this.startDragImmediately)) * 31;
        TPlO3 tPlO3 = this.overscrollEffect;
        return iHashCode3 + (tPlO3 != null ? tPlO3.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public LNd998w zDWsfFRp() {
        return new LNd998w(this.state, this.orientation, this.enabled, this.reverseDirection, this.interactionSource, this.overscrollEffect, this.startDragImmediately);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void qLLw0g(LNd998w node) {
        node.ahGz5t(this.state, this.orientation, this.enabled, this.reverseDirection, this.interactionSource, this.overscrollEffect, this.startDragImmediately);
    }
}
