package androidx.compose.foundation.layout;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Landroidx/compose/foundation/layout/FillElement;", "Landroidx/compose/ui/node/Kuh1mAB7;", "Landroidx/compose/foundation/layout/H8UuVVi;", "Landroidx/compose/foundation/layout/Jg4Z0Io9;", "direction", "", "fraction", "", "inspectorName", "<init>", "(Landroidx/compose/foundation/layout/Jg4Z0Io9;FLjava/lang/String;)V", "q1ORKN", "()Landroidx/compose/foundation/layout/H8UuVVi;", "node", "", "uTIfLNK0", "(Landroidx/compose/foundation/layout/H8UuVVi;)V", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "zDWsfFRp", "Landroidx/compose/foundation/layout/Jg4Z0Io9;", "ivfTYNl", "F", "osx7Pl0E", "Ljava/lang/String;", "dUI84", "MY3jR", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class FillElement extends androidx.compose.ui.node.Kuh1mAB7 {

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public final float fraction;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public final String inspectorName;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public final Jg4Z0Io9 direction;

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.FillElement$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FillElement aXYSYCVY(float f10) {
            return new FillElement(Jg4Z0Io9.Both, f10, "fillMaxSize");
        }

        public final FillElement eLbhX59K(float f10) {
            return new FillElement(Jg4Z0Io9.Horizontal, f10, "fillMaxWidth");
        }

        public final FillElement eszJ2B0a(float f10) {
            return new FillElement(Jg4Z0Io9.Vertical, f10, "fillMaxHeight");
        }

        public Companion() {
        }
    }

    public FillElement(Jg4Z0Io9 jg4Z0Io9, float f10, String str) {
        this.direction = jg4Z0Io9;
        this.fraction = f10;
        this.inspectorName = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FillElement)) {
            return false;
        }
        FillElement fillElement = (FillElement) other;
        return this.direction == fillElement.direction && this.fraction == fillElement.fraction;
    }

    public int hashCode() {
        return (this.direction.hashCode() * 31) + Float.hashCode(this.fraction);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public H8UuVVi zDWsfFRp() {
        return new H8UuVVi(this.direction, this.fraction);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void qLLw0g(H8UuVVi node) {
        node.mbqfW(this.direction);
        node.aJzbOa5L(this.fraction);
    }
}
