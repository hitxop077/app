package L1;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class N1vNRFSd implements M1.AAnYcst, Animation.AnimationListener {
    public Canvas gmzPK;
    public final WeakReference xINpNt2d;
    public Bitmap zYD7SXW6;
    public WeakReference njNibPNp = new WeakReference(null);
    public XbU7b vo5p9AUA = XbU7b.UNATTACHED;
    public Paint fdmP9GD = new Paint();
    public Interpolator vskcqLTQ = new LinearInterpolator();
    public long pz7TsV = 1000;
    public final N1.AAnYcst dNE3s = new N1.AAnYcst();
    public final ArrayList i2VlO = new ArrayList();
    public final M1.MY3jR zigsCJW = new M1.MY3jR();
    public Long ca3iT = 0L;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public final /* synthetic */ View njNibPNp;

        public AAnYcst(View view) {
            this.njNibPNp = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            N1vNRFSd.this.mTWLV(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class LNd998w {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[XbU7b.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[XbU7b.UNATTACHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[XbU7b.CLEARED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[XbU7b.PREPARING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ View njNibPNp;
        public final /* synthetic */ View vo5p9AUA;

        public MY3jR(View view, View view2) {
            this.njNibPNp = view;
            this.vo5p9AUA = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            N1vNRFSd.this.rtsRj(this.njNibPNp, this.vo5p9AUA);
            N1vNRFSd.this.uTIfLNK0(this.njNibPNp);
        }
    }

    /* JADX INFO: renamed from: L1.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0110N1vNRFSd {
        void zDWsfFRp(int i10, int i11);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ Runnable njNibPNp;
        public final /* synthetic */ View vo5p9AUA;

        public RFQ3AA8(Runnable runnable, View view) {
            this.njNibPNp = runnable;
            this.vo5p9AUA = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            Runnable runnable = this.njNibPNp;
            if (runnable != null) {
                runnable.run();
            }
            N1vNRFSd.this.oyaOvpOs(this.vo5p9AUA, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum XbU7b {
        UNATTACHED,
        PREPARING,
        SCRATCHABLE,
        CLEARING,
        CLEARED
    }

    public N1vNRFSd(InterfaceC0110N1vNRFSd interfaceC0110N1vNRFSd) {
        this.xINpNt2d = new WeakReference(interfaceC0110N1vNRFSd);
    }

    public final void aXYSYCVY(View view, Runnable runnable) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new RFQ3AA8(runnable, view));
        view.requestLayout();
    }

    public N1vNRFSd bsO5Vo(Interpolator interpolator) {
        this.vskcqLTQ = interpolator;
        return this;
    }

    public void dUI84(View view, long j10) {
        Long lValueOf = Long.valueOf(j10);
        this.ca3iT = lValueOf;
        view.setTag(L1.RFQ3AA8.scratch__clear_animation_tag, lValueOf);
    }

    public void eLbhX59K() {
        synchronized (this.zigsCJW) {
            try {
                if (this.i2VlO.isEmpty()) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.i2VlO);
                this.i2VlO.clear();
                ivfTYNl(arrayList);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // M1.AAnYcst
    public void ivfTYNl(Collection collection) {
        XbU7b xbU7b;
        Bitmap bitmap;
        Canvas canvas;
        synchronized (this.zigsCJW) {
            xbU7b = this.vo5p9AUA;
            bitmap = this.zYD7SXW6;
            canvas = this.gmzPK;
        }
        int i10 = LNd998w.eszJ2B0a[xbU7b.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return;
        }
        if (i10 != 3) {
            this.zigsCJW.ivfTYNl(collection);
            this.zigsCJW.osx7Pl0E(canvas, this.fdmP9GD);
            bitmap.prepareToDraw();
        } else {
            synchronized (this.zigsCJW) {
                this.i2VlO.addAll(collection);
            }
        }
    }

    public void jAM6dcNA(View view) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(this.pz7TsV);
        alphaAnimation.setInterpolator(this.vskcqLTQ);
        alphaAnimation.setFillAfter(true);
        alphaAnimation.setAnimationListener(this);
        view.startAnimation(alphaAnimation);
    }

    public void mTWLV(View view) {
        synchronized (this.zigsCJW) {
            try {
                this.zYD7SXW6 = rjljd6i(view);
                this.gmzPK = new Canvas(this.zYD7SXW6);
                view.setBackgroundColor(0);
                this.dNE3s.aXYSYCVY(view);
                InterfaceC0110N1vNRFSd interfaceC0110N1vNRFSd = (InterfaceC0110N1vNRFSd) this.xINpNt2d.get();
                if (interfaceC0110N1vNRFSd != null) {
                    interfaceC0110N1vNRFSd.zDWsfFRp(this.zYD7SXW6.getWidth(), this.zYD7SXW6.getHeight());
                }
                this.vo5p9AUA = XbU7b.SCRATCHABLE;
                eLbhX59K();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public N1vNRFSd n84TFkA9(long j10) {
        this.pz7TsV = j10;
        return this;
    }

    public void oZ7qYn(boolean z10) {
        synchronized (this.zigsCJW) {
            try {
                if (z10) {
                    rJCQt16();
                } else {
                    yxejkub();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        View view = (View) this.njNibPNp.get();
        if (view != null && this.ca3iT.equals(view.getTag(L1.RFQ3AA8.scratch__clear_animation_tag))) {
            synchronized (this.zigsCJW) {
                try {
                    if (this.vo5p9AUA != XbU7b.CLEARING) {
                        return;
                    }
                    yxejkub();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public N1vNRFSd osx7Pl0E(L1.XbU7b xbU7b, View view, View view2) {
        return zDWsfFRp(xbU7b.rtsRj(), view, view2);
    }

    public final void oyaOvpOs(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        view.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    public void q1ORKN(Canvas canvas) {
        XbU7b xbU7b;
        Bitmap bitmap;
        int i10;
        synchronized (this.zigsCJW) {
            xbU7b = this.vo5p9AUA;
            bitmap = this.zYD7SXW6;
        }
        if (bitmap == null || (i10 = LNd998w.eszJ2B0a[xbU7b.ordinal()]) == 1 || i10 == 2 || i10 == 3) {
            return;
        }
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
    }

    public void qLLw0g() {
        synchronized (this.zigsCJW) {
            try {
                this.vo5p9AUA = XbU7b.UNATTACHED;
                Bitmap bitmap = this.zYD7SXW6;
                if (bitmap == null) {
                    return;
                }
                bitmap.recycle();
                this.zYD7SXW6 = null;
                this.gmzPK = null;
                this.i2VlO.clear();
                this.zigsCJW.aXYSYCVY();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void rJCQt16() {
        View view = (View) this.njNibPNp.get();
        if (view == null) {
            return;
        }
        this.vo5p9AUA = XbU7b.CLEARING;
        dUI84(view, System.currentTimeMillis());
        jAM6dcNA(view);
    }

    public Bitmap rjljd6i(View view) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public void rtsRj(View view, View view2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = view2.getWidth();
        layoutParams.height = view2.getHeight();
        view.setLayoutParams(layoutParams);
    }

    public void uTIfLNK0(View view) {
        aXYSYCVY(view, new AAnYcst(view));
    }

    public void uYRSwDm(View view, View view2) {
        if (view2 == null) {
            uTIfLNK0(view);
        } else {
            aXYSYCVY(view2, new MY3jR(view, view2));
        }
    }

    public void yxejkub() {
        this.vo5p9AUA = XbU7b.CLEARED;
        View view = (View) this.njNibPNp.get();
        this.dNE3s.eszJ2B0a(view);
        this.dNE3s.eLbhX59K(view);
    }

    public N1vNRFSd zDWsfFRp(int i10, View view, View view2) {
        synchronized (this.zigsCJW) {
            this.njNibPNp = new WeakReference(view);
            this.vo5p9AUA = XbU7b.PREPARING;
            this.fdmP9GD = zPJpxWz(i10);
            this.ca3iT = Long.valueOf(System.currentTimeMillis());
            view.setTag(L1.RFQ3AA8.scratch__clear_animation_tag, 0L);
            view.clearAnimation();
            view.setVisibility(0);
            view.setWillNotDraw(false);
            this.dNE3s.eLbhX59K(view);
            view.invalidate();
            view.setLayerType(1, null);
            uYRSwDm(view, view2);
        }
        return this;
    }

    public Paint zPJpxWz(int i10) {
        Paint paintELbhX59K = M1.MY3jR.eLbhX59K(i10);
        paintELbhX59K.setAlpha(255);
        paintELbhX59K.setAntiAlias(true);
        paintELbhX59K.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        return paintELbhX59K;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
