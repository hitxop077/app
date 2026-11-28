package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.H2DWl;
import androidx.compose.ui.graphics.JmDWKvbs;
import androidx.compose.ui.graphics.ROakya;
import androidx.compose.ui.node.Kuh1mAB7;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ \u0010!\u001a\u0013\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00110\u001e¢\u0006\u0002\b H\u0002¢\u0006\u0004\b!\u0010\"R\u001d\u0010\u0004\u001a\u00020\u00038\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001d\u0010\n\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001d\u0010\u000b\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b4\u00102\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00065"}, d2 = {"Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;", "Landroidx/compose/ui/node/Kuh1mAB7;", "Landroidx/compose/ui/graphics/ROakya;", "Lfxz8mb/GU39Hcg;", "elevation", "Landroidx/compose/ui/graphics/H2DWl;", "shape", "", "clip", "Landroidx/compose/ui/graphics/ANa7XE;", "ambientColor", "spotColor", "<init>", "(FLandroidx/compose/ui/graphics/H2DWl;ZJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "q1ORKN", "()Landroidx/compose/ui/graphics/ROakya;", "node", "", "n84TFkA9", "(Landroidx/compose/ui/graphics/ROakya;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/JmDWKvbs;", "Lkotlin/ExtensionFunctionType;", "uTIfLNK0", "()Lkotlin/jvm/functions/Function1;", "zDWsfFRp", "F", "mTWLV", "()F", "ivfTYNl", "Landroidx/compose/ui/graphics/H2DWl;", "rJCQt16", "()Landroidx/compose/ui/graphics/H2DWl;", "osx7Pl0E", "Z", "yxejkub", "()Z", "dUI84", "J", "uYRSwDm", "()J", "oZ7qYn", "rtsRj", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ShadowGraphicsLayerElement extends Kuh1mAB7 {

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata and from toString */
    public final long ambientColor;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    public final H2DWl shape;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata and from toString */
    public final long spotColor;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata and from toString */
    public final boolean clip;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    public final float elevation;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((JmDWKvbs) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(JmDWKvbs jmDWKvbs) {
            jmDWKvbs.rtsRj(jmDWKvbs.wsnPLH(ShadowGraphicsLayerElement.this.getElevation()));
            jmDWKvbs.nZaGFW(ShadowGraphicsLayerElement.this.getShape());
            jmDWKvbs.rJCQt16(ShadowGraphicsLayerElement.this.getClip());
            jmDWKvbs.nyeBEo(ShadowGraphicsLayerElement.this.getAmbientColor());
            jmDWKvbs.jdF33N(ShadowGraphicsLayerElement.this.getSpotColor());
        }
    }

    public /* synthetic */ ShadowGraphicsLayerElement(float f10, H2DWl h2DWl, boolean z10, long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, h2DWl, z10, j10, j11);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShadowGraphicsLayerElement)) {
            return false;
        }
        ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) other;
        return fxz8mb.GU39Hcg.uTIfLNK0(this.elevation, shadowGraphicsLayerElement.elevation) && Intrinsics.areEqual(this.shape, shadowGraphicsLayerElement.shape) && this.clip == shadowGraphicsLayerElement.clip && ANa7XE.yxejkub(this.ambientColor, shadowGraphicsLayerElement.ambientColor) && ANa7XE.yxejkub(this.spotColor, shadowGraphicsLayerElement.spotColor);
    }

    public int hashCode() {
        return (((((((fxz8mb.GU39Hcg.uYRSwDm(this.elevation) * 31) + this.shape.hashCode()) * 31) + Boolean.hashCode(this.clip)) * 31) + ANa7XE.n84TFkA9(this.ambientColor)) * 31) + ANa7XE.n84TFkA9(this.spotColor);
    }

    /* JADX INFO: renamed from: mTWLV, reason: from getter */
    public final float getElevation() {
        return this.elevation;
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: n84TFkA9, reason: merged with bridge method [inline-methods] */
    public void qLLw0g(ROakya node) {
        node.ygu2r(uTIfLNK0());
        node.aJzbOa5L();
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public ROakya zDWsfFRp() {
        return new ROakya(uTIfLNK0());
    }

    /* JADX INFO: renamed from: rJCQt16, reason: from getter */
    public final H2DWl getShape() {
        return this.shape;
    }

    /* JADX INFO: renamed from: rtsRj, reason: from getter */
    public final long getSpotColor() {
        return this.spotColor;
    }

    public String toString() {
        return "ShadowGraphicsLayerElement(elevation=" + ((Object) fxz8mb.GU39Hcg.yxejkub(this.elevation)) + ", shape=" + this.shape + ", clip=" + this.clip + ", ambientColor=" + ((Object) ANa7XE.bsO5Vo(this.ambientColor)) + ", spotColor=" + ((Object) ANa7XE.bsO5Vo(this.spotColor)) + ')';
    }

    public final Function1 uTIfLNK0() {
        return new MY3jR();
    }

    /* JADX INFO: renamed from: uYRSwDm, reason: from getter */
    public final long getAmbientColor() {
        return this.ambientColor;
    }

    /* JADX INFO: renamed from: yxejkub, reason: from getter */
    public final boolean getClip() {
        return this.clip;
    }

    public ShadowGraphicsLayerElement(float f10, H2DWl h2DWl, boolean z10, long j10, long j11) {
        this.elevation = f10;
        this.shape = h2DWl;
        this.clip = z10;
        this.ambientColor = j10;
        this.spotColor = j11;
    }
}
