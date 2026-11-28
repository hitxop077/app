package androidx.compose.foundation;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/IndicationModifierElement;", "Landroidx/compose/ui/node/Kuh1mAB7;", "Landroidx/compose/foundation/FsJiNjAN;", "Landroidx/compose/foundation/interaction/Lx1jI;", "interactionSource", "Landroidx/compose/foundation/Kuh1mAB7;", "indication", "<init>", "(Landroidx/compose/foundation/interaction/Lx1jI;Landroidx/compose/foundation/Kuh1mAB7;)V", "q1ORKN", "()Landroidx/compose/foundation/FsJiNjAN;", "node", "", "uTIfLNK0", "(Landroidx/compose/foundation/FsJiNjAN;)V", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "zDWsfFRp", "Landroidx/compose/foundation/interaction/Lx1jI;", "ivfTYNl", "Landroidx/compose/foundation/Kuh1mAB7;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class IndicationModifierElement extends androidx.compose.ui.node.Kuh1mAB7 {

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public final Kuh1mAB7 indication;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public final androidx.compose.foundation.interaction.Lx1jI interactionSource;

    public IndicationModifierElement(androidx.compose.foundation.interaction.Lx1jI lx1jI, Kuh1mAB7 kuh1mAB7) {
        this.interactionSource = lx1jI;
        this.indication = kuh1mAB7;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IndicationModifierElement)) {
            return false;
        }
        IndicationModifierElement indicationModifierElement = (IndicationModifierElement) other;
        return Intrinsics.areEqual(this.interactionSource, indicationModifierElement.interactionSource) && Intrinsics.areEqual(this.indication, indicationModifierElement.indication);
    }

    public int hashCode() {
        return (this.interactionSource.hashCode() * 31) + this.indication.hashCode();
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public FsJiNjAN zDWsfFRp() {
        return new FsJiNjAN(this.indication.create(this.interactionSource));
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void qLLw0g(FsJiNjAN node) {
        node.xtQACAHT(this.indication.create(this.interactionSource));
    }
}
