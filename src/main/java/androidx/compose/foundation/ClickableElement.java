package androidx.compose.foundation;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006*"}, d2 = {"Landroidx/compose/foundation/ClickableElement;", "Landroidx/compose/ui/node/Kuh1mAB7;", "Landroidx/compose/foundation/U080F;", "Landroidx/compose/foundation/interaction/VVpVRy;", "interactionSource", "Landroidx/compose/foundation/Kuh1mAB7;", "indicationNodeFactory", "", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "", "onClickLabel", "Landroidx/compose/ui/semantics/W7Cnq5;", "role", "Lkotlin/Function0;", "", "onClick", "<init>", "(Landroidx/compose/foundation/interaction/VVpVRy;Landroidx/compose/foundation/Kuh1mAB7;ZLjava/lang/String;Landroidx/compose/ui/semantics/W7Cnq5;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "q1ORKN", "()Landroidx/compose/foundation/U080F;", "node", "uTIfLNK0", "(Landroidx/compose/foundation/U080F;)V", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "zDWsfFRp", "Landroidx/compose/foundation/interaction/VVpVRy;", "ivfTYNl", "Landroidx/compose/foundation/Kuh1mAB7;", "osx7Pl0E", "Z", "dUI84", "Ljava/lang/String;", "oZ7qYn", "Landroidx/compose/ui/semantics/W7Cnq5;", "rjljd6i", "Lkotlin/jvm/functions/Function0;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ClickableElement extends androidx.compose.ui.node.Kuh1mAB7 {

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public final String onClickLabel;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public final Kuh1mAB7 indicationNodeFactory;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    public final androidx.compose.ui.semantics.W7Cnq5 role;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public final boolean enabled;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    public final Function0 onClick;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public final androidx.compose.foundation.interaction.VVpVRy interactionSource;

    public /* synthetic */ ClickableElement(androidx.compose.foundation.interaction.VVpVRy vVpVRy, Kuh1mAB7 kuh1mAB7, boolean z10, String str, androidx.compose.ui.semantics.W7Cnq5 w7Cnq5, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(vVpVRy, kuh1mAB7, z10, str, w7Cnq5, function0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || ClickableElement.class != other.getClass()) {
            return false;
        }
        ClickableElement clickableElement = (ClickableElement) other;
        return Intrinsics.areEqual(this.interactionSource, clickableElement.interactionSource) && Intrinsics.areEqual(this.indicationNodeFactory, clickableElement.indicationNodeFactory) && this.enabled == clickableElement.enabled && Intrinsics.areEqual(this.onClickLabel, clickableElement.onClickLabel) && Intrinsics.areEqual(this.role, clickableElement.role) && this.onClick == clickableElement.onClick;
    }

    public int hashCode() {
        androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.interactionSource;
        int iHashCode = (vVpVRy != null ? vVpVRy.hashCode() : 0) * 31;
        Kuh1mAB7 kuh1mAB7 = this.indicationNodeFactory;
        int iHashCode2 = (((iHashCode + (kuh1mAB7 != null ? kuh1mAB7.hashCode() : 0)) * 31) + Boolean.hashCode(this.enabled)) * 31;
        String str = this.onClickLabel;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        androidx.compose.ui.semantics.W7Cnq5 w7Cnq5 = this.role;
        return ((iHashCode3 + (w7Cnq5 != null ? androidx.compose.ui.semantics.W7Cnq5.q1ORKN(w7Cnq5.uYRSwDm()) : 0)) * 31) + this.onClick.hashCode();
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public U080F zDWsfFRp() {
        return new U080F(this.interactionSource, this.indicationNodeFactory, this.enabled, this.onClickLabel, this.role, this.onClick, null);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void qLLw0g(U080F node) {
        node.c8t6q(this.interactionSource, this.indicationNodeFactory, this.enabled, this.onClickLabel, this.role, this.onClick);
    }

    public ClickableElement(androidx.compose.foundation.interaction.VVpVRy vVpVRy, Kuh1mAB7 kuh1mAB7, boolean z10, String str, androidx.compose.ui.semantics.W7Cnq5 w7Cnq5, Function0 function0) {
        this.interactionSource = vVpVRy;
        this.indicationNodeFactory = kuh1mAB7;
        this.enabled = z10;
        this.onClickLabel = str;
        this.role = w7Cnq5;
        this.onClick = function0;
    }
}
