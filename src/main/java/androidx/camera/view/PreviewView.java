package androidx.camera.view;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import nuw20tz.B7egvu;
import nuw20tz.BcXKTU;
import nuw20tz.FjjWA4N;
import nuw20tz.HUwff;
import nuw20tz.OTtpwH;
import nuw20tz.Wl27nX2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class PreviewView extends FrameLayout {
    public static final RFQ3AA8 ytgMq = RFQ3AA8.PERFORMANCE;
    public MotionEvent bBHqyf;
    public final View.OnLayoutChangeListener cOkM2;
    public androidx.camera.core.impl.UjGBKKw ca3iT;
    public Executor dNE3s;
    public final androidx.lifecycle.AfGFIA fdmP9GD;
    public final ScreenFlashView gmzPK;
    public AliKj1I i2VlO;
    public RFQ3AA8 njNibPNp;
    public Lx1jI pz7TsV;
    public final HUwff.RFQ3AA8 sRtu3PUY;
    public PGzD6265 vo5p9AUA;
    public final AtomicReference vskcqLTQ;
    public boolean xINpNt2d;
    public final AAnYcst xnFvJEz;
    public final JmXmcSi zYD7SXW6;
    public final uwd7v4.MY3jR zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements HUwff.RFQ3AA8 {
        public MY3jR() {
        }

        public static /* synthetic */ void eLbhX59K(MY3jR mY3jR, AXWzg4r aXWzg4r, androidx.camera.core.impl.QChIE25g qChIE25g) {
            if (H8UuVVi.eszJ2B0a(PreviewView.this.vskcqLTQ, aXWzg4r, null)) {
                aXWzg4r.rjljd6i(XbU7b.IDLE);
            }
            aXWzg4r.osx7Pl0E();
            qChIE25g.eLbhX59K().zDWsfFRp(aXWzg4r);
        }

        public static /* synthetic */ void zDWsfFRp(MY3jR mY3jR, androidx.camera.core.impl.QChIE25g qChIE25g, Wl27nX2 wl27nX2, Wl27nX2.GU39Hcg gU39Hcg) {
            PreviewView previewView;
            PGzD6265 pGzD6265;
            mY3jR.getClass();
            BcXKTU.eszJ2B0a("PreviewView", "Preview transformation info updated. " + gU39Hcg);
            PreviewView.this.zYD7SXW6.jAM6dcNA(gU39Hcg, wl27nX2.rJCQt16(), qChIE25g.osx7Pl0E().eszJ2B0a() == 0);
            if (gU39Hcg.zDWsfFRp() == -1 || ((pGzD6265 = (previewView = PreviewView.this).vo5p9AUA) != null && (pGzD6265 instanceof UvR31Td))) {
                PreviewView.this.xINpNt2d = true;
            } else {
                previewView.xINpNt2d = false;
            }
            PreviewView.this.ivfTYNl();
        }

        @Override // nuw20tz.HUwff.RFQ3AA8
        public void eszJ2B0a(final Wl27nX2 wl27nX2) {
            PGzD6265 uvR31Td;
            if (!irvr1b.LksRT6.zDWsfFRp()) {
                fc6oya3h.RFQ3AA8.rjljd6i(PreviewView.this.getContext()).execute(new Runnable() { // from class: androidx.camera.view.LksRT6
                    @Override // java.lang.Runnable
                    public final void run() {
                        PreviewView.this.sRtu3PUY.eszJ2B0a(wl27nX2);
                    }
                });
                return;
            }
            BcXKTU.eszJ2B0a("PreviewView", "Surface requested by Preview.");
            final androidx.camera.core.impl.QChIE25g qChIE25gUTIfLNK0 = wl27nX2.uTIfLNK0();
            PreviewView.this.ca3iT = qChIE25gUTIfLNK0.osx7Pl0E();
            PreviewView.this.i2VlO.ivfTYNl(qChIE25gUTIfLNK0.osx7Pl0E().mTWLV());
            wl27nX2.c1pvtY(fc6oya3h.RFQ3AA8.rjljd6i(PreviewView.this.getContext()), new Wl27nX2.HicDZW() { // from class: androidx.camera.view.RkdvoZ
                @Override // nuw20tz.Wl27nX2.HicDZW
                public final void eszJ2B0a(Wl27nX2.GU39Hcg gU39Hcg) {
                    PreviewView.MY3jR.zDWsfFRp(this.eszJ2B0a, qChIE25gUTIfLNK0, wl27nX2, gU39Hcg);
                }
            });
            PreviewView previewView = PreviewView.this;
            if (!PreviewView.osx7Pl0E(previewView.vo5p9AUA, wl27nX2, previewView.njNibPNp)) {
                PreviewView previewView2 = PreviewView.this;
                if (PreviewView.dUI84(wl27nX2, previewView2.njNibPNp)) {
                    PreviewView previewView3 = PreviewView.this;
                    uvR31Td = new ECK8f(previewView3, previewView3.zYD7SXW6);
                } else {
                    PreviewView previewView4 = PreviewView.this;
                    uvR31Td = new UvR31Td(previewView4, previewView4.zYD7SXW6);
                }
                previewView2.vo5p9AUA = uvR31Td;
            }
            androidx.camera.core.impl.UjGBKKw ujGBKKwOsx7Pl0E = qChIE25gUTIfLNK0.osx7Pl0E();
            PreviewView previewView5 = PreviewView.this;
            final AXWzg4r aXWzg4r = new AXWzg4r(ujGBKKwOsx7Pl0E, previewView5.fdmP9GD, previewView5.vo5p9AUA);
            PreviewView.this.vskcqLTQ.set(aXWzg4r);
            qChIE25gUTIfLNK0.eLbhX59K().eLbhX59K(fc6oya3h.RFQ3AA8.rjljd6i(PreviewView.this.getContext()), aXWzg4r);
            PreviewView.this.vo5p9AUA.dUI84(wl27nX2, new PGzD6265.MY3jR() { // from class: androidx.camera.view.IMpOqqn
                @Override // androidx.camera.view.PGzD6265.MY3jR
                public final void eszJ2B0a() {
                    PreviewView.MY3jR.eLbhX59K(this.eszJ2B0a, aXWzg4r, qChIE25gUTIfLNK0);
                }
            });
            PreviewView previewView6 = PreviewView.this;
            if (previewView6.indexOfChild(previewView6.gmzPK) == -1) {
                PreviewView previewView7 = PreviewView.this;
                previewView7.addView(previewView7.gmzPK);
            }
            PreviewView.this.getClass();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum N1vNRFSd {
        FILL_START(0),
        FILL_CENTER(1),
        FILL_END(2),
        FIT_START(3),
        FIT_CENTER(4),
        FIT_END(5);

        private final int mId;

        N1vNRFSd(int i10) {
            this.mId = i10;
        }

        public static N1vNRFSd fromId(int i10) {
            for (N1vNRFSd n1vNRFSd : values()) {
                if (n1vNRFSd.mId == i10) {
                    return n1vNRFSd;
                }
            }
            throw new IllegalArgumentException("Unknown scale type id " + i10);
        }

        public int getId() {
            return this.mId;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        PERFORMANCE(0),
        COMPATIBLE(1);

        private final int mId;

        RFQ3AA8(int i10) {
            this.mId = i10;
        }

        public static RFQ3AA8 fromId(int i10) {
            for (RFQ3AA8 rfq3aa8 : values()) {
                if (rfq3aa8.mId == i10) {
                    return rfq3aa8;
                }
            }
            throw new IllegalArgumentException("Unknown implementation mode id " + i10);
        }

        public int getId() {
            return this.mId;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum XbU7b {
        IDLE,
        STREAMING
    }

    public PreviewView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void aXYSYCVY(PreviewView previewView, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        previewView.getClass();
        if (i12 - i10 == i16 - i14 && i13 - i11 == i17 - i15) {
            return;
        }
        previewView.ivfTYNl();
        previewView.eLbhX59K(true);
    }

    public static boolean dUI84(Wl27nX2 wl27nX2, RFQ3AA8 rfq3aa8) {
        boolean zEquals = wl27nX2.uTIfLNK0().osx7Pl0E().eTQUrp().equals("androidx.camera.camera2.legacy");
        boolean z10 = (i2uzw.AAnYcst.aXYSYCVY(SurfaceViewStretchedQuirk.class) == null && i2uzw.AAnYcst.aXYSYCVY(SurfaceViewNotCroppedByParentQuirk.class) == null) ? false : true;
        if (Build.VERSION.SDK_INT <= 24 || zEquals || z10) {
            return true;
        }
        int iOrdinal = rfq3aa8.ordinal();
        if (iOrdinal == 0) {
            return false;
        }
        if (iOrdinal == 1) {
            return true;
        }
        throw new IllegalArgumentException("Invalid implementation mode: " + rfq3aa8);
    }

    public static /* synthetic */ boolean eszJ2B0a(PreviewView previewView, uwd7v4.MY3jR.RFQ3AA8 rfq3aa8) {
        Lx1jI lx1jI;
        previewView.getClass();
        if (!(rfq3aa8 instanceof uwd7v4.MY3jR.RFQ3AA8.C2292RFQ3AA8) || (lx1jI = previewView.pz7TsV) == null) {
            return true;
        }
        lx1jI.d3penA(((uwd7v4.MY3jR.RFQ3AA8.C2292RFQ3AA8) rfq3aa8).eszJ2B0a());
        return true;
    }

    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getSystemService("display");
    }

    private B7egvu.JQAVH getScreenFlashInternal() {
        return this.gmzPK.getScreenFlash();
    }

    private int getViewPortScaleType() {
        int iOrdinal = getScaleType().ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i10 = 1;
        if (iOrdinal != 1) {
            i10 = 2;
            if (iOrdinal != 2) {
                i10 = 3;
                if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    throw new IllegalStateException("Unexpected scale type: " + getScaleType());
                }
            }
        }
        return i10;
    }

    public static boolean osx7Pl0E(PGzD6265 pGzD6265, Wl27nX2 wl27nX2, RFQ3AA8 rfq3aa8) {
        return (pGzD6265 instanceof UvR31Td) && !dUI84(wl27nX2, rfq3aa8);
    }

    private void setScreenFlashUiInfo(B7egvu.JQAVH jqavh) {
        Lx1jI lx1jI = this.pz7TsV;
        if (lx1jI == null) {
            BcXKTU.eszJ2B0a("PreviewView", "setScreenFlashUiInfo: mCameraController is null!");
        } else {
            lx1jI.bzHsCEa(new ntxkiwl.MY3jR(ntxkiwl.MY3jR.EnumC2137MY3jR.PREVIEW_VIEW, jqavh));
        }
    }

    public final void eLbhX59K(boolean z10) {
        irvr1b.LksRT6.aXYSYCVY();
        OTtpwH viewPort = getViewPort();
        if (this.pz7TsV == null || viewPort == null || !isAttachedToWindow()) {
            return;
        }
        try {
            this.pz7TsV.ivfTYNl(getSurfaceProvider(), viewPort);
        } catch (IllegalStateException e10) {
            if (!z10) {
                throw e10;
            }
            BcXKTU.zDWsfFRp("PreviewView", e10.toString(), e10);
        }
    }

    public Bitmap getBitmap() {
        irvr1b.LksRT6.aXYSYCVY();
        PGzD6265 pGzD6265 = this.vo5p9AUA;
        if (pGzD6265 == null) {
            return null;
        }
        return pGzD6265.eszJ2B0a();
    }

    public Lx1jI getController() {
        irvr1b.LksRT6.aXYSYCVY();
        return this.pz7TsV;
    }

    public Display getDefaultDisplay() {
        if (getDisplay() == null) {
            return null;
        }
        Display display = getDisplayManager().getDisplay(0);
        return display != null ? display : getDisplay();
    }

    public RFQ3AA8 getImplementationMode() {
        irvr1b.LksRT6.aXYSYCVY();
        return this.njNibPNp;
    }

    public FjjWA4N getMeteringPointFactory() {
        irvr1b.LksRT6.aXYSYCVY();
        return this.i2VlO;
    }

    public bi7w9jc.RFQ3AA8 getOutputTransform() {
        Matrix matrixZPJpxWz;
        irvr1b.LksRT6.aXYSYCVY();
        try {
            matrixZPJpxWz = this.zYD7SXW6.zPJpxWz(new Size(getWidth(), getHeight()), getLayoutDirection());
        } catch (IllegalStateException unused) {
            matrixZPJpxWz = null;
        }
        Rect rectRjljd6i = this.zYD7SXW6.rjljd6i();
        if (matrixZPJpxWz == null || rectRjljd6i == null) {
            BcXKTU.eszJ2B0a("PreviewView", "Transform info is not ready");
            return null;
        }
        matrixZPJpxWz.preConcat(irvr1b.RkdvoZ.aXYSYCVY(rectRjljd6i));
        if (this.vo5p9AUA instanceof ECK8f) {
            matrixZPJpxWz.postConcat(getMatrix());
        } else if (!getMatrix().isIdentity()) {
            BcXKTU.q1ORKN("PreviewView", "PreviewView needs to be in COMPATIBLE mode for the transform to work correctly.");
        }
        return new bi7w9jc.RFQ3AA8(matrixZPJpxWz, new Size(rectRjljd6i.width(), rectRjljd6i.height()));
    }

    public androidx.lifecycle.ZKBAd getPreviewStreamState() {
        return this.fdmP9GD;
    }

    public N1vNRFSd getScaleType() {
        irvr1b.LksRT6.aXYSYCVY();
        return this.zYD7SXW6.dUI84();
    }

    public B7egvu.JQAVH getScreenFlash() {
        return getScreenFlashInternal();
    }

    public Matrix getSensorToViewTransform() {
        irvr1b.LksRT6.aXYSYCVY();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return this.zYD7SXW6.oZ7qYn(new Size(getWidth(), getHeight()), getLayoutDirection());
    }

    public HUwff.RFQ3AA8 getSurfaceProvider() {
        irvr1b.LksRT6.aXYSYCVY();
        return this.sRtu3PUY;
    }

    public OTtpwH getViewPort() {
        irvr1b.LksRT6.aXYSYCVY();
        Display defaultDisplay = getDefaultDisplay();
        if (defaultDisplay == null) {
            return null;
        }
        return zDWsfFRp(defaultDisplay.getRotation());
    }

    public void ivfTYNl() {
        irvr1b.LksRT6.aXYSYCVY();
        if (this.vo5p9AUA != null) {
            zPJpxWz();
            this.vo5p9AUA.oZ7qYn();
        }
        this.i2VlO.zDWsfFRp(new Size(getWidth(), getHeight()), getLayoutDirection());
        Lx1jI lx1jI = this.pz7TsV;
        if (lx1jI != null) {
            lx1jI.iQPti(getSensorToViewTransform());
        }
    }

    public void oZ7qYn() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.registerDisplayListener(this.xnFvJEz, new Handler(Looper.getMainLooper()));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode()) {
            oZ7qYn();
        }
        addOnLayoutChangeListener(this.cOkM2);
        PGzD6265 pGzD6265 = this.vo5p9AUA;
        if (pGzD6265 != null) {
            pGzD6265.zDWsfFRp();
        }
        eLbhX59K(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.cOkM2);
        PGzD6265 pGzD6265 = this.vo5p9AUA;
        if (pGzD6265 != null) {
            pGzD6265.ivfTYNl();
        }
        Lx1jI lx1jI = this.pz7TsV;
        if (lx1jI != null) {
            lx1jI.osx7Pl0E();
        }
        if (isInEditMode()) {
            return;
        }
        rjljd6i();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.pz7TsV == null) {
            return super.onTouchEvent(motionEvent);
        }
        boolean z10 = motionEvent.getPointerCount() == 1;
        boolean z11 = motionEvent.getAction() == 1;
        boolean z12 = motionEvent.getEventTime() - motionEvent.getDownTime() < ((long) ViewConfiguration.getLongPressTimeout());
        if (!z10 || !z11 || !z12) {
            return this.zigsCJW.osx7Pl0E(motionEvent) || super.onTouchEvent(motionEvent);
        }
        this.bBHqyf = motionEvent;
        performClick();
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.pz7TsV != null) {
            MotionEvent motionEvent = this.bBHqyf;
            float x10 = motionEvent != null ? motionEvent.getX() : getWidth() / 2.0f;
            MotionEvent motionEvent2 = this.bBHqyf;
            this.pz7TsV.f4bPf(this.i2VlO, x10, motionEvent2 != null ? motionEvent2.getY() : getHeight() / 2.0f);
        }
        this.bBHqyf = null;
        return super.performClick();
    }

    public void rjljd6i() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this.xnFvJEz);
    }

    public void setController(Lx1jI lx1jI) {
        irvr1b.LksRT6.aXYSYCVY();
        Lx1jI lx1jI2 = this.pz7TsV;
        if (lx1jI2 != null && lx1jI2 != lx1jI) {
            lx1jI2.osx7Pl0E();
            setScreenFlashUiInfo(null);
        }
        this.pz7TsV = lx1jI;
        eLbhX59K(false);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public void setFrameUpdateListener(Executor executor, LNd998w lNd998w) {
        if (this.njNibPNp == RFQ3AA8.PERFORMANCE) {
            throw new IllegalArgumentException("PERFORMANCE mode doesn't support frame update listener");
        }
        this.dNE3s = executor;
        PGzD6265 pGzD6265 = this.vo5p9AUA;
        if (pGzD6265 != null) {
            pGzD6265.rjljd6i(executor, lNd998w);
        }
    }

    public void setImplementationMode(RFQ3AA8 rfq3aa8) {
        irvr1b.LksRT6.aXYSYCVY();
        this.njNibPNp = rfq3aa8;
        RFQ3AA8 rfq3aa9 = RFQ3AA8.PERFORMANCE;
    }

    public void setScaleType(N1vNRFSd n1vNRFSd) {
        irvr1b.LksRT6.aXYSYCVY();
        this.zYD7SXW6.rJCQt16(n1vNRFSd);
        ivfTYNl();
        eLbhX59K(false);
    }

    public void setScreenFlashOverlayColor(int i10) {
        this.gmzPK.setBackgroundColor(i10);
    }

    public void setScreenFlashWindow(Window window) {
        irvr1b.LksRT6.aXYSYCVY();
        this.gmzPK.setScreenFlashWindow(window);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public OTtpwH zDWsfFRp(int i10) {
        irvr1b.LksRT6.aXYSYCVY();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return new OTtpwH.MY3jR(new Rational(getWidth(), getHeight()), i10).eLbhX59K(getViewPortScaleType()).aXYSYCVY(getLayoutDirection()).eszJ2B0a();
    }

    public void zPJpxWz() {
        Display defaultDisplay;
        androidx.camera.core.impl.UjGBKKw ujGBKKw;
        if (!this.xINpNt2d || (defaultDisplay = getDefaultDisplay()) == null || (ujGBKKw = this.ca3iT) == null) {
            return;
        }
        this.zYD7SXW6.yxejkub(ujGBKKw.q1ORKN(defaultDisplay.getRotation()), defaultDisplay.getRotation());
    }

    public PreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PreviewView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public PreviewView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        RFQ3AA8 rfq3aa8 = ytgMq;
        this.njNibPNp = rfq3aa8;
        JmXmcSi jmXmcSi = new JmXmcSi();
        this.zYD7SXW6 = jmXmcSi;
        this.xINpNt2d = true;
        this.fdmP9GD = new androidx.lifecycle.AfGFIA(XbU7b.IDLE);
        this.vskcqLTQ = new AtomicReference();
        this.i2VlO = new AliKj1I(jmXmcSi);
        this.xnFvJEz = new AAnYcst();
        this.cOkM2 = new View.OnLayoutChangeListener() { // from class: androidx.camera.view.Jg4Z0Io9
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                PreviewView.aXYSYCVY(this.njNibPNp, view, i12, i13, i14, i15, i16, i17, i18, i19);
            }
        };
        this.sRtu3PUY = new MY3jR();
        irvr1b.LksRT6.aXYSYCVY();
        Resources.Theme theme = context.getTheme();
        int[] iArr = ZKBAd.PreviewView;
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, i10, i11);
        androidx.core.view.B7egvu.ajI4U(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i10, i11);
        try {
            setScaleType(N1vNRFSd.fromId(typedArrayObtainStyledAttributes.getInteger(ZKBAd.PreviewView_scaleType, jmXmcSi.dUI84().getId())));
            setImplementationMode(RFQ3AA8.fromId(typedArrayObtainStyledAttributes.getInteger(ZKBAd.PreviewView_implementationMode, rfq3aa8.getId())));
            typedArrayObtainStyledAttributes.recycle();
            this.zigsCJW = new uwd7v4.MY3jR(context, new uwd7v4.MY3jR.AAnYcst() { // from class: androidx.camera.view.XR9Xco
                @Override // uwd7v4.MY3jR.AAnYcst
                public final boolean eszJ2B0a(uwd7v4.MY3jR.RFQ3AA8 rfq3aa9) {
                    return PreviewView.eszJ2B0a(this.eszJ2B0a, rfq3aa9);
                }
            });
            if (getBackground() == null) {
                setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.black));
            }
            ScreenFlashView screenFlashView = new ScreenFlashView(context);
            this.gmzPK = screenFlashView;
            screenFlashView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements DisplayManager.DisplayListener {
        public AAnYcst() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i10) {
            Display defaultDisplay = PreviewView.this.getDefaultDisplay();
            if (defaultDisplay == null || defaultDisplay.getDisplayId() != i10) {
                return;
            }
            PreviewView.this.ivfTYNl();
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i10) {
        }
    }
}
