package androidx.compose.foundation;

import androidx.compose.ui.graphics.H2DWl;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0004\u001a\u00020\u00038\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006("}, d2 = {"Landroidx/compose/foundation/BorderModifierNodeElement;", "Landroidx/compose/ui/node/Kuh1mAB7;", "Landroidx/compose/foundation/HicDZW;", "Lfxz8mb/GU39Hcg;", p497q7.SFMiYa.WIDTH, "Landroidx/compose/ui/graphics/BcXKTU;", "brush", "Landroidx/compose/ui/graphics/H2DWl;", "shape", "<init>", "(FLandroidx/compose/ui/graphics/BcXKTU;Landroidx/compose/ui/graphics/H2DWl;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "q1ORKN", "()Landroidx/compose/foundation/HicDZW;", "node", "", "uTIfLNK0", "(Landroidx/compose/foundation/HicDZW;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "zDWsfFRp", "F", "getWidth-D9Ej5fM", "()F", "ivfTYNl", "Landroidx/compose/ui/graphics/BcXKTU;", "getBrush", "()Landroidx/compose/ui/graphics/BcXKTU;", "osx7Pl0E", "Landroidx/compose/ui/graphics/H2DWl;", "getShape", "()Landroidx/compose/ui/graphics/H2DWl;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class BorderModifierNodeElement extends androidx.compose.ui.node.Kuh1mAB7 {

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    public final androidx.compose.ui.graphics.BcXKTU brush;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata and from toString */
    public final H2DWl shape;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    public final float width;

    public /* synthetic */ BorderModifierNodeElement(float f10, androidx.compose.ui.graphics.BcXKTU bcXKTU, H2DWl h2DWl, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, bcXKTU, h2DWl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BorderModifierNodeElement)) {
            return false;
        }
        BorderModifierNodeElement borderModifierNodeElement = (BorderModifierNodeElement) other;
        return fxz8mb.GU39Hcg.uTIfLNK0(this.width, borderModifierNodeElement.width) && Intrinsics.areEqual(this.brush, borderModifierNodeElement.brush) && Intrinsics.areEqual(this.shape, borderModifierNodeElement.shape);
    }

    public int hashCode() {
        return (((fxz8mb.GU39Hcg.uYRSwDm(this.width) * 31) + this.brush.hashCode()) * 31) + this.shape.hashCode();
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public HicDZW zDWsfFRp() {
        return new HicDZW(this.width, this.brush, this.shape, null);
    }

    public String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) fxz8mb.GU39Hcg.yxejkub(this.width)) + ", brush=" + this.brush + ", shape=" + this.shape + ')';
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void qLLw0g(HicDZW node) {
        node.yFlnvGrD(this.width);
        node.jG8vLKI(this.brush);
        node.nZaGFW(this.shape);
    }

    public BorderModifierNodeElement(float f10, androidx.compose.ui.graphics.BcXKTU bcXKTU, H2DWl h2DWl) {
        this.width = f10;
        this.brush = bcXKTU;
        this.shape = h2DWl;
    }
}
