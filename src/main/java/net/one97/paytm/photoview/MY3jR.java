package net.one97.paytm.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MY3jR implements View.OnTouchListener, p264ij.N1vNRFSd, GestureDetector.OnDoubleTapListener, ViewTreeObserver.OnGlobalLayoutListener {
    public static final Interpolator aunfN = new AccelerateDecelerateInterpolator();
    public View.OnLongClickListener bBHqyf;
    public int cOkM2;
    public GestureDetector fdmP9GD;
    public boolean kEFka3;
    public LNd998w lw3QOa;
    public int sRtu3PUY;
    public p264ij.LNd998w vskcqLTQ;
    public WeakReference xINpNt2d;
    public int xnFvJEz;
    public int ytgMq;
    public float njNibPNp = 1.0f;
    public float vo5p9AUA = 1.75f;
    public float gmzPK = 3.0f;
    public boolean zYD7SXW6 = true;
    public final Matrix pz7TsV = new Matrix();
    public final Matrix dNE3s = new Matrix();
    public final Matrix i2VlO = new Matrix();
    public final RectF zigsCJW = new RectF();
    public final float[] ca3iT = new float[9];
    public int qLTwSRg = 2;
    public ImageView.ScaleType nhkrxQ = ImageView.ScaleType.FIT_CENTER;
    public float gzG2nSGx = 0.0f;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements Runnable {
        public int gmzPK;
        public final p295jj.RFQ3AA8 njNibPNp;
        public int vo5p9AUA;

        public LNd998w(Context context) {
            this.njNibPNp = p295jj.RFQ3AA8.osx7Pl0E(context);
        }

        public void aXYSYCVY(int i10, int i11, int i12, int i13) {
            int i14;
            int iRound;
            int i15;
            int iRound2;
            RectF rectFUYRSwDm = MY3jR.this.uYRSwDm();
            if (rectFUYRSwDm == null) {
                return;
            }
            int iRound3 = Math.round(-rectFUYRSwDm.left);
            float f10 = i10;
            if (f10 < rectFUYRSwDm.width()) {
                iRound = Math.round(rectFUYRSwDm.width() - f10);
                i14 = 0;
            } else {
                i14 = iRound3;
                iRound = i14;
            }
            int iRound4 = Math.round(-rectFUYRSwDm.top);
            float f11 = i11;
            if (f11 < rectFUYRSwDm.height()) {
                iRound2 = Math.round(rectFUYRSwDm.height() - f11);
                i15 = 0;
            } else {
                i15 = iRound4;
                iRound2 = i15;
            }
            this.vo5p9AUA = iRound3;
            this.gmzPK = iRound4;
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.njNibPNp.aXYSYCVY(iRound3, iRound4, i12, i13, i14, iRound, i15, iRound2, 0, 0);
        }

        public void eszJ2B0a() {
            this.njNibPNp.eLbhX59K(true);
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView imageViewRJCQt16;
            if (this.njNibPNp.dUI84() || (imageViewRJCQt16 = MY3jR.this.rJCQt16()) == null || !this.njNibPNp.eszJ2B0a()) {
                return;
            }
            int iZDWsfFRp = this.njNibPNp.zDWsfFRp();
            int iIvfTYNl = this.njNibPNp.ivfTYNl();
            MY3jR.this.i2VlO.postTranslate(this.vo5p9AUA - iZDWsfFRp, this.gmzPK - iIvfTYNl);
            MY3jR mY3jR = MY3jR.this;
            mY3jR.jdF33N(mY3jR.mTWLV());
            this.vo5p9AUA = iZDWsfFRp;
            this.gmzPK = iIvfTYNl;
            p234hj.MY3jR.eLbhX59K(imageViewRJCQt16, this);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.photoview.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1856MY3jR extends GestureDetector.SimpleOnGestureListener {
        public C1856MY3jR() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (MY3jR.this.bBHqyf != null) {
                MY3jR.this.bBHqyf.onLongClick(MY3jR.this.rJCQt16());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public final long gmzPK = System.currentTimeMillis();
        public final float njNibPNp;
        public final float vo5p9AUA;
        public final float xINpNt2d;
        public final float zYD7SXW6;

        public RFQ3AA8(float f10, float f11, float f12, float f13) {
            this.njNibPNp = f12;
            this.vo5p9AUA = f13;
            this.zYD7SXW6 = f10;
            this.xINpNt2d = f11;
        }

        public final float eszJ2B0a() {
            return MY3jR.aunfN.getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.gmzPK) * 1.0f) / 200.0f));
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView imageViewRJCQt16 = MY3jR.this.rJCQt16();
            if (imageViewRJCQt16 == null) {
                return;
            }
            float fEszJ2B0a = eszJ2B0a();
            float f10 = this.zYD7SXW6;
            float fSMxPLer = (f10 + ((this.xINpNt2d - f10) * fEszJ2B0a)) / MY3jR.this.sMxPLer();
            MY3jR.this.i2VlO.postScale(fSMxPLer, fSMxPLer, this.njNibPNp, this.vo5p9AUA);
            MY3jR.this.rjljd6i();
            if (fEszJ2B0a < 1.0f) {
                p234hj.MY3jR.eLbhX59K(imageViewRJCQt16, this);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface W7Cnq5 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b {
    }

    public MY3jR(ImageView imageView) {
        this.xINpNt2d = new WeakReference(imageView);
        imageView.setOnTouchListener(this);
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        gA0EO(imageView);
        if (imageView.isInEditMode()) {
            return;
        }
        this.vskcqLTQ = p264ij.W7Cnq5.eszJ2B0a(imageView.getContext(), this);
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new C1856MY3jR());
        this.fdmP9GD = gestureDetector;
        gestureDetector.setOnDoubleTapListener(this);
        rrOpSI(true);
    }

    public static boolean eTQUrp(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            return false;
        }
        if (AAnYcst.eszJ2B0a[scaleType.ordinal()] != 1) {
            return true;
        }
        throw new IllegalArgumentException(scaleType.name() + " is not supported in PhotoView");
    }

    public static void gA0EO(ImageView imageView) {
        if (imageView == null || (imageView instanceof PhotoView)) {
            return;
        }
        ImageView.ScaleType scaleType = ImageView.ScaleType.MATRIX;
        if (scaleType.equals(imageView.getScaleType())) {
            return;
        }
        imageView.setScaleType(scaleType);
    }

    public static boolean mK94T(ImageView imageView) {
        return (imageView == null || imageView.getDrawable() == null) ? false : true;
    }

    public static void q1ORKN(float f10, float f11, float f12) {
        if (f10 >= f11) {
            throw new IllegalArgumentException("MinZoom has to be less than MidZoom");
        }
        if (f11 >= f12) {
            throw new IllegalArgumentException("MidZoom has to be less than MaxZoom");
        }
    }

    public void aNB31q(float f10) {
        sVizei(f10, false);
    }

    @Override // p264ij.N1vNRFSd
    public final void aXYSYCVY(float f10, float f11) {
        ViewParent parent;
        ImageView imageViewRJCQt16 = rJCQt16();
        this.i2VlO.postTranslate(f10, f11);
        rjljd6i();
        if (!this.zYD7SXW6 || this.vskcqLTQ.eLbhX59K()) {
            return;
        }
        int i10 = this.qLTwSRg;
        if ((i10 == 2 || ((i10 == 0 && f10 >= 1.0f) || (i10 == 1 && f10 <= -1.0f))) && (parent = imageViewRJCQt16.getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
    }

    public float bsO5Vo() {
        return this.njNibPNp;
    }

    public final ImageView.ScaleType c1pvtY() {
        return this.nhkrxQ;
    }

    public final void ceTXybVl(View.OnLongClickListener onLongClickListener) {
        this.bBHqyf = onLongClickListener;
    }

    public final float eImdmIyv(Matrix matrix, int i10) {
        matrix.getValues(this.ca3iT);
        return this.ca3iT[i10];
    }

    @Override // p264ij.N1vNRFSd
    public final void eLbhX59K(float f10, float f11, float f12) {
        if (sMxPLer() < this.gmzPK || f10 < 1.0f) {
            this.i2VlO.postScale(f10, f10, f11, f12);
            rjljd6i();
        }
    }

    public void egsKh(float f10) {
        q1ORKN(f10, this.vo5p9AUA, this.gmzPK);
        this.njNibPNp = f10;
    }

    @Override // p264ij.N1vNRFSd
    public final void eszJ2B0a(float f10, float f11, float f12, float f13) {
        ImageView imageViewRJCQt16 = rJCQt16();
        LNd998w lNd998w = new LNd998w(imageViewRJCQt16.getContext());
        this.lw3QOa = lNd998w;
        lNd998w.aXYSYCVY(rtsRj(imageViewRJCQt16), jAM6dcNA(imageViewRJCQt16), (int) f12, (int) f13);
        imageViewRJCQt16.post(this.lw3QOa);
    }

    public void fIz14cTt(float f10, float f11, float f12, boolean z10) {
        ImageView imageViewRJCQt16 = rJCQt16();
        if (imageViewRJCQt16 != null) {
            if (f10 < this.njNibPNp || f10 > this.gmzPK) {
                return;
            }
            if (z10) {
                imageViewRJCQt16.post(new RFQ3AA8(sMxPLer(), f10, f11, f12));
            } else {
                this.i2VlO.setScale(f10, f10, f11, f12);
                rjljd6i();
            }
        }
    }

    public void fk0tr(float f10) {
        q1ORKN(this.njNibPNp, this.vo5p9AUA, f10);
        this.gmzPK = f10;
    }

    public final void hOK23P5() {
        ImageView imageViewRJCQt16 = rJCQt16();
        if (imageViewRJCQt16 != null) {
            if (!this.kEFka3) {
                nyeBEo();
            } else {
                gA0EO(imageViewRJCQt16);
                yiLiUsMh(imageViewRJCQt16.getDrawable());
            }
        }
    }

    public final int jAM6dcNA(ImageView imageView) {
        if (imageView == null) {
            return 0;
        }
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    public final void jdF33N(Matrix matrix) {
        ImageView imageViewRJCQt16 = rJCQt16();
        if (imageViewRJCQt16 != null) {
            zPJpxWz();
            imageViewRJCQt16.setImageMatrix(matrix);
        }
    }

    public final void m7KrVcu(ImageView.ScaleType scaleType) {
        if (!eTQUrp(scaleType) || scaleType == this.nhkrxQ) {
            return;
        }
        this.nhkrxQ = scaleType;
        hOK23P5();
    }

    public Matrix mTWLV() {
        this.dNE3s.set(this.pz7TsV);
        this.dNE3s.postConcat(this.i2VlO);
        return this.dNE3s;
    }

    public float n84TFkA9() {
        return this.vo5p9AUA;
    }

    public final void nyeBEo() {
        this.i2VlO.reset();
        jdF33N(mTWLV());
        qLLw0g();
    }

    public final void oZ7qYn() {
        LNd998w lNd998w = this.lw3QOa;
        if (lNd998w != null) {
            lNd998w.eszJ2B0a();
            this.lw3QOa = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025 A[Catch: ArrayIndexOutOfBoundsException -> 0x002a, TRY_LEAVE, TryCatch #0 {ArrayIndexOutOfBoundsException -> 0x002a, blocks: (B:3:0x0001, B:5:0x0013, B:8:0x001b, B:10:0x0021, B:11:0x0025), top: B:15:0x0001 }] */
    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        try {
            float fSMxPLer = sMxPLer();
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            float f10 = this.vo5p9AUA;
            if (fSMxPLer < f10) {
                fIz14cTt(f10, x10, y10, true);
            } else if (fSMxPLer >= f10) {
                float f11 = this.gmzPK;
                if (fSMxPLer < f11) {
                    fIz14cTt(f11, x10, y10, true);
                } else {
                    fIz14cTt(this.njNibPNp, x10, y10, true);
                }
            } else {
                fIz14cTt(this.njNibPNp, x10, y10, true);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ImageView imageViewRJCQt16 = rJCQt16();
        if (imageViewRJCQt16 == null || !this.kEFka3) {
            return;
        }
        int top = imageViewRJCQt16.getTop();
        int right = imageViewRJCQt16.getRight();
        int bottom = imageViewRJCQt16.getBottom();
        int left = imageViewRJCQt16.getLeft();
        if (top == this.xnFvJEz && bottom == this.sRtu3PUY && left == this.ytgMq && right == this.cOkM2) {
            return;
        }
        yiLiUsMh(imageViewRJCQt16.getDrawable());
        this.xnFvJEz = top;
        this.cOkM2 = right;
        this.sRtu3PUY = bottom;
        this.ytgMq = left;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        rJCQt16();
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        GestureDetector gestureDetector;
        p264ij.LNd998w lNd998w;
        RectF rectFUYRSwDm;
        if (!this.kEFka3 || !mK94T((ImageView) view)) {
            return false;
        }
        ViewParent parent = view.getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if ((action == 1 || action == 3) && sMxPLer() < this.njNibPNp && (rectFUYRSwDm = uYRSwDm()) != null) {
                this = this;
                view.post(this.new RFQ3AA8(sMxPLer(), this.njNibPNp, rectFUYRSwDm.centerX(), rectFUYRSwDm.centerY()));
                z10 = true;
            }
            gestureDetector = this.fdmP9GD;
            if (gestureDetector != null && gestureDetector.onTouchEvent(motionEvent)) {
                z10 = true;
            }
            if (!z10 && parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            lNd998w = this.vskcqLTQ;
            if (lNd998w == null && lNd998w.aXYSYCVY(motionEvent)) {
                return true;
            }
            return z10;
        }
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        oZ7qYn();
        z10 = false;
        gestureDetector = this.fdmP9GD;
        if (gestureDetector != null) {
            z10 = true;
        }
        if (!z10) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        lNd998w = this.vskcqLTQ;
        if (lNd998w == null) {
        }
        return z10;
    }

    public float oyaOvpOs() {
        return this.gmzPK;
    }

    public final boolean qLLw0g() {
        RectF rectFYxejkub;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        ImageView imageViewRJCQt16 = rJCQt16();
        if (imageViewRJCQt16 == null || (rectFYxejkub = yxejkub(mTWLV())) == null) {
            return false;
        }
        float fHeight = rectFYxejkub.height();
        float fWidth = rectFYxejkub.width();
        float fJAM6dcNA = jAM6dcNA(imageViewRJCQt16);
        float f16 = 0.0f;
        if (fHeight <= fJAM6dcNA) {
            int i10 = AAnYcst.eszJ2B0a[this.nhkrxQ.ordinal()];
            if (i10 != 2) {
                if (i10 != 3) {
                    fJAM6dcNA = (fJAM6dcNA - fHeight) / 2.0f;
                    f11 = rectFYxejkub.top;
                } else {
                    fJAM6dcNA -= fHeight;
                    f11 = rectFYxejkub.top;
                }
            } else {
                f10 = rectFYxejkub.top;
                f12 = -f10;
            }
        } else {
            f10 = rectFYxejkub.top;
            if (f10 > 0.0f) {
                f12 = -f10;
            } else {
                f11 = rectFYxejkub.bottom;
                f12 = f11 < fJAM6dcNA ? fJAM6dcNA - f11 : 0.0f;
            }
        }
        float fRtsRj = rtsRj(imageViewRJCQt16);
        if (fWidth <= fRtsRj) {
            int i11 = AAnYcst.eszJ2B0a[this.nhkrxQ.ordinal()];
            if (i11 != 2) {
                if (i11 != 3) {
                    f14 = (fRtsRj - fWidth) / 2.0f;
                    f15 = rectFYxejkub.left;
                } else {
                    f14 = fRtsRj - fWidth;
                    f15 = rectFYxejkub.left;
                }
                f13 = f14 - f15;
            } else {
                f13 = -rectFYxejkub.left;
            }
            f16 = f13;
            this.qLTwSRg = 2;
        } else {
            float f17 = rectFYxejkub.left;
            if (f17 > 0.0f) {
                this.qLTwSRg = 0;
                f16 = -f17;
            } else {
                float f18 = rectFYxejkub.right;
                if (f18 < fRtsRj) {
                    f16 = fRtsRj - f18;
                    this.qLTwSRg = 1;
                } else {
                    this.qLTwSRg = -1;
                }
            }
        }
        this.i2VlO.postTranslate(f16, f12);
        return true;
    }

    public final ImageView rJCQt16() {
        WeakReference weakReference = this.xINpNt2d;
        ImageView imageView = weakReference != null ? (ImageView) weakReference.get() : null;
        if (imageView == null) {
            uTIfLNK0();
        }
        return imageView;
    }

    public final void rjljd6i() {
        if (qLLw0g()) {
            jdF33N(mTWLV());
        }
    }

    public final void rrOpSI(boolean z10) {
        this.kEFka3 = z10;
        hOK23P5();
    }

    public final int rtsRj(ImageView imageView) {
        if (imageView == null) {
            return 0;
        }
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    public final float sMxPLer() {
        return (float) Math.sqrt(((float) Math.pow(eImdmIyv(this.i2VlO, 0), 2.0d)) + ((float) Math.pow(eImdmIyv(this.i2VlO, 3), 2.0d)));
    }

    public void sVizei(float f10, boolean z10) {
        ImageView imageViewRJCQt16 = rJCQt16();
        if (imageViewRJCQt16 != null) {
            fIz14cTt(f10, imageViewRJCQt16.getRight() / 2, imageViewRJCQt16.getBottom() / 2, z10);
        }
    }

    public final void uTIfLNK0() {
        WeakReference weakReference = this.xINpNt2d;
        if (weakReference == null) {
            return;
        }
        ImageView imageView = (ImageView) weakReference.get();
        if (imageView != null) {
            ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                viewTreeObserver.removeGlobalOnLayoutListener(this);
            }
            imageView.setOnTouchListener(null);
            oZ7qYn();
        }
        GestureDetector gestureDetector = this.fdmP9GD;
        if (gestureDetector != null) {
            gestureDetector.setOnDoubleTapListener(null);
        }
        this.xINpNt2d = null;
    }

    public final RectF uYRSwDm() {
        qLLw0g();
        return yxejkub(mTWLV());
    }

    public void wtGiK9b(boolean z10) {
        this.zYD7SXW6 = z10;
    }

    public void ydGaB1bU(float f10) {
        float f11 = f10 % 360.0f;
        this.i2VlO.postRotate(this.gzG2nSGx - f11);
        this.gzG2nSGx = f11;
        rjljd6i();
    }

    public final void yiLiUsMh(Drawable drawable) {
        ImageView imageViewRJCQt16 = rJCQt16();
        if (imageViewRJCQt16 == null || drawable == null) {
            return;
        }
        float fRtsRj = rtsRj(imageViewRJCQt16);
        float fJAM6dcNA = jAM6dcNA(imageViewRJCQt16);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.pz7TsV.reset();
        float f10 = intrinsicWidth;
        float f11 = fRtsRj / f10;
        float f12 = intrinsicHeight;
        float f13 = fJAM6dcNA / f12;
        ImageView.ScaleType scaleType = this.nhkrxQ;
        if (scaleType == ImageView.ScaleType.CENTER) {
            this.pz7TsV.postTranslate((fRtsRj - f10) / 2.0f, (fJAM6dcNA - f12) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            float fMax = Math.max(f11, f13);
            this.pz7TsV.postScale(fMax, fMax);
            this.pz7TsV.postTranslate((fRtsRj - (f10 * fMax)) / 2.0f, (fJAM6dcNA - (f12 * fMax)) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            float fMin = Math.min(1.0f, Math.min(f11, f13));
            this.pz7TsV.postScale(fMin, fMin);
            this.pz7TsV.postTranslate((fRtsRj - (f10 * fMin)) / 2.0f, (fJAM6dcNA - (f12 * fMin)) / 2.0f);
        } else {
            RectF rectF = new RectF(0.0f, 0.0f, f10, f12);
            RectF rectF2 = new RectF(0.0f, 0.0f, fRtsRj, fJAM6dcNA);
            int i10 = AAnYcst.eszJ2B0a[this.nhkrxQ.ordinal()];
            if (i10 == 2) {
                this.pz7TsV.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
            } else if (i10 == 3) {
                this.pz7TsV.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
            } else if (i10 == 4) {
                this.pz7TsV.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            } else if (i10 == 5) {
                this.pz7TsV.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            }
        }
        nyeBEo();
    }

    public final RectF yxejkub(Matrix matrix) {
        Drawable drawable;
        ImageView imageViewRJCQt16 = rJCQt16();
        if (imageViewRJCQt16 == null || (drawable = imageViewRJCQt16.getDrawable()) == null) {
            return null;
        }
        this.zigsCJW.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.zigsCJW);
        return this.zigsCJW;
    }

    public void z3luKc(float f10) {
        q1ORKN(this.njNibPNp, f10, this.gmzPK);
        this.vo5p9AUA = f10;
    }

    public final void zPJpxWz() {
        ImageView imageViewRJCQt16 = rJCQt16();
        if (imageViewRJCQt16 != null && !(imageViewRJCQt16 instanceof PhotoView) && !ImageView.ScaleType.MATRIX.equals(imageViewRJCQt16.getScaleType())) {
            throw new IllegalStateException("The ImageView's ScaleType has been changed since attaching a PhotoViewAttacher");
        }
    }

    public final void d3penA(N1vNRFSd n1vNRFSd) {
    }

    public final void f4bPf(XbU7b xbU7b) {
    }

    public void myMyVU(p264ij.XbU7b xbU7b) {
    }

    public final void sgXstV(W7Cnq5 w7Cnq5) {
    }
}
