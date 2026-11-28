package androidx.compose.foundation.lazy.layout;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006 "}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateItemElement;", "Landroidx/compose/ui/node/Kuh1mAB7;", "Landroidx/compose/foundation/lazy/layout/HicDZW;", "Landroidx/compose/animation/core/EY5bX;", "", "fadeInSpec", "Lfxz8mb/SFMiYa;", "placementSpec", "fadeOutSpec", "<init>", "(Landroidx/compose/animation/core/EY5bX;Landroidx/compose/animation/core/EY5bX;Landroidx/compose/animation/core/EY5bX;)V", "q1ORKN", "()Landroidx/compose/foundation/lazy/layout/HicDZW;", "node", "", "uTIfLNK0", "(Landroidx/compose/foundation/lazy/layout/HicDZW;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "zDWsfFRp", "Landroidx/compose/animation/core/EY5bX;", "ivfTYNl", "osx7Pl0E", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class LazyLayoutAnimateItemElement extends androidx.compose.ui.node.Kuh1mAB7 {

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    public final androidx.compose.animation.core.EY5bX placementSpec;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata and from toString */
    public final androidx.compose.animation.core.EY5bX fadeOutSpec;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    public final androidx.compose.animation.core.EY5bX fadeInSpec;

    public LazyLayoutAnimateItemElement(androidx.compose.animation.core.EY5bX eY5bX, androidx.compose.animation.core.EY5bX eY5bX2, androidx.compose.animation.core.EY5bX eY5bX3) {
        this.fadeInSpec = eY5bX;
        this.placementSpec = eY5bX2;
        this.fadeOutSpec = eY5bX3;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LazyLayoutAnimateItemElement)) {
            return false;
        }
        LazyLayoutAnimateItemElement lazyLayoutAnimateItemElement = (LazyLayoutAnimateItemElement) other;
        return Intrinsics.areEqual(this.fadeInSpec, lazyLayoutAnimateItemElement.fadeInSpec) && Intrinsics.areEqual(this.placementSpec, lazyLayoutAnimateItemElement.placementSpec) && Intrinsics.areEqual(this.fadeOutSpec, lazyLayoutAnimateItemElement.fadeOutSpec);
    }

    public int hashCode() {
        androidx.compose.animation.core.EY5bX eY5bX = this.fadeInSpec;
        int iHashCode = (eY5bX == null ? 0 : eY5bX.hashCode()) * 31;
        androidx.compose.animation.core.EY5bX eY5bX2 = this.placementSpec;
        int iHashCode2 = (iHashCode + (eY5bX2 == null ? 0 : eY5bX2.hashCode())) * 31;
        androidx.compose.animation.core.EY5bX eY5bX3 = this.fadeOutSpec;
        return iHashCode2 + (eY5bX3 != null ? eY5bX3.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public HicDZW zDWsfFRp() {
        return new HicDZW(this.fadeInSpec, this.placementSpec, this.fadeOutSpec);
    }

    public String toString() {
        return "LazyLayoutAnimateItemElement(fadeInSpec=" + this.fadeInSpec + ", placementSpec=" + this.placementSpec + ", fadeOutSpec=" + this.fadeOutSpec + ')';
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void qLLw0g(HicDZW node) {
        node.mpAwBV(this.fadeInSpec);
        node.mtvoSHYx(this.placementSpec);
        node.ytuWpJ(this.fadeOutSpec);
    }
}
