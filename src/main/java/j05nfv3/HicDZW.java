package j05nfv3;

import android.view.Choreographer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class HicDZW extends RFQ3AA8 implements Choreographer.FrameCallback {
    public com.airbnb.lottie.HicDZW ca3iT;
    public float zYD7SXW6 = 1.0f;
    public boolean xINpNt2d = false;
    public long fdmP9GD = 0;
    public float vskcqLTQ = 0.0f;
    public float pz7TsV = 0.0f;
    public int dNE3s = 0;
    public float i2VlO = -2.1474836E9f;
    public float zigsCJW = 2.1474836E9f;
    public boolean bBHqyf = false;
    public boolean xnFvJEz = false;

    public void bsO5Vo() {
        this.bBHqyf = true;
        osx7Pl0E(oyaOvpOs());
        wtGiK9b((int) (oyaOvpOs() ? rJCQt16() : jAM6dcNA()));
        this.fdmP9GD = 0L;
        this.dNE3s = 0;
        sMxPLer();
    }

    public void c1pvtY() {
        eImdmIyv(true);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        eszJ2B0a();
        c1pvtY();
    }

    public void ceTXybVl(boolean z10) {
        this.xnFvJEz = z10;
    }

    public final void d3penA() {
        if (this.ca3iT == null) {
            return;
        }
        float f10 = this.pz7TsV;
        if (f10 < this.i2VlO || f10 > this.zigsCJW) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.i2VlO), Float.valueOf(this.zigsCJW), Float.valueOf(this.pz7TsV)));
        }
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j10) {
        sMxPLer();
        if (this.ca3iT == null || !isRunning()) {
            return;
        }
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("LottieValueAnimator#doFrame");
        }
        long j11 = this.fdmP9GD;
        float fMTWLV = (j11 != 0 ? j10 - j11 : 0L) / mTWLV();
        float f10 = this.vskcqLTQ;
        if (oyaOvpOs()) {
            fMTWLV = -fMTWLV;
        }
        float f11 = f10 + fMTWLV;
        boolean zZDWsfFRp = Lx1jI.zDWsfFRp(f11, jAM6dcNA(), rJCQt16());
        float f12 = this.vskcqLTQ;
        float fAXYSYCVY = Lx1jI.aXYSYCVY(f11, jAM6dcNA(), rJCQt16());
        this.vskcqLTQ = fAXYSYCVY;
        if (this.xnFvJEz) {
            fAXYSYCVY = (float) Math.floor(fAXYSYCVY);
        }
        this.pz7TsV = fAXYSYCVY;
        this.fdmP9GD = j10;
        if (!this.xnFvJEz || this.vskcqLTQ != f12) {
            oZ7qYn();
        }
        if (!zZDWsfFRp) {
            if (getRepeatCount() == -1 || this.dNE3s < getRepeatCount()) {
                zDWsfFRp();
                this.dNE3s++;
                if (getRepeatMode() == 2) {
                    this.xINpNt2d = !this.xINpNt2d;
                    eTQUrp();
                } else {
                    float fRJCQt16 = oyaOvpOs() ? rJCQt16() : jAM6dcNA();
                    this.vskcqLTQ = fRJCQt16;
                    this.pz7TsV = fRJCQt16;
                }
                this.fdmP9GD = j10;
            } else {
                float fJAM6dcNA = this.zYD7SXW6 < 0.0f ? jAM6dcNA() : rJCQt16();
                this.vskcqLTQ = fJAM6dcNA;
                this.pz7TsV = fJAM6dcNA;
                c1pvtY();
                aXYSYCVY(oyaOvpOs());
            }
        }
        d3penA();
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.eLbhX59K("LottieValueAnimator#doFrame");
        }
    }

    public void eImdmIyv(boolean z10) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z10) {
            this.bBHqyf = false;
        }
    }

    public void eTQUrp() {
        z3luKc(-rtsRj());
    }

    @Override // j05nfv3.RFQ3AA8
    public void eszJ2B0a() {
        super.eszJ2B0a();
        aXYSYCVY(oyaOvpOs());
    }

    public void fk0tr(int i10) {
        gA0EO(i10, (int) this.zigsCJW);
    }

    public void gA0EO(float f10, float f11) {
        if (f10 > f11) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f10), Float.valueOf(f11)));
        }
        com.airbnb.lottie.HicDZW hicDZW = this.ca3iT;
        float fMTWLV = hicDZW == null ? -3.4028235E38f : hicDZW.mTWLV();
        com.airbnb.lottie.HicDZW hicDZW2 = this.ca3iT;
        float fOsx7Pl0E = hicDZW2 == null ? Float.MAX_VALUE : hicDZW2.osx7Pl0E();
        float fAXYSYCVY = Lx1jI.aXYSYCVY(f10, fMTWLV, fOsx7Pl0E);
        float fAXYSYCVY2 = Lx1jI.aXYSYCVY(f11, fMTWLV, fOsx7Pl0E);
        if (fAXYSYCVY == this.i2VlO && fAXYSYCVY2 == this.zigsCJW) {
            return;
        }
        this.i2VlO = fAXYSYCVY;
        this.zigsCJW = fAXYSYCVY2;
        wtGiK9b((int) Lx1jI.aXYSYCVY(this.pz7TsV, fAXYSYCVY, fAXYSYCVY2));
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fJAM6dcNA;
        float fRJCQt16;
        float fJAM6dcNA2;
        if (this.ca3iT == null) {
            return 0.0f;
        }
        if (oyaOvpOs()) {
            fJAM6dcNA = rJCQt16() - this.pz7TsV;
            fRJCQt16 = rJCQt16();
            fJAM6dcNA2 = jAM6dcNA();
        } else {
            fJAM6dcNA = this.pz7TsV - jAM6dcNA();
            fRJCQt16 = rJCQt16();
            fJAM6dcNA2 = jAM6dcNA();
        }
        return fJAM6dcNA / (fRJCQt16 - fJAM6dcNA2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(uTIfLNK0());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        com.airbnb.lottie.HicDZW hicDZW = this.ca3iT;
        if (hicDZW == null) {
            return 0L;
        }
        return (long) hicDZW.zDWsfFRp();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.bBHqyf;
    }

    public float jAM6dcNA() {
        com.airbnb.lottie.HicDZW hicDZW = this.ca3iT;
        if (hicDZW == null) {
            return 0.0f;
        }
        float f10 = this.i2VlO;
        return f10 == -2.1474836E9f ? hicDZW.mTWLV() : f10;
    }

    public void jdF33N(float f10) {
        gA0EO(this.i2VlO, f10);
    }

    public void mK94T() {
        this.bBHqyf = true;
        sMxPLer();
        this.fdmP9GD = 0L;
        if (oyaOvpOs() && uYRSwDm() == jAM6dcNA()) {
            wtGiK9b(rJCQt16());
        } else if (!oyaOvpOs() && uYRSwDm() == rJCQt16()) {
            wtGiK9b(jAM6dcNA());
        }
        ivfTYNl();
    }

    public final float mTWLV() {
        com.airbnb.lottie.HicDZW hicDZW = this.ca3iT;
        if (hicDZW == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / hicDZW.rjljd6i()) / Math.abs(this.zYD7SXW6);
    }

    public void n84TFkA9() {
        c1pvtY();
        eLbhX59K();
    }

    public void nyeBEo(com.airbnb.lottie.HicDZW hicDZW) {
        boolean z10 = this.ca3iT == null;
        this.ca3iT = hicDZW;
        if (z10) {
            gA0EO(Math.max(this.i2VlO, hicDZW.mTWLV()), Math.min(this.zigsCJW, hicDZW.osx7Pl0E()));
        } else {
            gA0EO((int) hicDZW.mTWLV(), (int) hicDZW.osx7Pl0E());
        }
        float f10 = this.pz7TsV;
        this.pz7TsV = 0.0f;
        this.vskcqLTQ = 0.0f;
        wtGiK9b((int) f10);
        oZ7qYn();
    }

    public final boolean oyaOvpOs() {
        return rtsRj() < 0.0f;
    }

    public float rJCQt16() {
        com.airbnb.lottie.HicDZW hicDZW = this.ca3iT;
        if (hicDZW == null) {
            return 0.0f;
        }
        float f10 = this.zigsCJW;
        return f10 == 2.1474836E9f ? hicDZW.osx7Pl0E() : f10;
    }

    public void rjljd6i() {
        this.ca3iT = null;
        this.i2VlO = -2.1474836E9f;
        this.zigsCJW = 2.1474836E9f;
    }

    public float rtsRj() {
        return this.zYD7SXW6;
    }

    public void sMxPLer() {
        if (isRunning()) {
            eImdmIyv(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i10) {
        super.setRepeatMode(i10);
        if (i10 == 2 || !this.xINpNt2d) {
            return;
        }
        this.xINpNt2d = false;
        eTQUrp();
    }

    public float uTIfLNK0() {
        com.airbnb.lottie.HicDZW hicDZW = this.ca3iT;
        if (hicDZW == null) {
            return 0.0f;
        }
        return (this.pz7TsV - hicDZW.mTWLV()) / (this.ca3iT.osx7Pl0E() - this.ca3iT.mTWLV());
    }

    public float uYRSwDm() {
        return this.pz7TsV;
    }

    public void wtGiK9b(float f10) {
        if (this.vskcqLTQ == f10) {
            return;
        }
        float fAXYSYCVY = Lx1jI.aXYSYCVY(f10, jAM6dcNA(), rJCQt16());
        this.vskcqLTQ = fAXYSYCVY;
        if (this.xnFvJEz) {
            fAXYSYCVY = (float) Math.floor(fAXYSYCVY);
        }
        this.pz7TsV = fAXYSYCVY;
        this.fdmP9GD = 0L;
        oZ7qYn();
    }

    public void z3luKc(float f10) {
        this.zYD7SXW6 = f10;
    }

    public void zPJpxWz() {
        c1pvtY();
        aXYSYCVY(oyaOvpOs());
    }
}
