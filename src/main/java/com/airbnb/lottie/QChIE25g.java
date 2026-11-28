package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class QChIE25g extends Drawable implements Drawable.Callback, Animatable {
    public static final boolean qIFPdAS;
    public static final List rIHX3;
    public static final Executor rVVCuD;
    public ZnYtB8l aunfN;
    public String bBHqyf;
    public final Matrix c7YX1WU9;
    public boolean cOkM2;
    public Map ca3iT;
    public String dNE3s;
    public final Runnable dUMDR3;
    public Rect egwiL;
    public AAnYcst fdmP9GD;
    public RectF gWHlGdCk;
    public boolean gmzPK;
    public boolean gzG2nSGx;
    public RectF hPPIn;
    public RFQ3AA8 i2VlO;
    public Matrix iAc5tE;
    public Handler iKLSkMU1;
    public Canvas jac3rpKK;
    public boolean jjhZYMmG;
    public boolean kEFka3;
    public final ValueAnimator.AnimatorUpdateListener kTQyJgB;
    public int lw3QOa;
    public boolean lxTJQA;
    public Matrix mmRtg;
    public boolean nhkrxQ;
    public HicDZW njNibPNp;
    public Runnable pl7gz;
    public hbft3w.AAnYcst pz7TsV;
    public boolean qLTwSRg;
    public final Semaphore qfNLGfG;
    public RectF rNBr2J6;
    public boolean sRtu3PUY;
    public Paint tEbMphw;
    public Rect tsE7SX;
    public Bitmap unpHX;
    public float utI2b6;
    public final j05nfv3.HicDZW vo5p9AUA;
    public final ArrayList vskcqLTQ;
    public Rect vzUOf;
    public com.airbnb.lottie.MY3jR xDFeab8G;
    public boolean xINpNt2d;
    public final O0DWnU xnFvJEz;
    public qj7xas.RFQ3AA8 ytgMq;
    public boolean zYD7SXW6;
    public hbft3w.MY3jR zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        NONE,
        PLAY,
        RESUME
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(HicDZW hicDZW);
    }

    static {
        qIFPdAS = Build.VERSION.SDK_INT <= 25;
        rIHX3 = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");
        rVVCuD = new ThreadPoolExecutor(0, 2, 35L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new j05nfv3.W7Cnq5());
    }

    public QChIE25g() {
        j05nfv3.HicDZW hicDZW = new j05nfv3.HicDZW();
        this.vo5p9AUA = hicDZW;
        this.gmzPK = true;
        this.zYD7SXW6 = false;
        this.xINpNt2d = false;
        this.fdmP9GD = AAnYcst.NONE;
        this.vskcqLTQ = new ArrayList();
        this.xnFvJEz = new O0DWnU();
        this.cOkM2 = false;
        this.sRtu3PUY = true;
        this.lw3QOa = 255;
        this.gzG2nSGx = false;
        this.aunfN = ZnYtB8l.AUTOMATIC;
        this.lxTJQA = false;
        this.c7YX1WU9 = new Matrix();
        this.jjhZYMmG = false;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.airbnb.lottie.Qq2TyU2J
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                QChIE25g.oZ7qYn(this.eszJ2B0a, valueAnimator);
            }
        };
        this.kTQyJgB = animatorUpdateListener;
        this.qfNLGfG = new Semaphore(1);
        this.dUMDR3 = new Runnable() { // from class: com.airbnb.lottie.AfGFIA
            @Override // java.lang.Runnable
            public final void run() {
                QChIE25g.q1ORKN(this.njNibPNp);
            }
        };
        this.utI2b6 = -3.4028235E38f;
        hicDZW.addUpdateListener(animatorUpdateListener);
    }

    public static /* synthetic */ void mTWLV(QChIE25g qChIE25g) {
        Drawable.Callback callback = qChIE25g.getCallback();
        if (callback != null) {
            callback.invalidateDrawable(qChIE25g);
        }
    }

    public static /* synthetic */ void oZ7qYn(QChIE25g qChIE25g, ValueAnimator valueAnimator) {
        if (qChIE25g.myMyVU()) {
            qChIE25g.invalidateSelf();
            return;
        }
        qj7xas.RFQ3AA8 rfq3aa8 = qChIE25g.ytgMq;
        if (rfq3aa8 != null) {
            rfq3aa8.myMyVU(qChIE25g.vo5p9AUA.uTIfLNK0());
        }
    }

    public static /* synthetic */ void q1ORKN(final QChIE25g qChIE25g) {
        qj7xas.RFQ3AA8 rfq3aa8 = qChIE25g.ytgMq;
        if (rfq3aa8 == null) {
            return;
        }
        try {
            qChIE25g.qfNLGfG.acquire();
            rfq3aa8.myMyVU(qChIE25g.vo5p9AUA.uTIfLNK0());
            if (qIFPdAS && qChIE25g.jjhZYMmG) {
                if (qChIE25g.iKLSkMU1 == null) {
                    qChIE25g.iKLSkMU1 = new Handler(Looper.getMainLooper());
                    qChIE25g.pl7gz = new Runnable() { // from class: com.airbnb.lottie.AliKj1I
                        @Override // java.lang.Runnable
                        public final void run() {
                            QChIE25g.mTWLV(this.njNibPNp);
                        }
                    };
                }
                qChIE25g.iKLSkMU1.post(qChIE25g.pl7gz);
            }
        } catch (InterruptedException unused) {
        } finally {
            qChIE25g.qfNLGfG.release();
        }
    }

    public void aB0u11() {
        this.vo5p9AUA.eTQUrp();
    }

    public boolean aNB31q() {
        return this.sRtu3PUY;
    }

    public boolean ajI4U() {
        return this.nhkrxQ;
    }

    public ZQB7k akPTh9t() {
        HicDZW hicDZW = this.njNibPNp;
        if (hicDZW != null) {
            return hicDZW.uYRSwDm();
        }
        return null;
    }

    public void asrpyB(Animator.AnimatorPauseListener animatorPauseListener) {
        this.vo5p9AUA.removePauseListener(animatorPauseListener);
    }

    public void ax4dV(Animator.AnimatorListener animatorListener) {
        this.vo5p9AUA.removeListener(animatorListener);
    }

    public void bJd1xA(RFQ3AA8 rfq3aa8) {
        this.i2VlO = rfq3aa8;
        hbft3w.AAnYcst aAnYcst = this.pz7TsV;
        if (aAnYcst != null) {
            aAnYcst.zDWsfFRp(rfq3aa8);
        }
    }

    public void bYzRfh(boolean z10) {
        this.xINpNt2d = z10;
    }

    public float baBvqf() {
        return this.vo5p9AUA.rtsRj();
    }

    public void bsO5Vo(final h7sblt.N1vNRFSd n1vNRFSd, final Object obj, final j87p84j.RFQ3AA8 rfq3aa8) {
        qj7xas.RFQ3AA8 rfq3aa9 = this.ytgMq;
        if (rfq3aa9 == null) {
            this.vskcqLTQ.add(new MY3jR() { // from class: com.airbnb.lottie.IMpOqqn
                @Override // com.airbnb.lottie.QChIE25g.MY3jR
                public final void eszJ2B0a(HicDZW hicDZW) {
                    this.eszJ2B0a.bsO5Vo(n1vNRFSd, obj, rfq3aa8);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (n1vNRFSd == h7sblt.N1vNRFSd.eLbhX59K) {
            rfq3aa9.eszJ2B0a(obj, rfq3aa8);
        } else if (n1vNRFSd.zDWsfFRp() != null) {
            n1vNRFSd.zDWsfFRp().eszJ2B0a(obj, rfq3aa8);
        } else {
            List listCNOKsX = cNOKsX(n1vNRFSd);
            for (int i10 = 0; i10 < listCNOKsX.size(); i10++) {
                ((h7sblt.N1vNRFSd) listCNOKsX.get(i10)).zDWsfFRp().eszJ2B0a(obj, rfq3aa8);
            }
            zIsEmpty = true ^ listCNOKsX.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (obj == FsJiNjAN.gA0EO) {
                yeAakhkZ(oqgjooY());
            }
        }
    }

    public boolean bzHsCEa() {
        return this.cOkM2;
    }

    public final void c1pvtY() {
        HicDZW hicDZW = this.njNibPNp;
        if (hicDZW == null) {
            return;
        }
        qj7xas.RFQ3AA8 rfq3aa8 = new qj7xas.RFQ3AA8(this, hkpzcs0s.Jg4Z0Io9.eszJ2B0a(hicDZW), hicDZW.qLLw0g(), hicDZW);
        this.ytgMq = rfq3aa8;
        if (this.kEFka3) {
            rfq3aa8.d3penA(true);
        }
        this.ytgMq.m7KrVcu(this.sRtu3PUY);
    }

    public List cNOKsX(h7sblt.N1vNRFSd n1vNRFSd) {
        if (this.ytgMq == null) {
            j05nfv3.XbU7b.eLbhX59K("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.ytgMq.eLbhX59K(n1vNRFSd, 0, arrayList, new h7sblt.N1vNRFSd(new String[0]));
        return arrayList;
    }

    public void cSo0B(boolean z10) {
        this.zYD7SXW6 = z10;
    }

    public final void ceTXybVl(int i10, int i11) {
        Bitmap bitmap = this.unpHX;
        if (bitmap == null || bitmap.getWidth() < i10 || this.unpHX.getHeight() < i11) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
            this.unpHX = bitmapCreateBitmap;
            this.jac3rpKK.setBitmap(bitmapCreateBitmap);
            this.jjhZYMmG = true;
            return;
        }
        if (this.unpHX.getWidth() > i10 || this.unpHX.getHeight() > i11) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.unpHX, 0, 0, i10, i11);
            this.unpHX = bitmapCreateBitmap2;
            this.jac3rpKK.setBitmap(bitmapCreateBitmap2);
            this.jjhZYMmG = true;
        }
    }

    public final boolean cn2fu() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        if (parent instanceof ViewGroup) {
            return !((ViewGroup) parent).getClipChildren();
        }
        return false;
    }

    public final void d3penA() {
        if (this.jac3rpKK != null) {
            return;
        }
        this.jac3rpKK = new Canvas();
        this.gWHlGdCk = new RectF();
        this.mmRtg = new Matrix();
        this.iAc5tE = new Matrix();
        this.egwiL = new Rect();
        this.hPPIn = new RectF();
        this.tEbMphw = new w7alo.MY3jR();
        this.vzUOf = new Rect();
        this.tsE7SX = new Rect();
        this.rNBr2J6 = new RectF();
    }

    public int dhljW() {
        return this.vo5p9AUA.getRepeatCount();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float fANB31q;
        float fUTIfLNK0;
        qj7xas.RFQ3AA8 rfq3aa8 = this.ytgMq;
        if (rfq3aa8 == null) {
            return;
        }
        boolean zMyMyVU = myMyVU();
        if (zMyMyVU) {
            try {
                this.qfNLGfG.acquire();
            } catch (InterruptedException unused) {
                if (!zMyMyVU) {
                    return;
                } else {
                    if ((fANB31q > fUTIfLNK0 ? 1 : (fANB31q == fUTIfLNK0 ? 0 : -1)) == 0) {
                        return;
                    }
                }
            } finally {
                if (N1vNRFSd.oZ7qYn()) {
                    N1vNRFSd.eLbhX59K("Drawable#draw");
                }
                if (zMyMyVU) {
                    this.qfNLGfG.release();
                    if (rfq3aa8.aNB31q() != this.vo5p9AUA.uTIfLNK0()) {
                        rVVCuD.execute(this.dUMDR3);
                    }
                }
            }
        }
        if (N1vNRFSd.oZ7qYn()) {
            N1vNRFSd.aXYSYCVY("Drawable#draw");
        }
        if (zMyMyVU && xtDvlagA()) {
            yeAakhkZ(this.vo5p9AUA.uTIfLNK0());
        }
        if (this.xINpNt2d) {
            try {
                if (this.lxTJQA) {
                    pIeOLUO0(canvas, rfq3aa8);
                } else {
                    fk0tr(canvas);
                }
            } catch (Throwable th2) {
                j05nfv3.XbU7b.aXYSYCVY("Lottie crashed in draw!", th2);
            }
        } else if (this.lxTJQA) {
            pIeOLUO0(canvas, rfq3aa8);
        } else {
            fk0tr(canvas);
        }
        this.jjhZYMmG = false;
    }

    public boolean e13FQ6() {
        if (isVisible()) {
            return this.vo5p9AUA.isRunning();
        }
        AAnYcst aAnYcst = this.fdmP9GD;
        return aAnYcst == AAnYcst.PLAY || aAnYcst == AAnYcst.RESUME;
    }

    public void eImdmIyv() {
        this.vskcqLTQ.clear();
        this.vo5p9AUA.cancel();
        if (isVisible()) {
            return;
        }
        this.fdmP9GD = AAnYcst.NONE;
    }

    public final void eTQUrp() {
        HicDZW hicDZW = this.njNibPNp;
        if (hicDZW == null) {
            return;
        }
        this.lxTJQA = this.aunfN.useSoftwareRendering(Build.VERSION.SDK_INT, hicDZW.jAM6dcNA(), hicDZW.uTIfLNK0());
    }

    public void egsKh() {
        this.vskcqLTQ.clear();
        this.vo5p9AUA.zPJpxWz();
        if (isVisible()) {
            return;
        }
        this.fdmP9GD = AAnYcst.NONE;
    }

    public void elpzZmY(final float f10, final float f11) {
        HicDZW hicDZW = this.njNibPNp;
        if (hicDZW == null) {
            this.vskcqLTQ.add(new MY3jR() { // from class: com.airbnb.lottie.XR9Xco
                @Override // com.airbnb.lottie.QChIE25g.MY3jR
                public final void eszJ2B0a(HicDZW hicDZW2) {
                    this.eszJ2B0a.elpzZmY(f10, f11);
                }
            });
        } else {
            tV9jQB5((int) j05nfv3.Lx1jI.rjljd6i(hicDZW.mTWLV(), this.njNibPNp.osx7Pl0E(), f10), (int) j05nfv3.Lx1jI.rjljd6i(this.njNibPNp.mTWLV(), this.njNibPNp.osx7Pl0E(), f11));
        }
    }

    public com.airbnb.lottie.MY3jR f4bPf() {
        com.airbnb.lottie.MY3jR mY3jR = this.xDFeab8G;
        return mY3jR != null ? mY3jR : N1vNRFSd.zDWsfFRp();
    }

    public void fDw2PHn(float f10) {
        this.vo5p9AUA.z3luKc(f10);
    }

    public HicDZW fIz14cTt() {
        return this.njNibPNp;
    }

    public void fJF5ikJ(boolean z10) {
        this.vo5p9AUA.ceTXybVl(z10);
    }

    public final void fk0tr(Canvas canvas) {
        qj7xas.RFQ3AA8 rfq3aa8 = this.ytgMq;
        HicDZW hicDZW = this.njNibPNp;
        if (rfq3aa8 == null || hicDZW == null) {
            return;
        }
        this.c7YX1WU9.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            this.c7YX1WU9.preScale(bounds.width() / hicDZW.aXYSYCVY().width(), bounds.height() / hicDZW.aXYSYCVY().height());
            this.c7YX1WU9.preTranslate(bounds.left, bounds.top);
        }
        rfq3aa8.ivfTYNl(canvas, this.c7YX1WU9, this.lw3QOa);
    }

    public void g6RGH0(int i10) {
        this.vo5p9AUA.setRepeatMode(i10);
    }

    public void gA0EO(Canvas canvas, Matrix matrix) {
        float fANB31q;
        float fUTIfLNK0;
        qj7xas.RFQ3AA8 rfq3aa8 = this.ytgMq;
        HicDZW hicDZW = this.njNibPNp;
        if (rfq3aa8 == null || hicDZW == null) {
            return;
        }
        boolean zMyMyVU = myMyVU();
        if (zMyMyVU) {
            try {
                this.qfNLGfG.acquire();
                if (xtDvlagA()) {
                    yeAakhkZ(this.vo5p9AUA.uTIfLNK0());
                }
            } catch (InterruptedException unused) {
                if (zMyMyVU) {
                    if (fANB31q != fUTIfLNK0) {
                        return;
                    } else {
                        return;
                    }
                }
                return;
            } finally {
                if (zMyMyVU) {
                    this.qfNLGfG.release();
                    if (rfq3aa8.aNB31q() != this.vo5p9AUA.uTIfLNK0()) {
                        rVVCuD.execute(this.dUMDR3);
                    }
                }
            }
        }
        if (this.lxTJQA) {
            canvas.save();
            canvas.concat(matrix);
            pIeOLUO0(canvas, rfq3aa8);
            canvas.restore();
        } else {
            rfq3aa8.ivfTYNl(canvas, matrix, this.lw3QOa);
        }
        this.jjhZYMmG = false;
    }

    public boolean gGesuy64(HicDZW hicDZW) {
        if (this.njNibPNp == hicDZW) {
            return false;
        }
        this.jjhZYMmG = true;
        mK94T();
        this.njNibPNp = hicDZW;
        c1pvtY();
        this.vo5p9AUA.nyeBEo(hicDZW);
        yeAakhkZ(this.vo5p9AUA.getAnimatedFraction());
        Iterator it2 = new ArrayList(this.vskcqLTQ).iterator();
        while (it2.hasNext()) {
            MY3jR mY3jR = (MY3jR) it2.next();
            if (mY3jR != null) {
                mY3jR.eszJ2B0a(hicDZW);
            }
            it2.remove();
        }
        this.vskcqLTQ.clear();
        hicDZW.c1pvtY(this.qLTwSRg);
        eTQUrp();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public QLaNltKD gOqrBax(String str) {
        HicDZW hicDZW = this.njNibPNp;
        if (hicDZW == null) {
            return null;
        }
        return (QLaNltKD) hicDZW.zPJpxWz().get(str);
    }

    public boolean gbFHS2() {
        qj7xas.RFQ3AA8 rfq3aa8 = this.ytgMq;
        return rfq3aa8 != null && rfq3aa8.fIz14cTt();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.lw3QOa;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        HicDZW hicDZW = this.njNibPNp;
        if (hicDZW == null) {
            return -1;
        }
        return hicDZW.aXYSYCVY().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        HicDZW hicDZW = this.njNibPNp;
        if (hicDZW == null) {
            return -1;
        }
        return hicDZW.aXYSYCVY().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public void h50zL1N(final String str) {
        HicDZW hicDZW = this.njNibPNp;
        if (hicDZW == null) {
            this.vskcqLTQ.add(new MY3jR() { // from class: com.airbnb.lottie.ZKBAd
                @Override // com.airbnb.lottie.QChIE25g.MY3jR
                public final void eszJ2B0a(HicDZW hicDZW2) {
                    this.eszJ2B0a.h50zL1N(str);
                }
            });
            return;
        }
        h7sblt.GU39Hcg gU39HcgQ1ORKN = hicDZW.q1ORKN(str);
        if (gU39HcgQ1ORKN != null) {
            pwNLHN6((int) (gU39HcgQ1ORKN.aXYSYCVY + gU39HcgQ1ORKN.eLbhX59K));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void hFmLjv(final String str, final String str2, final boolean z10) {
        HicDZW hicDZW = this.njNibPNp;
        if (hicDZW == null) {
            this.vskcqLTQ.add(new MY3jR() { // from class: com.airbnb.lottie.GMtmhHQ
                @Override // com.airbnb.lottie.QChIE25g.MY3jR
                public final void eszJ2B0a(HicDZW hicDZW2) {
                    this.eszJ2B0a.hFmLjv(str, str2, z10);
                }
            });
            return;
        }
        h7sblt.GU39Hcg gU39HcgQ1ORKN = hicDZW.q1ORKN(str);
        if (gU39HcgQ1ORKN == null) {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
        int i10 = (int) gU39HcgQ1ORKN.aXYSYCVY;
        h7sblt.GU39Hcg gU39HcgQ1ORKN2 = this.njNibPNp.q1ORKN(str2);
        if (gU39HcgQ1ORKN2 != null) {
            tV9jQB5(i10, (int) (gU39HcgQ1ORKN2.aXYSYCVY + (z10 ? 1.0f : 0.0f)));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str2 + ".");
    }

    public final hbft3w.AAnYcst hOK23P5() {
        hbft3w.AAnYcst aAnYcst = this.pz7TsV;
        if (aAnYcst != null && !aAnYcst.aXYSYCVY(sVizei())) {
            this.pz7TsV = null;
        }
        if (this.pz7TsV == null) {
            this.pz7TsV = new hbft3w.AAnYcst(getCallback(), this.dNE3s, this.i2VlO, this.njNibPNp.zPJpxWz());
        }
        return this.pz7TsV;
    }

    public ZnYtB8l htsFy() {
        return this.lxTJQA ? ZnYtB8l.SOFTWARE : ZnYtB8l.HARDWARE;
    }

    public void iQPti() {
        this.vskcqLTQ.clear();
        this.vo5p9AUA.n84TFkA9();
        if (isVisible()) {
            return;
        }
        this.fdmP9GD = AAnYcst.NONE;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable.Callback callback;
        if (this.jjhZYMmG) {
            return;
        }
        this.jjhZYMmG = true;
        if ((!qIFPdAS || Looper.getMainLooper() == Looper.myLooper()) && (callback = getCallback()) != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return qCP0O();
    }

    public void ixFdeR(boolean z10) {
        this.qLTwSRg = z10;
        HicDZW hicDZW = this.njNibPNp;
        if (hicDZW != null) {
            hicDZW.c1pvtY(z10);
        }
    }

    public h7sblt.GU39Hcg jNLC3lHE() {
        Iterator it2 = rIHX3.iterator();
        h7sblt.GU39Hcg gU39HcgQ1ORKN = null;
        while (it2.hasNext()) {
            gU39HcgQ1ORKN = this.njNibPNp.q1ORKN((String) it2.next());
            if (gU39HcgQ1ORKN != null) {
                break;
            }
        }
        return gU39HcgQ1ORKN;
    }

    public void jQ1un5PA(final String str) {
        HicDZW hicDZW = this.njNibPNp;
        if (hicDZW == null) {
            this.vskcqLTQ.add(new MY3jR() { // from class: com.airbnb.lottie.EY5bX
                @Override // com.airbnb.lottie.QChIE25g.MY3jR
                public final void eszJ2B0a(HicDZW hicDZW2) {
                    this.eszJ2B0a.jQ1un5PA(str);
                }
            });
            return;
        }
        h7sblt.GU39Hcg gU39HcgQ1ORKN = hicDZW.q1ORKN(str);
        if (gU39HcgQ1ORKN != null) {
            rxiMtKDl((int) gU39HcgQ1ORKN.aXYSYCVY);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void jwHWK(String str) {
        this.bBHqyf = str;
        hbft3w.MY3jR mY3jRM7KrVcu = m7KrVcu();
        if (mY3jRM7KrVcu != null) {
            mY3jRM7KrVcu.eLbhX59K(str);
        }
    }

    public void k1RnCK1W(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.vo5p9AUA.removeUpdateListener(animatorUpdateListener);
    }

    public boolean k3b39g5() {
        return this.ca3iT == null && this.njNibPNp.eLbhX59K().jAM6dcNA() > 0;
    }

    public void k85yoboL(final float f10) {
        HicDZW hicDZW = this.njNibPNp;
        if (hicDZW == null) {
            this.vskcqLTQ.add(new MY3jR() { // from class: com.airbnb.lottie.I1KGSb0S
                @Override // com.airbnb.lottie.QChIE25g.MY3jR
                public final void eszJ2B0a(HicDZW hicDZW2) {
                    this.eszJ2B0a.k85yoboL(f10);
                }
            });
        } else {
            rxiMtKDl((int) j05nfv3.Lx1jI.rjljd6i(hicDZW.mTWLV(), this.njNibPNp.osx7Pl0E(), f10));
        }
    }

    public float kOOHmYh() {
        return this.vo5p9AUA.rJCQt16();
    }

    public Bitmap kuaYnerb(String str, Bitmap bitmap) {
        hbft3w.AAnYcst aAnYcstHOK23P5 = hOK23P5();
        if (aAnYcstHOK23P5 == null) {
            j05nfv3.XbU7b.eLbhX59K("Cannot update bitmap. Most likely the drawable is not added to a View which prevents Lottie from getting a Context.");
            return null;
        }
        Bitmap bitmapIvfTYNl = aAnYcstHOK23P5.ivfTYNl(str, bitmap);
        invalidateSelf();
        return bitmapIvfTYNl;
    }

    public final hbft3w.MY3jR m7KrVcu() {
        if (getCallback() == null) {
            return null;
        }
        if (this.zigsCJW == null) {
            hbft3w.MY3jR mY3jR = new hbft3w.MY3jR(getCallback(), null);
            this.zigsCJW = mY3jR;
            String str = this.bBHqyf;
            if (str != null) {
                mY3jR.eLbhX59K(str);
            }
        }
        return this.zigsCJW;
    }

    public void mK94T() {
        if (this.vo5p9AUA.isRunning()) {
            this.vo5p9AUA.cancel();
            if (!isVisible()) {
                this.fdmP9GD = AAnYcst.NONE;
            }
        }
        this.njNibPNp = null;
        this.ytgMq = null;
        this.pz7TsV = null;
        this.utI2b6 = -3.4028235E38f;
        this.vo5p9AUA.rjljd6i();
        invalidateSelf();
    }

    public boolean myMyVU() {
        return f4bPf() == com.airbnb.lottie.MY3jR.ENABLED;
    }

    public void n84TFkA9(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.vo5p9AUA.addUpdateListener(animatorUpdateListener);
    }

    public void nCkWf(ZnYtB8l znYtB8l) {
        this.aunfN = znYtB8l;
        eTQUrp();
    }

    public void nZaGFW(com.airbnb.lottie.MY3jR mY3jR) {
        this.xDFeab8G = mY3jR;
    }

    public final void nyeBEo(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void o2Yc6s8(final int i10) {
        if (this.njNibPNp == null) {
            this.vskcqLTQ.add(new MY3jR() { // from class: com.airbnb.lottie.Jg4Z0Io9
                @Override // com.airbnb.lottie.QChIE25g.MY3jR
                public final void eszJ2B0a(HicDZW hicDZW) {
                    this.eszJ2B0a.o2Yc6s8(i10);
                }
            });
        } else {
            this.vo5p9AUA.wtGiK9b(i10);
        }
    }

    public Typeface oFBLnx7(h7sblt.RFQ3AA8 rfq3aa8) {
        Map map = this.ca3iT;
        if (map != null) {
            String strEszJ2B0a = rfq3aa8.eszJ2B0a();
            if (map.containsKey(strEszJ2B0a)) {
                return (Typeface) map.get(strEszJ2B0a);
            }
            String strAXYSYCVY = rfq3aa8.aXYSYCVY();
            if (map.containsKey(strAXYSYCVY)) {
                return (Typeface) map.get(strAXYSYCVY);
            }
            String str = rfq3aa8.eszJ2B0a() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + rfq3aa8.eLbhX59K();
            if (map.containsKey(str)) {
                return (Typeface) map.get(str);
            }
        }
        hbft3w.MY3jR mY3jRM7KrVcu = m7KrVcu();
        if (mY3jRM7KrVcu != null) {
            return mY3jRM7KrVcu.aXYSYCVY(rfq3aa8);
        }
        return null;
    }

    public void oG3PNj(boolean z10) {
        if (z10 != this.sRtu3PUY) {
            this.sRtu3PUY = z10;
            qj7xas.RFQ3AA8 rfq3aa8 = this.ytgMq;
            if (rfq3aa8 != null) {
                rfq3aa8.m7KrVcu(z10);
            }
            invalidateSelf();
        }
    }

    public void oZuW0(String str) {
        this.dNE3s = str;
    }

    public float oqgjooY() {
        return this.vo5p9AUA.uTIfLNK0();
    }

    public void oyaOvpOs(Animator.AnimatorPauseListener animatorPauseListener) {
        this.vo5p9AUA.addPauseListener(animatorPauseListener);
    }

    public void pGHyP() {
        this.vo5p9AUA.removeAllListeners();
    }

    public final void pIeOLUO0(Canvas canvas, qj7xas.RFQ3AA8 rfq3aa8) {
        if (this.njNibPNp == null || rfq3aa8 == null) {
            return;
        }
        d3penA();
        canvas.getMatrix(this.mmRtg);
        canvas.getClipBounds(this.egwiL);
        nyeBEo(this.egwiL, this.hPPIn);
        this.mmRtg.mapRect(this.hPPIn);
        wtGiK9b(this.hPPIn, this.egwiL);
        if (this.sRtu3PUY) {
            this.gWHlGdCk.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            rfq3aa8.aXYSYCVY(this.gWHlGdCk, null, false);
        }
        this.mmRtg.mapRect(this.gWHlGdCk);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        sgCXktTD(this.gWHlGdCk, fWidth, fHeight);
        if (!cn2fu()) {
            RectF rectF = this.gWHlGdCk;
            Rect rect = this.egwiL;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.gWHlGdCk.width());
        int iCeil2 = (int) Math.ceil(this.gWHlGdCk.height());
        if (iCeil <= 0 || iCeil2 <= 0) {
            return;
        }
        ceTXybVl(iCeil, iCeil2);
        if (this.jjhZYMmG) {
            this.c7YX1WU9.set(this.mmRtg);
            this.c7YX1WU9.preScale(fWidth, fHeight);
            Matrix matrix = this.c7YX1WU9;
            RectF rectF2 = this.gWHlGdCk;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.unpHX.eraseColor(0);
            rfq3aa8.ivfTYNl(this.jac3rpKK, this.c7YX1WU9, this.lw3QOa);
            this.mmRtg.invert(this.iAc5tE);
            this.iAc5tE.mapRect(this.rNBr2J6, this.gWHlGdCk);
            wtGiK9b(this.rNBr2J6, this.tsE7SX);
        }
        this.vzUOf.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.unpHX, this.vzUOf, this.tsE7SX, this.tEbMphw);
    }

    public int pXVfQS() {
        return this.vo5p9AUA.getRepeatMode();
    }

    public void pfHToxF(Map map) {
        if (map == this.ca3iT) {
            return;
        }
        this.ca3iT = map;
        invalidateSelf();
    }

    public void pjLCAo(boolean z10) {
        if (this.kEFka3 == z10) {
            return;
        }
        this.kEFka3 = z10;
        qj7xas.RFQ3AA8 rfq3aa8 = this.ytgMq;
        if (rfq3aa8 != null) {
            rfq3aa8.d3penA(z10);
        }
    }

    public void pv6OM(boolean z10) {
        this.nhkrxQ = z10;
    }

    public void pwNLHN6(final int i10) {
        if (this.njNibPNp == null) {
            this.vskcqLTQ.add(new MY3jR() { // from class: com.airbnb.lottie.LksRT6
                @Override // com.airbnb.lottie.QChIE25g.MY3jR
                public final void eszJ2B0a(HicDZW hicDZW) {
                    this.eszJ2B0a.pwNLHN6(i10);
                }
            });
        } else {
            this.vo5p9AUA.jdF33N(i10 + 0.99f);
        }
    }

    public boolean qCP0O() {
        j05nfv3.HicDZW hicDZW = this.vo5p9AUA;
        if (hicDZW == null) {
            return false;
        }
        return hicDZW.isRunning();
    }

    public void r5PETn(com.airbnb.lottie.AAnYcst aAnYcst) {
        hbft3w.MY3jR mY3jR = this.zigsCJW;
        if (mY3jR != null) {
            mY3jR.zDWsfFRp(aAnYcst);
        }
    }

    public void rCZ0V() {
        if (this.ytgMq == null) {
            this.vskcqLTQ.add(new MY3jR() { // from class: com.airbnb.lottie.RNKsLmd
                @Override // com.airbnb.lottie.QChIE25g.MY3jR
                public final void eszJ2B0a(HicDZW hicDZW) {
                    this.eszJ2B0a.rCZ0V();
                }
            });
            return;
        }
        eTQUrp();
        if (sMxPLer(sVizei()) || dhljW() == 0) {
            if (isVisible()) {
                this.vo5p9AUA.bsO5Vo();
                this.fdmP9GD = AAnYcst.NONE;
            } else {
                this.fdmP9GD = AAnYcst.PLAY;
            }
        }
        if (sMxPLer(sVizei())) {
            return;
        }
        h7sblt.GU39Hcg gU39HcgJNLC3lHE = jNLC3lHE();
        if (gU39HcgJNLC3lHE != null) {
            o2Yc6s8((int) gU39HcgJNLC3lHE.aXYSYCVY);
        } else {
            o2Yc6s8((int) (baBvqf() < 0.0f ? wZvYQ() : kOOHmYh()));
        }
        this.vo5p9AUA.zPJpxWz();
        if (isVisible()) {
            return;
        }
        this.fdmP9GD = AAnYcst.NONE;
    }

    public void rD35B(boolean z10) {
        this.cOkM2 = z10;
    }

    public void rE2D9ww(boolean z10) {
        if (z10 != this.gzG2nSGx) {
            this.gzG2nSGx = z10;
            invalidateSelf();
        }
    }

    public int rrOpSI() {
        return (int) this.vo5p9AUA.uYRSwDm();
    }

    public void rtsRj(Animator.AnimatorListener animatorListener) {
        this.vo5p9AUA.addListener(animatorListener);
    }

    public void rxiMtKDl(final int i10) {
        if (this.njNibPNp == null) {
            this.vskcqLTQ.add(new MY3jR() { // from class: com.airbnb.lottie.RkdvoZ
                @Override // com.airbnb.lottie.QChIE25g.MY3jR
                public final void eszJ2B0a(HicDZW hicDZW) {
                    this.eszJ2B0a.rxiMtKDl(i10);
                }
            });
        } else {
            this.vo5p9AUA.fk0tr(i10);
        }
    }

    public boolean sMxPLer(Context context) {
        if (this.zYD7SXW6) {
            return true;
        }
        return this.gmzPK && N1vNRFSd.osx7Pl0E().eszJ2B0a(context) == osq5k5x.MY3jR.STANDARD_MOTION;
    }

    public final Context sVizei() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.lw3QOa = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        j05nfv3.XbU7b.eLbhX59K("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z10, z11);
        if (z10) {
            AAnYcst aAnYcst = this.fdmP9GD;
            if (aAnYcst == AAnYcst.PLAY) {
                rCZ0V();
                return visible;
            }
            if (aAnYcst == AAnYcst.RESUME) {
                u4hrVG5i();
                return visible;
            }
        } else {
            if (this.vo5p9AUA.isRunning()) {
                iQPti();
                this.fdmP9GD = AAnYcst.RESUME;
                return visible;
            }
            if (zIsVisible) {
                this.fdmP9GD = AAnYcst.NONE;
            }
        }
        return visible;
    }

    public final void sgCXktTD(RectF rectF, float f10, float f11) {
        rectF.set(rectF.left * f10, rectF.top * f11, rectF.right * f10, rectF.bottom * f11);
    }

    public Bitmap sgXstV(String str) {
        hbft3w.AAnYcst aAnYcstHOK23P5 = hOK23P5();
        if (aAnYcstHOK23P5 != null) {
            return aAnYcstHOK23P5.eszJ2B0a(str);
        }
        return null;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        rCZ0V();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        egsKh();
    }

    public boolean supclA() {
        qj7xas.RFQ3AA8 rfq3aa8 = this.ytgMq;
        return rfq3aa8 != null && rfq3aa8.sVizei();
    }

    public void sxIF4R1(final String str) {
        HicDZW hicDZW = this.njNibPNp;
        if (hicDZW == null) {
            this.vskcqLTQ.add(new MY3jR() { // from class: com.airbnb.lottie.JmXmcSi
                @Override // com.airbnb.lottie.QChIE25g.MY3jR
                public final void eszJ2B0a(HicDZW hicDZW2) {
                    this.eszJ2B0a.sxIF4R1(str);
                }
            });
            return;
        }
        h7sblt.GU39Hcg gU39HcgQ1ORKN = hicDZW.q1ORKN(str);
        if (gU39HcgQ1ORKN != null) {
            int i10 = (int) gU39HcgQ1ORKN.aXYSYCVY;
            tV9jQB5(i10, ((int) gU39HcgQ1ORKN.eLbhX59K) + i10);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    public void tV9jQB5(final int i10, final int i11) {
        if (this.njNibPNp == null) {
            this.vskcqLTQ.add(new MY3jR() { // from class: com.airbnb.lottie.H8UuVVi
                @Override // com.airbnb.lottie.QChIE25g.MY3jR
                public final void eszJ2B0a(HicDZW hicDZW) {
                    this.eszJ2B0a.tV9jQB5(i10, i11);
                }
            });
        } else {
            this.vo5p9AUA.gA0EO(i10, i11 + 0.99f);
        }
    }

    public void u4hrVG5i() {
        if (this.ytgMq == null) {
            this.vskcqLTQ.add(new MY3jR() { // from class: com.airbnb.lottie.ItX6BnZf
                @Override // com.airbnb.lottie.QChIE25g.MY3jR
                public final void eszJ2B0a(HicDZW hicDZW) {
                    this.eszJ2B0a.u4hrVG5i();
                }
            });
            return;
        }
        eTQUrp();
        if (sMxPLer(sVizei()) || dhljW() == 0) {
            if (isVisible()) {
                this.vo5p9AUA.mK94T();
                this.fdmP9GD = AAnYcst.NONE;
            } else {
                this.fdmP9GD = AAnYcst.RESUME;
            }
        }
        if (sMxPLer(sVizei())) {
            return;
        }
        o2Yc6s8((int) (baBvqf() < 0.0f ? wZvYQ() : kOOHmYh()));
        this.vo5p9AUA.zPJpxWz();
        if (isVisible()) {
            return;
        }
        this.fdmP9GD = AAnYcst.NONE;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public float wZvYQ() {
        return this.vo5p9AUA.jAM6dcNA();
    }

    public final void wtGiK9b(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public void wzitIAJ8(int i10) {
        this.vo5p9AUA.setRepeatCount(i10);
    }

    public void xAepMXB(final float f10) {
        HicDZW hicDZW = this.njNibPNp;
        if (hicDZW == null) {
            this.vskcqLTQ.add(new MY3jR() { // from class: com.airbnb.lottie.PGzD6265
                @Override // com.airbnb.lottie.QChIE25g.MY3jR
                public final void eszJ2B0a(HicDZW hicDZW2) {
                    this.eszJ2B0a.xAepMXB(f10);
                }
            });
        } else {
            this.vo5p9AUA.jdF33N(j05nfv3.Lx1jI.rjljd6i(hicDZW.mTWLV(), this.njNibPNp.osx7Pl0E(), f10));
        }
    }

    public final boolean xtDvlagA() {
        HicDZW hicDZW = this.njNibPNp;
        if (hicDZW == null) {
            return false;
        }
        float f10 = this.utI2b6;
        float fUTIfLNK0 = this.vo5p9AUA.uTIfLNK0();
        this.utI2b6 = fUTIfLNK0;
        return Math.abs(fUTIfLNK0 - f10) * hicDZW.zDWsfFRp() >= 50.0f;
    }

    public boolean yRhi0ouT(UvR31Td uvR31Td) {
        return this.xnFvJEz.aXYSYCVY(uvR31Td);
    }

    public boolean ydGaB1bU() {
        return this.gzG2nSGx;
    }

    public void yeAakhkZ(final float f10) {
        if (this.njNibPNp == null) {
            this.vskcqLTQ.add(new MY3jR() { // from class: com.airbnb.lottie.UjGBKKw
                @Override // com.airbnb.lottie.QChIE25g.MY3jR
                public final void eszJ2B0a(HicDZW hicDZW) {
                    this.eszJ2B0a.yeAakhkZ(f10);
                }
            });
            return;
        }
        if (N1vNRFSd.oZ7qYn()) {
            N1vNRFSd.aXYSYCVY("Drawable#setProgress");
        }
        this.vo5p9AUA.wtGiK9b(this.njNibPNp.oZ7qYn(f10));
        if (N1vNRFSd.oZ7qYn()) {
            N1vNRFSd.eLbhX59K("Drawable#setProgress");
        }
    }

    public String yiLiUsMh() {
        return this.dNE3s;
    }

    public void z3luKc(UvR31Td uvR31Td, boolean z10) {
        boolean zEszJ2B0a = this.xnFvJEz.eszJ2B0a(uvR31Td, z10);
        if (this.njNibPNp == null || !zEszJ2B0a) {
            return;
        }
        c1pvtY();
    }

    public void zgyCN88q() {
        this.vo5p9AUA.removeAllUpdateListeners();
        this.vo5p9AUA.addUpdateListener(this.kTQyJgB);
    }

    public B7egvu zlPyDfl() {
        return null;
    }

    public void jdF33N() {
    }

    public void e0iijGfH(B7egvu b7egvu) {
    }
}
