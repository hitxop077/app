package androidx.compose.ui.graphics;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b/\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0091\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\u00122\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b2\u00100R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b4\u00100R\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b5\u0010.\u001a\u0004\b6\u00100R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b7\u0010.\u001a\u0004\b8\u00100R\u0017\u0010\t\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b9\u0010.\u001a\u0004\b:\u00100R\u0017\u0010\n\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b;\u0010.\u001a\u0004\b<\u00100R\u0017\u0010\u000b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b=\u0010.\u001a\u0004\b>\u00100R\u0017\u0010\f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001d\u0010.\u001a\u0004\b?\u00100R\u0017\u0010\r\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b!\u0010.\u001a\u0004\b@\u00100R\u001d\u0010\u000f\u001a\u00020\u000e8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001d\u0010\u0017\u001a\u00020\u00168\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bQ\u0010B\u001a\u0004\bR\u0010DR\u001d\u0010\u0018\u001a\u00020\u00168\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bS\u0010B\u001a\u0004\bT\u0010DR\u001d\u0010\u001a\u001a\u00020\u00198\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010(\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006X"}, d2 = {"Landroidx/compose/ui/graphics/GraphicsLayerElement;", "Landroidx/compose/ui/node/Kuh1mAB7;", "Landroidx/compose/ui/graphics/JjvEnYw;", "", "scaleX", "scaleY", "alpha", "translationX", "translationY", "shadowElevation", "rotationX", "rotationY", "rotationZ", "cameraDistance", "Landroidx/compose/ui/graphics/GOAYge;", "transformOrigin", "Landroidx/compose/ui/graphics/H2DWl;", "shape", "", "clip", "Landroidx/compose/ui/graphics/IeqQhX;", "renderEffect", "Landroidx/compose/ui/graphics/ANa7XE;", "ambientShadowColor", "spotShadowColor", "Landroidx/compose/ui/graphics/QwG7ExJ;", "compositingStrategy", "<init>", "(FFFFFFFFFFJLandroidx/compose/ui/graphics/H2DWl;ZLandroidx/compose/ui/graphics/IeqQhX;JJILkotlin/jvm/internal/DefaultConstructorMarker;)V", "q1ORKN", "()Landroidx/compose/ui/graphics/JjvEnYw;", "node", "", "uTIfLNK0", "(Landroidx/compose/ui/graphics/JjvEnYw;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "zDWsfFRp", "F", "getScaleX", "()F", "ivfTYNl", "getScaleY", "osx7Pl0E", "getAlpha", "dUI84", "getTranslationX", "oZ7qYn", "getTranslationY", "rjljd6i", "getShadowElevation", "zPJpxWz", "getRotationX", "qLLw0g", "getRotationY", "getRotationZ", "getCameraDistance", "uYRSwDm", "J", "getTransformOrigin-SzJe1aQ", "()J", "yxejkub", "Landroidx/compose/ui/graphics/H2DWl;", "getShape", "()Landroidx/compose/ui/graphics/H2DWl;", "mTWLV", "Z", "getClip", "()Z", "rJCQt16", "Landroidx/compose/ui/graphics/IeqQhX;", "getRenderEffect", "()Landroidx/compose/ui/graphics/IeqQhX;", "jAM6dcNA", "getAmbientShadowColor-0d7_KjU", "rtsRj", "getSpotShadowColor-0d7_KjU", "oyaOvpOs", "I", "getCompositingStrategy--NrFUSI", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class GraphicsLayerElement extends androidx.compose.ui.node.Kuh1mAB7 {

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata and from toString */
    public final float translationX;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    public final float scaleY;

    /* JADX INFO: renamed from: jAM6dcNA, reason: from kotlin metadata and from toString */
    public final long ambientShadowColor;

    /* JADX INFO: renamed from: mTWLV, reason: from kotlin metadata and from toString */
    public final boolean clip;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata and from toString */
    public final float translationY;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata and from toString */
    public final float alpha;

    /* JADX INFO: renamed from: oyaOvpOs, reason: from kotlin metadata and from toString */
    public final int compositingStrategy;

    /* JADX INFO: renamed from: q1ORKN, reason: from kotlin metadata and from toString */
    public final float rotationZ;

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata and from toString */
    public final float rotationY;

    /* JADX INFO: renamed from: rJCQt16, reason: from kotlin metadata and from toString */
    public final IeqQhX renderEffect;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata and from toString */
    public final float shadowElevation;

    /* JADX INFO: renamed from: rtsRj, reason: from kotlin metadata and from toString */
    public final long spotShadowColor;

    /* JADX INFO: renamed from: uTIfLNK0, reason: from kotlin metadata and from toString */
    public final float cameraDistance;

    /* JADX INFO: renamed from: uYRSwDm, reason: from kotlin metadata and from toString */
    public final long transformOrigin;

    /* JADX INFO: renamed from: yxejkub, reason: from kotlin metadata and from toString */
    public final H2DWl shape;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    public final float scaleX;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata and from toString */
    public final float rotationX;

    public /* synthetic */ GraphicsLayerElement(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, H2DWl h2DWl, boolean z10, IeqQhX ieqQhX, long j11, long j12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, j10, h2DWl, z10, ieqQhX, j11, j12, i10);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GraphicsLayerElement)) {
            return false;
        }
        GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) other;
        return Float.compare(this.scaleX, graphicsLayerElement.scaleX) == 0 && Float.compare(this.scaleY, graphicsLayerElement.scaleY) == 0 && Float.compare(this.alpha, graphicsLayerElement.alpha) == 0 && Float.compare(this.translationX, graphicsLayerElement.translationX) == 0 && Float.compare(this.translationY, graphicsLayerElement.translationY) == 0 && Float.compare(this.shadowElevation, graphicsLayerElement.shadowElevation) == 0 && Float.compare(this.rotationX, graphicsLayerElement.rotationX) == 0 && Float.compare(this.rotationY, graphicsLayerElement.rotationY) == 0 && Float.compare(this.rotationZ, graphicsLayerElement.rotationZ) == 0 && Float.compare(this.cameraDistance, graphicsLayerElement.cameraDistance) == 0 && GOAYge.ivfTYNl(this.transformOrigin, graphicsLayerElement.transformOrigin) && Intrinsics.areEqual(this.shape, graphicsLayerElement.shape) && this.clip == graphicsLayerElement.clip && Intrinsics.areEqual(this.renderEffect, graphicsLayerElement.renderEffect) && ANa7XE.yxejkub(this.ambientShadowColor, graphicsLayerElement.ambientShadowColor) && ANa7XE.yxejkub(this.spotShadowColor, graphicsLayerElement.spotShadowColor) && QwG7ExJ.ivfTYNl(this.compositingStrategy, graphicsLayerElement.compositingStrategy);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((Float.hashCode(this.scaleX) * 31) + Float.hashCode(this.scaleY)) * 31) + Float.hashCode(this.alpha)) * 31) + Float.hashCode(this.translationX)) * 31) + Float.hashCode(this.translationY)) * 31) + Float.hashCode(this.shadowElevation)) * 31) + Float.hashCode(this.rotationX)) * 31) + Float.hashCode(this.rotationY)) * 31) + Float.hashCode(this.rotationZ)) * 31) + Float.hashCode(this.cameraDistance)) * 31) + GOAYge.oZ7qYn(this.transformOrigin)) * 31) + this.shape.hashCode()) * 31) + Boolean.hashCode(this.clip)) * 31;
        IeqQhX ieqQhX = this.renderEffect;
        return ((((((iHashCode + (ieqQhX == null ? 0 : ieqQhX.hashCode())) * 31) + ANa7XE.n84TFkA9(this.ambientShadowColor)) * 31) + ANa7XE.n84TFkA9(this.spotShadowColor)) * 31) + QwG7ExJ.osx7Pl0E(this.compositingStrategy);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public JjvEnYw zDWsfFRp() {
        return new JjvEnYw(this.scaleX, this.scaleY, this.alpha, this.translationX, this.translationY, this.shadowElevation, this.rotationX, this.rotationY, this.rotationZ, this.cameraDistance, this.transformOrigin, this.shape, this.clip, this.renderEffect, this.ambientShadowColor, this.spotShadowColor, this.compositingStrategy, null);
    }

    public String toString() {
        return "GraphicsLayerElement(scaleX=" + this.scaleX + ", scaleY=" + this.scaleY + ", alpha=" + this.alpha + ", translationX=" + this.translationX + ", translationY=" + this.translationY + ", shadowElevation=" + this.shadowElevation + ", rotationX=" + this.rotationX + ", rotationY=" + this.rotationY + ", rotationZ=" + this.rotationZ + ", cameraDistance=" + this.cameraDistance + ", transformOrigin=" + ((Object) GOAYge.rjljd6i(this.transformOrigin)) + ", shape=" + this.shape + ", clip=" + this.clip + ", renderEffect=" + this.renderEffect + ", ambientShadowColor=" + ((Object) ANa7XE.bsO5Vo(this.ambientShadowColor)) + ", spotShadowColor=" + ((Object) ANa7XE.bsO5Vo(this.spotShadowColor)) + ", compositingStrategy=" + ((Object) QwG7ExJ.dUI84(this.compositingStrategy)) + ')';
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void qLLw0g(JjvEnYw node) {
        node.zPJpxWz(this.scaleX);
        node.q1ORKN(this.scaleY);
        node.eLbhX59K(this.alpha);
        node.uTIfLNK0(this.translationX);
        node.zDWsfFRp(this.translationY);
        node.rtsRj(this.shadowElevation);
        node.dUI84(this.rotationX);
        node.oZ7qYn(this.rotationY);
        node.rjljd6i(this.rotationZ);
        node.ivfTYNl(this.cameraDistance);
        node.oqgjooY(this.transformOrigin);
        node.nZaGFW(this.shape);
        node.rJCQt16(this.clip);
        node.qLLw0g(this.renderEffect);
        node.nyeBEo(this.ambientShadowColor);
        node.jdF33N(this.spotShadowColor);
        node.uYRSwDm(this.compositingStrategy);
        node.rFPiQv6();
    }

    public GraphicsLayerElement(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, H2DWl h2DWl, boolean z10, IeqQhX ieqQhX, long j11, long j12, int i10) {
        this.scaleX = f10;
        this.scaleY = f11;
        this.alpha = f12;
        this.translationX = f13;
        this.translationY = f14;
        this.shadowElevation = f15;
        this.rotationX = f16;
        this.rotationY = f17;
        this.rotationZ = f18;
        this.cameraDistance = f19;
        this.transformOrigin = j10;
        this.shape = h2DWl;
        this.clip = z10;
        this.renderEffect = ieqQhX;
        this.ambientShadowColor = j11;
        this.spotShadowColor = j12;
        this.compositingStrategy = i10;
    }
}
