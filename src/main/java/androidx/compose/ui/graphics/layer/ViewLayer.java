package androidx.compose.ui.graphics.layer;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.compose.ui.graphics.Wg91SLQ;
import androidx.compose.ui.graphics.ZIAa4n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b*\b\u0000\u0018\u0000 L2\u00020\u0001:\u0001MB#\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ@\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014¢\u0006\u0002\b\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b!\u0010\"J7\u0010)\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020$H\u0014¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0016H\u0016¢\u0006\u0004\b+\u0010\u001cR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\"\u0010;\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u0010\u001e\"\u0004\b9\u0010:R\u0018\u0010>\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R*\u0010C\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020\u000b8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b@\u00107\u001a\u0004\bA\u0010\u001e\"\u0004\bB\u0010:R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR'\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014¢\u0006\u0002\b\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006N"}, d2 = {"Landroidx/compose/ui/graphics/layer/ViewLayer;", "Landroid/view/View;", "ownerView", "Landroidx/compose/ui/graphics/ZIAa4n;", "canvasHolder", "Landroidx/compose/ui/graphics/drawscope/MY3jR;", "canvasDrawScope", "<init>", "(Landroid/view/View;Landroidx/compose/ui/graphics/ZIAa4n;Landroidx/compose/ui/graphics/drawscope/MY3jR;)V", "Landroid/graphics/Outline;", "outline", "", "eLbhX59K", "(Landroid/graphics/Outline;)Z", "Lfxz8mb/LNd998w;", "density", "Lfxz8mb/AXWzg4r;", "layoutDirection", "Landroidx/compose/ui/graphics/layer/RFQ3AA8;", "parentLayer", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/XbU7b;", "", "Lkotlin/ExtensionFunctionType;", "drawBlock", "setDrawParams", "(Lfxz8mb/LNd998w;Lfxz8mb/AXWzg4r;Landroidx/compose/ui/graphics/layer/RFQ3AA8;Lkotlin/jvm/functions/Function1;)V", "invalidate", "()V", "hasOverlappingRendering", "()Z", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "changed", "", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "forceLayout", "njNibPNp", "Landroid/view/View;", "getOwnerView", "()Landroid/view/View;", "vo5p9AUA", "Landroidx/compose/ui/graphics/ZIAa4n;", "getCanvasHolder", "()Landroidx/compose/ui/graphics/ZIAa4n;", "gmzPK", "Landroidx/compose/ui/graphics/drawscope/MY3jR;", "zYD7SXW6", "Z", "aXYSYCVY", "setInvalidated", "(Z)V", "isInvalidated", "xINpNt2d", "Landroid/graphics/Outline;", "layerOutline", "value", "fdmP9GD", "getCanUseCompositingLayer$ui_graphics_release", "setCanUseCompositingLayer$ui_graphics_release", "canUseCompositingLayer", "vskcqLTQ", "Lfxz8mb/LNd998w;", "pz7TsV", "Lfxz8mb/AXWzg4r;", "dNE3s", "Lkotlin/jvm/functions/Function1;", "i2VlO", "Landroidx/compose/ui/graphics/layer/RFQ3AA8;", "zigsCJW", "AAnYcst", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ViewLayer extends View {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public Function1 drawBlock;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean canUseCompositingLayer;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final androidx.compose.ui.graphics.drawscope.MY3jR canvasDrawScope;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public RFQ3AA8 parentLayer;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final View ownerView;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public fxz8mb.AXWzg4r layoutDirection;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final ZIAa4n canvasHolder;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public fxz8mb.LNd998w density;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Outline layerOutline;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean isInvalidated;
    public static final ViewOutlineProvider ca3iT = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Outline outline2;
            if (!(view instanceof ViewLayer) || (outline2 = ((ViewLayer) view).layerOutline) == null) {
                return;
            }
            outline.set(outline2);
        }
    }

    public ViewLayer(View view, ZIAa4n zIAa4n, androidx.compose.ui.graphics.drawscope.MY3jR mY3jR) {
        super(view.getContext());
        this.ownerView = view;
        this.canvasHolder = zIAa4n;
        this.canvasDrawScope = mY3jR;
        setOutlineProvider(ca3iT);
        this.canUseCompositingLayer = true;
        this.density = androidx.compose.ui.graphics.drawscope.N1vNRFSd.eszJ2B0a();
        this.layoutDirection = fxz8mb.AXWzg4r.Ltr;
        this.drawBlock = LNd998w.eszJ2B0a.eszJ2B0a();
        setWillNotDraw(false);
        setClipBounds(null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final boolean getIsInvalidated() {
        return this.isInvalidated;
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        ZIAa4n zIAa4n = this.canvasHolder;
        Canvas canvasWtGiK9b = zIAa4n.eszJ2B0a().wtGiK9b();
        zIAa4n.eszJ2B0a().jdF33N(canvas);
        androidx.compose.ui.graphics.EY5bX eY5bXEszJ2B0a = zIAa4n.eszJ2B0a();
        androidx.compose.ui.graphics.drawscope.MY3jR mY3jR = this.canvasDrawScope;
        fxz8mb.LNd998w lNd998w = this.density;
        fxz8mb.AXWzg4r aXWzg4r = this.layoutDirection;
        long jEszJ2B0a = fu36n3.SFMiYa.eszJ2B0a(getWidth(), getHeight());
        RFQ3AA8 rfq3aa8 = this.parentLayer;
        Function1 function1 = this.drawBlock;
        fxz8mb.LNd998w density = mY3jR.oG3PNj().getDensity();
        fxz8mb.AXWzg4r layoutDirection = mY3jR.oG3PNj().getLayoutDirection();
        Wg91SLQ wg91SLQZDWsfFRp = mY3jR.oG3PNj().zDWsfFRp();
        long jEszJ2B0a2 = mY3jR.oG3PNj().eszJ2B0a();
        RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.oG3PNj().osx7Pl0E();
        androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj = mY3jR.oG3PNj();
        lNd998wOG3PNj.aXYSYCVY(lNd998w);
        lNd998wOG3PNj.eLbhX59K(aXWzg4r);
        lNd998wOG3PNj.rjljd6i(eY5bXEszJ2B0a);
        lNd998wOG3PNj.ivfTYNl(jEszJ2B0a);
        lNd998wOG3PNj.oZ7qYn(rfq3aa8);
        eY5bXEszJ2B0a.c1pvtY();
        try {
            function1.invoke(mY3jR);
            eY5bXEszJ2B0a.rJCQt16();
            androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj2 = mY3jR.oG3PNj();
            lNd998wOG3PNj2.aXYSYCVY(density);
            lNd998wOG3PNj2.eLbhX59K(layoutDirection);
            lNd998wOG3PNj2.rjljd6i(wg91SLQZDWsfFRp);
            lNd998wOG3PNj2.ivfTYNl(jEszJ2B0a2);
            lNd998wOG3PNj2.oZ7qYn(rfq3aa8Osx7Pl0E);
            zIAa4n.eszJ2B0a().jdF33N(canvasWtGiK9b);
            this.isInvalidated = false;
        } catch (Throwable th2) {
            eY5bXEszJ2B0a.rJCQt16();
            androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj3 = mY3jR.oG3PNj();
            lNd998wOG3PNj3.aXYSYCVY(density);
            lNd998wOG3PNj3.eLbhX59K(layoutDirection);
            lNd998wOG3PNj3.rjljd6i(wg91SLQZDWsfFRp);
            lNd998wOG3PNj3.ivfTYNl(jEszJ2B0a2);
            lNd998wOG3PNj3.oZ7qYn(rfq3aa8Osx7Pl0E);
            throw th2;
        }
    }

    public final boolean eLbhX59K(Outline outline) {
        this.layerOutline = outline;
        return I1KGSb0S.eszJ2B0a.eszJ2B0a(this);
    }

    /* JADX INFO: renamed from: getCanUseCompositingLayer$ui_graphics_release, reason: from getter */
    public final boolean getCanUseCompositingLayer() {
        return this.canUseCompositingLayer;
    }

    public final ZIAa4n getCanvasHolder() {
        return this.canvasHolder;
    }

    public final View getOwnerView() {
        return this.ownerView;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.canUseCompositingLayer;
    }

    @Override // android.view.View
    public void invalidate() {
        if (this.isInvalidated) {
            return;
        }
        this.isInvalidated = true;
        super.invalidate();
    }

    public final void setCanUseCompositingLayer$ui_graphics_release(boolean z10) {
        if (this.canUseCompositingLayer != z10) {
            this.canUseCompositingLayer = z10;
            invalidate();
        }
    }

    public final void setDrawParams(fxz8mb.LNd998w density, fxz8mb.AXWzg4r layoutDirection, RFQ3AA8 parentLayer, Function1<? super androidx.compose.ui.graphics.drawscope.XbU7b, Unit> drawBlock) {
        this.density = density;
        this.layoutDirection = layoutDirection;
        this.drawBlock = drawBlock;
        this.parentLayer = parentLayer;
    }

    public final void setInvalidated(boolean z10) {
        this.isInvalidated = z10;
    }

    @Override // android.view.View
    public void forceLayout() {
    }

    @Override // android.view.View
    public void onLayout(boolean changed, int l10, int t10, int r10, int b10) {
    }
}
