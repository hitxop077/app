package androidx.compose.foundation.lazy;

import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.ui.node.Kuh1mAB7;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Landroidx/compose/foundation/lazy/ParentSizeElement;", "Landroidx/compose/ui/node/Kuh1mAB7;", "Landroidx/compose/foundation/lazy/ItX6BnZf;", "", "fraction", "Landroidx/compose/runtime/QwG7ExJ;", "", "widthState", "heightState", "", "inspectorName", "<init>", "(FLandroidx/compose/runtime/QwG7ExJ;Landroidx/compose/runtime/QwG7ExJ;Ljava/lang/String;)V", "q1ORKN", "()Landroidx/compose/foundation/lazy/ItX6BnZf;", "node", "", "uTIfLNK0", "(Landroidx/compose/foundation/lazy/ItX6BnZf;)V", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "hashCode", "()I", "zDWsfFRp", "F", "getFraction", "()F", "ivfTYNl", "Landroidx/compose/runtime/QwG7ExJ;", "getWidthState", "()Landroidx/compose/runtime/QwG7ExJ;", "osx7Pl0E", "getHeightState", "dUI84", "Ljava/lang/String;", "getInspectorName", "()Ljava/lang/String;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ParentSizeElement extends Kuh1mAB7 {

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public final String inspectorName;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public final QwG7ExJ widthState;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public final QwG7ExJ heightState;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public final float fraction;

    public /* synthetic */ ParentSizeElement(float f10, QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, (i10 & 2) != 0 ? null : qwG7ExJ, (i10 & 4) != 0 ? null : qwG7ExJ2, str);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParentSizeElement)) {
            return false;
        }
        ParentSizeElement parentSizeElement = (ParentSizeElement) other;
        return this.fraction == parentSizeElement.fraction && Intrinsics.areEqual(this.widthState, parentSizeElement.widthState) && Intrinsics.areEqual(this.heightState, parentSizeElement.heightState);
    }

    public int hashCode() {
        QwG7ExJ qwG7ExJ = this.widthState;
        int iHashCode = (qwG7ExJ != null ? qwG7ExJ.hashCode() : 0) * 31;
        QwG7ExJ qwG7ExJ2 = this.heightState;
        return ((iHashCode + (qwG7ExJ2 != null ? qwG7ExJ2.hashCode() : 0)) * 31) + Float.hashCode(this.fraction);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public ItX6BnZf zDWsfFRp() {
        return new ItX6BnZf(this.fraction, this.widthState, this.heightState);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void qLLw0g(ItX6BnZf node) {
        node.mbqfW(this.fraction);
        node.ygu2r(this.widthState);
        node.aJzbOa5L(this.heightState);
    }

    public ParentSizeElement(float f10, QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2, String str) {
        this.fraction = f10;
        this.widthState = qwG7ExJ;
        this.heightState = qwG7ExJ2;
        this.inspectorName = str;
    }
}
