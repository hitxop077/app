package androidx.compose.foundation.gestures;

import androidx.compose.foundation.TPlO3;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\"\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b2\u00100R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006?"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableElement;", "Landroidx/compose/ui/node/Kuh1mAB7;", "Landroidx/compose/foundation/gestures/QChIE25g;", "Landroidx/compose/foundation/gestures/UvR31Td;", "state", "Landroidx/compose/foundation/gestures/AliKj1I;", "orientation", "Landroidx/compose/foundation/TPlO3;", "overscrollEffect", "", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "reverseDirection", "Landroidx/compose/foundation/gestures/H8UuVVi;", "flingBehavior", "Landroidx/compose/foundation/interaction/VVpVRy;", "interactionSource", "Landroidx/compose/foundation/gestures/HicDZW;", "bringIntoViewSpec", "<init>", "(Landroidx/compose/foundation/gestures/UvR31Td;Landroidx/compose/foundation/gestures/AliKj1I;Landroidx/compose/foundation/TPlO3;ZZLandroidx/compose/foundation/gestures/H8UuVVi;Landroidx/compose/foundation/interaction/VVpVRy;Landroidx/compose/foundation/gestures/HicDZW;)V", "q1ORKN", "()Landroidx/compose/foundation/gestures/QChIE25g;", "node", "", "uTIfLNK0", "(Landroidx/compose/foundation/gestures/QChIE25g;)V", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "zDWsfFRp", "Landroidx/compose/foundation/gestures/UvR31Td;", "getState", "()Landroidx/compose/foundation/gestures/UvR31Td;", "ivfTYNl", "Landroidx/compose/foundation/gestures/AliKj1I;", "getOrientation", "()Landroidx/compose/foundation/gestures/AliKj1I;", "osx7Pl0E", "Landroidx/compose/foundation/TPlO3;", "getOverscrollEffect", "()Landroidx/compose/foundation/TPlO3;", "dUI84", "Z", "getEnabled", "()Z", "oZ7qYn", "getReverseDirection", "rjljd6i", "Landroidx/compose/foundation/gestures/H8UuVVi;", "getFlingBehavior", "()Landroidx/compose/foundation/gestures/H8UuVVi;", "zPJpxWz", "Landroidx/compose/foundation/interaction/VVpVRy;", "getInteractionSource", "()Landroidx/compose/foundation/interaction/VVpVRy;", "qLLw0g", "Landroidx/compose/foundation/gestures/HicDZW;", "getBringIntoViewSpec", "()Landroidx/compose/foundation/gestures/HicDZW;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ScrollableElement extends androidx.compose.ui.node.Kuh1mAB7 {

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public final boolean enabled;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public final AliKj1I orientation;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    public final boolean reverseDirection;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public final TPlO3 overscrollEffect;

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata */
    public final HicDZW bringIntoViewSpec;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    public final H8UuVVi flingBehavior;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public final UvR31Td state;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata */
    public final androidx.compose.foundation.interaction.VVpVRy interactionSource;

    public ScrollableElement(UvR31Td uvR31Td, AliKj1I aliKj1I, TPlO3 tPlO3, boolean z10, boolean z11, H8UuVVi h8UuVVi, androidx.compose.foundation.interaction.VVpVRy vVpVRy, HicDZW hicDZW) {
        this.state = uvR31Td;
        this.orientation = aliKj1I;
        this.overscrollEffect = tPlO3;
        this.enabled = z10;
        this.reverseDirection = z11;
        this.flingBehavior = h8UuVVi;
        this.interactionSource = vVpVRy;
        this.bringIntoViewSpec = hicDZW;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) other;
        return Intrinsics.areEqual(this.state, scrollableElement.state) && this.orientation == scrollableElement.orientation && Intrinsics.areEqual(this.overscrollEffect, scrollableElement.overscrollEffect) && this.enabled == scrollableElement.enabled && this.reverseDirection == scrollableElement.reverseDirection && Intrinsics.areEqual(this.flingBehavior, scrollableElement.flingBehavior) && Intrinsics.areEqual(this.interactionSource, scrollableElement.interactionSource) && Intrinsics.areEqual(this.bringIntoViewSpec, scrollableElement.bringIntoViewSpec);
    }

    public int hashCode() {
        int iHashCode = ((this.state.hashCode() * 31) + this.orientation.hashCode()) * 31;
        TPlO3 tPlO3 = this.overscrollEffect;
        int iHashCode2 = (((((iHashCode + (tPlO3 != null ? tPlO3.hashCode() : 0)) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.reverseDirection)) * 31;
        H8UuVVi h8UuVVi = this.flingBehavior;
        int iHashCode3 = (iHashCode2 + (h8UuVVi != null ? h8UuVVi.hashCode() : 0)) * 31;
        androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.interactionSource;
        int iHashCode4 = (iHashCode3 + (vVpVRy != null ? vVpVRy.hashCode() : 0)) * 31;
        HicDZW hicDZW = this.bringIntoViewSpec;
        return iHashCode4 + (hicDZW != null ? hicDZW.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public QChIE25g zDWsfFRp() {
        return new QChIE25g(this.state, this.overscrollEffect, this.flingBehavior, this.orientation, this.enabled, this.reverseDirection, this.interactionSource, this.bringIntoViewSpec);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void qLLw0g(QChIE25g node) {
        node.l7N8t(this.state, this.orientation, this.overscrollEffect, this.enabled, this.reverseDirection, this.flingBehavior, this.interactionSource, this.bringIntoViewSpec);
    }
}
