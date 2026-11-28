package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.compose.ui.graphics.EcP69;
import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.GOAYge;
import androidx.compose.ui.graphics.LuF0Mbnr;
import androidx.compose.ui.graphics.Xz7dCg;
import com.paytm.network.utils.RedirectTrail;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u008a\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0004\u008b\u0001\u008c\u0001B_\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00128\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\b\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0016ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020$H\u0016ø\u0001\u0000¢\u0006\u0004\b%\u0010#J!\u0010&\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020(H\u0014¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000fH\u0016¢\u0006\u0004\b+\u0010,J7\u00103\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u00192\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.2\u0006\u00101\u001a\u00020.2\u0006\u00102\u001a\u00020.H\u0014¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u000fH\u0016¢\u0006\u0004\b5\u0010,J\u000f\u00106\u001a\u00020\u000fH\u0016¢\u0006\u0004\b6\u0010,J\u000f\u00107\u001a\u00020\u000fH\u0016¢\u0006\u0004\b7\u0010,J\"\u0010:\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u001c2\u0006\u00109\u001a\u00020\u0019H\u0016ø\u0001\u0000¢\u0006\u0004\b:\u0010;J\u001f\u0010>\u001a\u00020\u000f2\u0006\u0010=\u001a\u00020<2\u0006\u00109\u001a\u00020\u0019H\u0016¢\u0006\u0004\b>\u0010?JW\u0010@\u001a\u00020\u000f28\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0016¢\u0006\u0004\b@\u0010AJ\u001a\u0010D\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020BH\u0016ø\u0001\u0000¢\u0006\u0004\bD\u0010EJ\u001a\u0010F\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020BH\u0016ø\u0001\u0000¢\u0006\u0004\bF\u0010EJ\u000f\u0010G\u001a\u00020\u000fH\u0002¢\u0006\u0004\bG\u0010,J\u000f\u0010H\u001a\u00020\u000fH\u0002¢\u0006\u0004\bH\u0010,R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PRJ\u0010\u0010\u001a6\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010[\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R*\u0010e\u001a\u00020\u00192\u0006\u0010`\u001a\u00020\u00198\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010Z\u001a\u0004\bb\u0010\u001b\"\u0004\bc\u0010dR\u0016\u0010g\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010ZR\u0014\u0010k\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00010l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u001c\u0010s\u001a\u00020p8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010u\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010ZR\u001a\u0010z\u001a\u00020v8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bw\u0010r\u001a\u0004\bx\u0010yR\u0016\u0010}\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0014\u0010\u007f\u001a\u00020v8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b~\u0010yR+\u0010\u0085\u0001\u001a\u00030\u0080\u00012\u0007\u0010`\u001a\u00030\u0080\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001a\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0086\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u008d\u0001"}, d2 = {"Landroidx/compose/ui/platform/ViewLayer;", "Landroid/view/View;", "Landroidx/compose/ui/node/FtRxP0tp;", "", "Landroidx/compose/ui/platform/AndroidComposeView;", "ownerView", "Landroidx/compose/ui/platform/DrawChildContainer;", "container", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/Wg91SLQ;", "Lkotlin/ParameterName;", "name", "canvas", "Landroidx/compose/ui/graphics/layer/RFQ3AA8;", "parentLayer", "", "drawBlock", "Lkotlin/Function0;", "invalidateParentLayer", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;Landroidx/compose/ui/platform/DrawChildContainer;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/graphics/Xz7dCg;", "scope", "oZ7qYn", "(Landroidx/compose/ui/graphics/Xz7dCg;)V", "", "hasOverlappingRendering", "()Z", "Lfu36n3/W7Cnq5;", "position", "dUI84", "(J)Z", "Lfxz8mb/NUIvmoc;", "size", "osx7Pl0E", "(J)V", "Lfxz8mb/SFMiYa;", "zPJpxWz", "aXYSYCVY", "(Landroidx/compose/ui/graphics/Wg91SLQ;Landroidx/compose/ui/graphics/layer/RFQ3AA8;)V", "Landroid/graphics/Canvas;", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "invalidate", "()V", "changed", "", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "destroy", "qLLw0g", "forceLayout", "point", "inverse", "ivfTYNl", "(JZ)J", "Lfu36n3/N1vNRFSd;", "rect", "eLbhX59K", "(Lfu36n3/N1vNRFSd;Z)V", "eszJ2B0a", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/graphics/EcP69;", "matrix", "zDWsfFRp", "([F)V", "rjljd6i", "sMxPLer", "bsO5Vo", "njNibPNp", "Landroidx/compose/ui/platform/AndroidComposeView;", "getOwnerView", "()Landroidx/compose/ui/platform/AndroidComposeView;", "vo5p9AUA", "Landroidx/compose/ui/platform/DrawChildContainer;", "getContainer", "()Landroidx/compose/ui/platform/DrawChildContainer;", "gmzPK", "Lkotlin/jvm/functions/Function2;", "zYD7SXW6", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/ui/platform/HUx1xD;", "xINpNt2d", "Landroidx/compose/ui/platform/HUx1xD;", "outlineResolver", "fdmP9GD", "Z", "clipToBounds", "Landroid/graphics/Rect;", "vskcqLTQ", "Landroid/graphics/Rect;", "clipBoundsCache", "value", "pz7TsV", "n84TFkA9", "setInvalidated", "(Z)V", "isInvalidated", "dNE3s", "drawnWithZ", "Landroidx/compose/ui/graphics/ZIAa4n;", "i2VlO", "Landroidx/compose/ui/graphics/ZIAa4n;", "canvasHolder", "Landroidx/compose/ui/platform/CpUzy;", "zigsCJW", "Landroidx/compose/ui/platform/CpUzy;", "matrixCache", "Landroidx/compose/ui/graphics/GOAYge;", "ca3iT", "J", "mTransformOrigin", "bBHqyf", "mHasOverlappingRendering", "", "xnFvJEz", "getLayerId", "()J", "layerId", "cOkM2", "I", "mutatedFields", "getOwnerViewId", "ownerViewId", "", "getCameraDistancePx", "()F", "setCameraDistancePx", "(F)V", "cameraDistancePx", "Landroidx/compose/ui/graphics/FjpcyPCD;", "getManualClipPath", "()Landroidx/compose/ui/graphics/FjpcyPCD;", "manualClipPath", "sRtu3PUY", "RFQ3AA8", "LNd998w", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ViewLayer extends View implements androidx.compose.ui.node.FtRxP0tp {
    public static boolean aunfN;
    public static boolean gzG2nSGx;
    public static Method kEFka3;
    public static Field nhkrxQ;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public boolean mHasOverlappingRendering;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public int mutatedFields;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public long mTransformOrigin;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean drawnWithZ;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean clipToBounds;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Function2 drawBlock;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final androidx.compose.ui.graphics.ZIAa4n canvasHolder;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final AndroidComposeView ownerView;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean isInvalidated;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final DrawChildContainer container;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public Rect clipBoundsCache;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final HUx1xD outlineResolver;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final long layerId;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Function0 invalidateParentLayer;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final CpUzy matrixCache;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ytgMq = 8;
    public static final Function2 lw3QOa = AAnYcst.INSTANCE;
    public static final ViewOutlineProvider qLTwSRg = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((View) obj, (Matrix) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(View view, Matrix matrix) {
            matrix.set(view.getMatrix());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public static final LNd998w eszJ2B0a = new LNd998w();

        @JvmStatic
        public static final long eszJ2B0a(View view) {
            return view.getUniqueDrawingId();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            Outline outlineAXYSYCVY = ((ViewLayer) view).outlineResolver.aXYSYCVY();
            Intrinsics.checkNotNull(outlineAXYSYCVY);
            outline.set(outlineAXYSYCVY);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.ViewLayer$RFQ3AA8, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY() {
            return ViewLayer.aunfN;
        }

        public final void eLbhX59K(boolean z10) {
            ViewLayer.aunfN = z10;
        }

        public final boolean eszJ2B0a() {
            return ViewLayer.gzG2nSGx;
        }

        public final void zDWsfFRp(View view) {
            try {
                if (!eszJ2B0a()) {
                    ViewLayer.gzG2nSGx = true;
                    if (Build.VERSION.SDK_INT < 28) {
                        ViewLayer.kEFka3 = View.class.getDeclaredMethod("updateDisplayListIfDirty", null);
                        ViewLayer.nhkrxQ = View.class.getDeclaredField("mRecreateDisplayList");
                    } else {
                        ViewLayer.kEFka3 = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                        ViewLayer.nhkrxQ = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                    }
                    Method method = ViewLayer.kEFka3;
                    if (method != null) {
                        method.setAccessible(true);
                    }
                    Field field = ViewLayer.nhkrxQ;
                    if (field != null) {
                        field.setAccessible(true);
                    }
                }
                Field field2 = ViewLayer.nhkrxQ;
                if (field2 != null) {
                    field2.setBoolean(view, true);
                }
                Method method2 = ViewLayer.kEFka3;
                if (method2 != null) {
                    method2.invoke(view, null);
                }
            } catch (Throwable unused) {
                eLbhX59K(true);
            }
        }

        public Companion() {
        }
    }

    public ViewLayer(AndroidComposeView androidComposeView, DrawChildContainer drawChildContainer, Function2 function2, Function0 function0) {
        super(androidComposeView.getContext());
        this.ownerView = androidComposeView;
        this.container = drawChildContainer;
        this.drawBlock = function2;
        this.invalidateParentLayer = function0;
        this.outlineResolver = new HUx1xD();
        this.canvasHolder = new androidx.compose.ui.graphics.ZIAa4n();
        this.matrixCache = new CpUzy(lw3QOa);
        this.mTransformOrigin = GOAYge.aXYSYCVY.eszJ2B0a();
        this.mHasOverlappingRendering = true;
        setWillNotDraw(false);
        drawChildContainer.addView(this);
        this.layerId = View.generateViewId();
    }

    private final FjpcyPCD getManualClipPath() {
        if (!getClipToOutline() || this.outlineResolver.ivfTYNl()) {
            return null;
        }
        return this.outlineResolver.zDWsfFRp();
    }

    private final void setInvalidated(boolean z10) {
        if (z10 != this.isInvalidated) {
            this.isInvalidated = z10;
            this.ownerView.aB0u11(this, z10);
        }
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void aXYSYCVY(androidx.compose.ui.graphics.Wg91SLQ canvas, androidx.compose.ui.graphics.layer.RFQ3AA8 parentLayer) {
        boolean z10 = getElevation() > 0.0f;
        this.drawnWithZ = z10;
        if (z10) {
            canvas.oyaOvpOs();
        }
        this.container.eszJ2B0a(canvas, this, getDrawingTime());
        if (this.drawnWithZ) {
            canvas.zPJpxWz();
        }
    }

    public final void bsO5Vo() {
        Rect rect;
        if (this.clipToBounds) {
            Rect rect2 = this.clipBoundsCache;
            if (rect2 == null) {
                this.clipBoundsCache = new Rect(0, 0, getWidth(), getHeight());
            } else {
                Intrinsics.checkNotNull(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.clipBoundsCache;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public boolean dUI84(long position) {
        float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(position);
        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(position);
        if (this.clipToBounds) {
            return 0.0f <= fUTIfLNK0 && fUTIfLNK0 < ((float) getWidth()) && 0.0f <= fUYRSwDm && fUYRSwDm < ((float) getHeight());
        }
        if (getClipToOutline()) {
            return this.outlineResolver.osx7Pl0E(position);
        }
        return true;
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void destroy() {
        setInvalidated(false);
        this.ownerView.cSo0B();
        this.drawBlock = null;
        this.invalidateParentLayer = null;
        this.ownerView.pfHToxF(this);
        this.container.removeViewInLayout(this);
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        boolean z10;
        androidx.compose.ui.graphics.ZIAa4n zIAa4n = this.canvasHolder;
        Canvas canvasWtGiK9b = zIAa4n.eszJ2B0a().wtGiK9b();
        zIAa4n.eszJ2B0a().jdF33N(canvas);
        androidx.compose.ui.graphics.EY5bX eY5bXEszJ2B0a = zIAa4n.eszJ2B0a();
        if (getManualClipPath() == null && canvas.isHardwareAccelerated()) {
            z10 = false;
        } else {
            eY5bXEszJ2B0a.c1pvtY();
            this.outlineResolver.eszJ2B0a(eY5bXEszJ2B0a);
            z10 = true;
        }
        Function2 function2 = this.drawBlock;
        if (function2 != null) {
            function2.invoke(eY5bXEszJ2B0a, null);
        }
        if (z10) {
            eY5bXEszJ2B0a.rJCQt16();
        }
        zIAa4n.eszJ2B0a().jdF33N(canvasWtGiK9b);
        setInvalidated(false);
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void eLbhX59K(fu36n3.N1vNRFSd rect, boolean inverse) {
        if (!inverse) {
            EcP69.dUI84(this.matrixCache.aXYSYCVY(this), rect);
            return;
        }
        float[] fArrEszJ2B0a = this.matrixCache.eszJ2B0a(this);
        if (fArrEszJ2B0a != null) {
            EcP69.dUI84(fArrEszJ2B0a, rect);
        } else {
            rect.dUI84(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void eszJ2B0a(Function2 drawBlock, Function0 invalidateParentLayer) {
        this.container.addView(this);
        this.clipToBounds = false;
        this.drawnWithZ = false;
        this.mTransformOrigin = GOAYge.aXYSYCVY.eszJ2B0a();
        this.drawBlock = drawBlock;
        this.invalidateParentLayer = invalidateParentLayer;
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final DrawChildContainer getContainer() {
        return this.container;
    }

    public long getLayerId() {
        return this.layerId;
    }

    public final AndroidComposeView getOwnerView() {
        return this.ownerView;
    }

    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) {
            return LNd998w.eszJ2B0a(this.ownerView);
        }
        return -1L;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.mHasOverlappingRendering;
    }

    @Override // android.view.View, androidx.compose.ui.node.FtRxP0tp
    public void invalidate() {
        if (this.isInvalidated) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.ownerView.invalidate();
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public long ivfTYNl(long point, boolean inverse) {
        if (!inverse) {
            return EcP69.osx7Pl0E(this.matrixCache.aXYSYCVY(this), point);
        }
        float[] fArrEszJ2B0a = this.matrixCache.eszJ2B0a(this);
        return fArrEszJ2B0a != null ? EcP69.osx7Pl0E(fArrEszJ2B0a, point) : fu36n3.W7Cnq5.aXYSYCVY.eszJ2B0a();
    }

    /* JADX INFO: renamed from: n84TFkA9, reason: from getter */
    public final boolean getIsInvalidated() {
        return this.isInvalidated;
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void oZ7qYn(Xz7dCg scope) {
        Function0 function0;
        int iWtGiK9b = scope.wtGiK9b() | this.mutatedFields;
        if ((iWtGiK9b & 4096) != 0) {
            long jFDw2PHn = scope.fDw2PHn();
            this.mTransformOrigin = jFDw2PHn;
            setPivotX(GOAYge.osx7Pl0E(jFDw2PHn) * getWidth());
            setPivotY(GOAYge.dUI84(this.mTransformOrigin) * getHeight());
        }
        if ((iWtGiK9b & 1) != 0) {
            setScaleX(scope.z3luKc());
        }
        if ((iWtGiK9b & 2) != 0) {
            setScaleY(scope.d3penA());
        }
        if ((iWtGiK9b & 4) != 0) {
            setAlpha(scope.osx7Pl0E());
        }
        if ((iWtGiK9b & 8) != 0) {
            setTranslationX(scope.c1pvtY());
        }
        if ((iWtGiK9b & 16) != 0) {
            setTranslationY(scope.sMxPLer());
        }
        if ((iWtGiK9b & 32) != 0) {
            setElevation(scope.egsKh());
        }
        if ((iWtGiK9b & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            setRotation(scope.eTQUrp());
        }
        if ((iWtGiK9b & 256) != 0) {
            setRotationX(scope.ceTXybVl());
        }
        if ((iWtGiK9b & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            setRotationY(scope.mK94T());
        }
        if ((iWtGiK9b & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            setCameraDistancePx(scope.mTWLV());
        }
        boolean z10 = false;
        boolean z11 = getManualClipPath() != null;
        boolean z12 = scope.jAM6dcNA() && scope.f4bPf() != LuF0Mbnr.eszJ2B0a();
        if ((iWtGiK9b & 24576) != 0) {
            this.clipToBounds = scope.jAM6dcNA() && scope.f4bPf() == LuF0Mbnr.eszJ2B0a();
            bsO5Vo();
            setClipToOutline(z12);
        }
        boolean zOZ7qYn = this.outlineResolver.oZ7qYn(scope.gA0EO(), scope.osx7Pl0E(), z12, scope.egsKh(), scope.eszJ2B0a());
        if (this.outlineResolver.eLbhX59K()) {
            sMxPLer();
        }
        boolean z13 = getManualClipPath() != null;
        if (z11 != z13 || (z13 && zOZ7qYn)) {
            invalidate();
        }
        if (!this.drawnWithZ && getElevation() > 0.0f && (function0 = this.invalidateParentLayer) != null) {
            function0.invoke();
        }
        if ((iWtGiK9b & 7963) != 0) {
            this.matrixCache.eLbhX59K();
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            if ((iWtGiK9b & 64) != 0) {
                IWF8xU2q.eszJ2B0a.eszJ2B0a(this, androidx.compose.ui.graphics.IvVqPzQ.qLLw0g(scope.yxejkub()));
            }
            if ((iWtGiK9b & 128) != 0) {
                IWF8xU2q.eszJ2B0a.aXYSYCVY(this, androidx.compose.ui.graphics.IvVqPzQ.qLLw0g(scope.ydGaB1bU()));
            }
        }
        if (i10 >= 31 && (131072 & iWtGiK9b) != 0) {
            Ncz6mJ.eszJ2B0a.eszJ2B0a(this, scope.fk0tr());
        }
        if ((iWtGiK9b & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0) {
            int iOyaOvpOs = scope.oyaOvpOs();
            androidx.compose.ui.graphics.QwG7ExJ.MY3jR mY3jR = androidx.compose.ui.graphics.QwG7ExJ.eszJ2B0a;
            if (androidx.compose.ui.graphics.QwG7ExJ.ivfTYNl(iOyaOvpOs, mY3jR.eLbhX59K())) {
                setLayerType(2, null);
            } else {
                if (androidx.compose.ui.graphics.QwG7ExJ.ivfTYNl(iOyaOvpOs, mY3jR.aXYSYCVY())) {
                    setLayerType(0, null);
                } else {
                    setLayerType(0, null);
                }
                this.mHasOverlappingRendering = z10;
            }
            z10 = true;
            this.mHasOverlappingRendering = z10;
        }
        this.mutatedFields = scope.wtGiK9b();
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void osx7Pl0E(long size) {
        int iDUI84 = fxz8mb.NUIvmoc.dUI84(size);
        int iOsx7Pl0E = fxz8mb.NUIvmoc.osx7Pl0E(size);
        if (iDUI84 == getWidth() && iOsx7Pl0E == getHeight()) {
            return;
        }
        setPivotX(GOAYge.osx7Pl0E(this.mTransformOrigin) * iDUI84);
        setPivotY(GOAYge.dUI84(this.mTransformOrigin) * iOsx7Pl0E);
        sMxPLer();
        layout(getLeft(), getTop(), getLeft() + iDUI84, getTop() + iOsx7Pl0E);
        bsO5Vo();
        this.matrixCache.eLbhX59K();
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void qLLw0g() {
        if (!this.isInvalidated || aunfN) {
            return;
        }
        INSTANCE.zDWsfFRp(this);
        setInvalidated(false);
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void rjljd6i(float[] matrix) {
        float[] fArrEszJ2B0a = this.matrixCache.eszJ2B0a(this);
        if (fArrEszJ2B0a != null) {
            EcP69.uYRSwDm(matrix, fArrEszJ2B0a);
        }
    }

    public final void sMxPLer() {
        setOutlineProvider(this.outlineResolver.aXYSYCVY() != null ? qLTwSRg : null);
    }

    public final void setCameraDistancePx(float f10) {
        setCameraDistance(f10 * getResources().getDisplayMetrics().densityDpi);
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void zDWsfFRp(float[] matrix) {
        EcP69.uYRSwDm(matrix, this.matrixCache.aXYSYCVY(this));
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void zPJpxWz(long position) {
        int iZPJpxWz = fxz8mb.SFMiYa.zPJpxWz(position);
        if (iZPJpxWz != getLeft()) {
            offsetLeftAndRight(iZPJpxWz - getLeft());
            this.matrixCache.eLbhX59K();
        }
        int iQLLw0g = fxz8mb.SFMiYa.qLLw0g(position);
        if (iQLLw0g != getTop()) {
            offsetTopAndBottom(iQLLw0g - getTop());
            this.matrixCache.eLbhX59K();
        }
    }

    @Override // android.view.View
    public void forceLayout() {
    }

    @Override // android.view.View
    public void onLayout(boolean changed, int l10, int t10, int r10, int b10) {
    }
}
