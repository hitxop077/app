package androidx.compose.material3;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Landroidx/compose/material3/ThumbElement;", "Landroidx/compose/ui/node/Kuh1mAB7;", "Landroidx/compose/material3/IDClkQ0;", "Landroidx/compose/foundation/interaction/Lx1jI;", "interactionSource", "", "checked", "<init>", "(Landroidx/compose/foundation/interaction/Lx1jI;Z)V", "q1ORKN", "()Landroidx/compose/material3/IDClkQ0;", "node", "", "uTIfLNK0", "(Landroidx/compose/material3/IDClkQ0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "zDWsfFRp", "Landroidx/compose/foundation/interaction/Lx1jI;", "getInteractionSource", "()Landroidx/compose/foundation/interaction/Lx1jI;", "ivfTYNl", "Z", "getChecked", "()Z", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class ThumbElement extends androidx.compose.ui.node.Kuh1mAB7 {

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    public final boolean checked;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    public final androidx.compose.foundation.interaction.Lx1jI interactionSource;

    public ThumbElement(androidx.compose.foundation.interaction.Lx1jI lx1jI, boolean z10) {
        this.interactionSource = lx1jI;
        this.checked = z10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThumbElement)) {
            return false;
        }
        ThumbElement thumbElement = (ThumbElement) other;
        return Intrinsics.areEqual(this.interactionSource, thumbElement.interactionSource) && this.checked == thumbElement.checked;
    }

    public int hashCode() {
        return (this.interactionSource.hashCode() * 31) + Boolean.hashCode(this.checked);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public IDClkQ0 zDWsfFRp() {
        return new IDClkQ0(this.interactionSource, this.checked);
    }

    public String toString() {
        return "ThumbElement(interactionSource=" + this.interactionSource + ", checked=" + this.checked + ')';
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void qLLw0g(IDClkQ0 node) {
        node.j7Fl83(this.interactionSource);
        if (node.ytuWpJ() != this.checked) {
            androidx.compose.ui.node.GMtmhHQ.aXYSYCVY(node);
        }
        node.xtQACAHT(this.checked);
        node.ywA25jds();
    }
}
