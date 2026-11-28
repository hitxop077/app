package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.B7egvu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR implements View.OnTouchListener {
    public static final int lw3QOa = ViewConfiguration.getTapTimeout();
    public boolean bBHqyf;
    public boolean cOkM2;
    public boolean ca3iT;
    public final View gmzPK;
    public int pz7TsV;
    public boolean sRtu3PUY;
    public int vskcqLTQ;
    public boolean xnFvJEz;
    public boolean ytgMq;
    public Runnable zYD7SXW6;
    public final C0583MY3jR njNibPNp = new C0583MY3jR();
    public final Interpolator vo5p9AUA = new AccelerateInterpolator();
    public float[] xINpNt2d = {0.0f, 0.0f};
    public float[] fdmP9GD = {Float.MAX_VALUE, Float.MAX_VALUE};
    public float[] dNE3s = {0.0f, 0.0f};
    public float[] i2VlO = {0.0f, 0.0f};
    public float[] zigsCJW = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public AAnYcst() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MY3jR mY3jR = MY3jR.this;
            if (mY3jR.cOkM2) {
                if (mY3jR.bBHqyf) {
                    mY3jR.bBHqyf = false;
                    mY3jR.njNibPNp.uTIfLNK0();
                }
                C0583MY3jR c0583MY3jR = MY3jR.this.njNibPNp;
                if (c0583MY3jR.oZ7qYn() || !MY3jR.this.n84TFkA9()) {
                    MY3jR.this.cOkM2 = false;
                    return;
                }
                MY3jR mY3jR2 = MY3jR.this;
                if (mY3jR2.xnFvJEz) {
                    mY3jR2.xnFvJEz = false;
                    mY3jR2.eLbhX59K();
                }
                c0583MY3jR.eszJ2B0a();
                MY3jR.this.zPJpxWz(c0583MY3jR.aXYSYCVY(), c0583MY3jR.eLbhX59K());
                B7egvu.oFBLnx7(MY3jR.this.gmzPK, this);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0583MY3jR {
        public int aXYSYCVY;
        public float eLbhX59K;
        public int eszJ2B0a;
        public int qLLw0g;
        public float zDWsfFRp;
        public float zPJpxWz;
        public long ivfTYNl = Long.MIN_VALUE;
        public long rjljd6i = -1;
        public long osx7Pl0E = 0;
        public int dUI84 = 0;
        public int oZ7qYn = 0;

        public int aXYSYCVY() {
            return this.dUI84;
        }

        public final float dUI84(float f10) {
            return ((-4.0f) * f10 * f10) + (f10 * 4.0f);
        }

        public int eLbhX59K() {
            return this.oZ7qYn;
        }

        public void eszJ2B0a() {
            if (this.osx7Pl0E == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fDUI84 = dUI84(ivfTYNl(jCurrentAnimationTimeMillis));
            long j10 = jCurrentAnimationTimeMillis - this.osx7Pl0E;
            this.osx7Pl0E = jCurrentAnimationTimeMillis;
            float f10 = j10 * fDUI84;
            this.dUI84 = (int) (this.eLbhX59K * f10);
            this.oZ7qYn = (int) (f10 * this.zDWsfFRp);
        }

        public final float ivfTYNl(long j10) {
            long j11 = this.ivfTYNl;
            if (j10 < j11) {
                return 0.0f;
            }
            long j12 = this.rjljd6i;
            if (j12 < 0 || j10 < j12) {
                return MY3jR.ivfTYNl((j10 - j11) / this.eszJ2B0a, 0.0f, 1.0f) * 0.5f;
            }
            float f10 = this.zPJpxWz;
            return (1.0f - f10) + (f10 * MY3jR.ivfTYNl((j10 - j12) / this.qLLw0g, 0.0f, 1.0f));
        }

        public boolean oZ7qYn() {
            return this.rjljd6i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.rjljd6i + ((long) this.qLLw0g);
        }

        public int osx7Pl0E() {
            float f10 = this.zDWsfFRp;
            return (int) (f10 / Math.abs(f10));
        }

        public void q1ORKN(float f10, float f11) {
            this.eLbhX59K = f10;
            this.zDWsfFRp = f11;
        }

        public void qLLw0g(int i10) {
            this.eszJ2B0a = i10;
        }

        public void rjljd6i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.qLLw0g = MY3jR.osx7Pl0E((int) (jCurrentAnimationTimeMillis - this.ivfTYNl), 0, this.aXYSYCVY);
            this.zPJpxWz = ivfTYNl(jCurrentAnimationTimeMillis);
            this.rjljd6i = jCurrentAnimationTimeMillis;
        }

        public void uTIfLNK0() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.ivfTYNl = jCurrentAnimationTimeMillis;
            this.rjljd6i = -1L;
            this.osx7Pl0E = jCurrentAnimationTimeMillis;
            this.zPJpxWz = 0.5f;
            this.dUI84 = 0;
            this.oZ7qYn = 0;
        }

        public int zDWsfFRp() {
            float f10 = this.eLbhX59K;
            return (int) (f10 / Math.abs(f10));
        }

        public void zPJpxWz(int i10) {
            this.aXYSYCVY = i10;
        }
    }

    public MY3jR(View view) {
        this.gmzPK = view;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = (int) ((1575.0f * f10) + 0.5f);
        yxejkub(f11, f11);
        float f12 = (int) ((f10 * 315.0f) + 0.5f);
        mTWLV(f12, f12);
        q1ORKN(1);
        uYRSwDm(Float.MAX_VALUE, Float.MAX_VALUE);
        rtsRj(0.2f, 0.2f);
        oyaOvpOs(1.0f, 1.0f);
        qLLw0g(lw3QOa);
        jAM6dcNA(500);
        rJCQt16(500);
    }

    public static float ivfTYNl(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        return f10 < f11 ? f11 : f10;
    }

    public static int osx7Pl0E(int i10, int i11, int i12) {
        if (i10 > i12) {
            return i12;
        }
        return i10 < i11 ? i11 : i10;
    }

    public abstract boolean aXYSYCVY(int i10);

    public final void bsO5Vo() {
        int i10;
        if (this.zYD7SXW6 == null) {
            this.zYD7SXW6 = new AAnYcst();
        }
        this.cOkM2 = true;
        this.bBHqyf = true;
        if (this.ca3iT || (i10 = this.pz7TsV) <= 0) {
            this.zYD7SXW6.run();
        } else {
            B7egvu.gbFHS2(this.gmzPK, this.zYD7SXW6, i10);
        }
        this.ca3iT = true;
    }

    public final float dUI84(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        int i10 = this.vskcqLTQ;
        if (i10 == 0 || i10 == 1) {
            if (f10 < f11) {
                if (f10 >= 0.0f) {
                    return 1.0f - (f10 / f11);
                }
                if (this.cOkM2 && i10 == 1) {
                    return 1.0f;
                }
            }
        } else if (i10 == 2 && f10 < 0.0f) {
            return f10 / (-f11);
        }
        return 0.0f;
    }

    public void eLbhX59K() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.gmzPK.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public abstract boolean eszJ2B0a(int i10);

    public MY3jR jAM6dcNA(int i10) {
        this.njNibPNp.qLLw0g(i10);
        return this;
    }

    public MY3jR mTWLV(float f10, float f11) {
        float[] fArr = this.i2VlO;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    public boolean n84TFkA9() {
        C0583MY3jR c0583MY3jR = this.njNibPNp;
        int iOsx7Pl0E = c0583MY3jR.osx7Pl0E();
        int iZDWsfFRp = c0583MY3jR.zDWsfFRp();
        if (iOsx7Pl0E == 0 || !aXYSYCVY(iOsx7Pl0E)) {
            return iZDWsfFRp != 0 && eszJ2B0a(iZDWsfFRp);
        }
        return true;
    }

    public final float oZ7qYn(float f10, float f11, float f12, float f13) {
        float interpolation;
        float fIvfTYNl = ivfTYNl(f10 * f11, 0.0f, f12);
        float fDUI84 = dUI84(f11 - f13, fIvfTYNl) - dUI84(f13, fIvfTYNl);
        if (fDUI84 < 0.0f) {
            interpolation = -this.vo5p9AUA.getInterpolation(-fDUI84);
        } else {
            if (fDUI84 <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.vo5p9AUA.getInterpolation(fDUI84);
        }
        return ivfTYNl(interpolation, -1.0f, 1.0f);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.sRtu3PUY) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                rjljd6i();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    rjljd6i();
                }
            }
            return !this.ytgMq && this.cOkM2;
        }
        this.xnFvJEz = true;
        this.ca3iT = false;
        this.njNibPNp.q1ORKN(zDWsfFRp(0, motionEvent.getX(), view.getWidth(), this.gmzPK.getWidth()), zDWsfFRp(1, motionEvent.getY(), view.getHeight(), this.gmzPK.getHeight()));
        if (!this.cOkM2 && n84TFkA9()) {
            bsO5Vo();
        }
        if (this.ytgMq) {
        }
    }

    public MY3jR oyaOvpOs(float f10, float f11) {
        float[] fArr = this.dNE3s;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    public MY3jR q1ORKN(int i10) {
        this.vskcqLTQ = i10;
        return this;
    }

    public MY3jR qLLw0g(int i10) {
        this.pz7TsV = i10;
        return this;
    }

    public MY3jR rJCQt16(int i10) {
        this.njNibPNp.zPJpxWz(i10);
        return this;
    }

    public final void rjljd6i() {
        if (this.bBHqyf) {
            this.cOkM2 = false;
        } else {
            this.njNibPNp.rjljd6i();
        }
    }

    public MY3jR rtsRj(float f10, float f11) {
        float[] fArr = this.xINpNt2d;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public MY3jR uTIfLNK0(boolean z10) {
        if (this.sRtu3PUY && !z10) {
            rjljd6i();
        }
        this.sRtu3PUY = z10;
        return this;
    }

    public MY3jR uYRSwDm(float f10, float f11) {
        float[] fArr = this.fdmP9GD;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public MY3jR yxejkub(float f10, float f11) {
        float[] fArr = this.zigsCJW;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    public final float zDWsfFRp(int i10, float f10, float f11, float f12) {
        float fOZ7qYn = oZ7qYn(this.xINpNt2d[i10], f11, this.fdmP9GD[i10], f10);
        if (fOZ7qYn == 0.0f) {
            return 0.0f;
        }
        float f13 = this.dNE3s[i10];
        float f14 = this.i2VlO[i10];
        float f15 = this.zigsCJW[i10];
        float f16 = f13 * f12;
        return fOZ7qYn > 0.0f ? ivfTYNl(fOZ7qYn * f16, f14, f15) : -ivfTYNl((-fOZ7qYn) * f16, f14, f15);
    }

    public abstract void zPJpxWz(int i10, int i11);
}
