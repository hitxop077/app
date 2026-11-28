package androidx.compose.foundation.layout;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BP\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u00038\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b \u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u00038\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b!\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R%\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006&"}, d2 = {"Landroidx/compose/foundation/layout/SizeElement;", "Landroidx/compose/ui/node/Kuh1mAB7;", "Landroidx/compose/foundation/layout/ZIAa4n;", "Lfxz8mb/GU39Hcg;", "minWidth", "minHeight", "maxWidth", "maxHeight", "", "enforceIncoming", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/MCUSO;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "<init>", "(FFFFZLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "q1ORKN", "()Landroidx/compose/foundation/layout/ZIAa4n;", "node", "uTIfLNK0", "(Landroidx/compose/foundation/layout/ZIAa4n;)V", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "zDWsfFRp", "F", "ivfTYNl", "osx7Pl0E", "dUI84", "oZ7qYn", "Z", "rjljd6i", "Lkotlin/jvm/functions/Function1;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class SizeElement extends androidx.compose.ui.node.Kuh1mAB7 {

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public final float maxHeight;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public final float minHeight;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    public final boolean enforceIncoming;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public final float maxWidth;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    public final Function1 inspectorInfo;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public final float minWidth;

    public /* synthetic */ SizeElement(float f10, float f11, float f12, float f13, boolean z10, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, z10, function1);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SizeElement)) {
            return false;
        }
        SizeElement sizeElement = (SizeElement) other;
        return fxz8mb.GU39Hcg.uTIfLNK0(this.minWidth, sizeElement.minWidth) && fxz8mb.GU39Hcg.uTIfLNK0(this.minHeight, sizeElement.minHeight) && fxz8mb.GU39Hcg.uTIfLNK0(this.maxWidth, sizeElement.maxWidth) && fxz8mb.GU39Hcg.uTIfLNK0(this.maxHeight, sizeElement.maxHeight) && this.enforceIncoming == sizeElement.enforceIncoming;
    }

    public int hashCode() {
        return (((((((fxz8mb.GU39Hcg.uYRSwDm(this.minWidth) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.minHeight)) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.maxWidth)) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.maxHeight)) * 31) + Boolean.hashCode(this.enforceIncoming);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public ZIAa4n zDWsfFRp() {
        return new ZIAa4n(this.minWidth, this.minHeight, this.maxWidth, this.maxHeight, this.enforceIncoming, null);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void qLLw0g(ZIAa4n node) {
        node.mtvoSHYx(this.minWidth);
        node.ytuWpJ(this.minHeight);
        node.mpAwBV(this.maxWidth);
        node.ygu2r(this.maxHeight);
        node.aJzbOa5L(this.enforceIncoming);
    }

    public /* synthetic */ SizeElement(float f10, float f11, float f12, float f13, boolean z10, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K() : f10, (i10 & 2) != 0 ? fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K() : f11, (i10 & 4) != 0 ? fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K() : f12, (i10 & 8) != 0 ? fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K() : f13, z10, function1, null);
    }

    public SizeElement(float f10, float f11, float f12, float f13, boolean z10, Function1 function1) {
        this.minWidth = f10;
        this.minHeight = f11;
        this.maxWidth = f12;
        this.maxHeight = f13;
        this.enforceIncoming = z10;
        this.inspectorInfo = function1;
    }
}
