package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.core.view.B7egvu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Bv3FS extends RecyclerView.U080F implements RecyclerView.O5Z56VT6 {
    public static final int[] tEbMphw = {R.attr.state_pressed};
    public static final int[] vzUOf = new int[0];
    public float bBHqyf;
    public int cOkM2;
    public int ca3iT;
    public final int dNE3s;
    public final Runnable egwiL;
    public final int fdmP9GD;
    public final StateListDrawable gmzPK;
    public final RecyclerView.AXWzg4r hPPIn;
    public final int i2VlO;
    public int jac3rpKK;
    public final int njNibPNp;
    public final Drawable pz7TsV;
    public RecyclerView qLTwSRg;
    public float sRtu3PUY;
    public final ValueAnimator unpHX;
    public final int vo5p9AUA;
    public final StateListDrawable vskcqLTQ;
    public final int xINpNt2d;
    public int xnFvJEz;
    public final Drawable zYD7SXW6;
    public int zigsCJW;
    public int ytgMq = 0;
    public int lw3QOa = 0;
    public boolean kEFka3 = false;
    public boolean nhkrxQ = false;
    public int gzG2nSGx = 0;
    public int aunfN = 0;
    public final int[] lxTJQA = new int[2];
    public final int[] c7YX1WU9 = new int[2];

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends RecyclerView.AXWzg4r {
        public AAnYcst() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            Bv3FS.this.rtsRj(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements ValueAnimator.AnimatorUpdateListener {
        public LNd998w() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            Bv3FS.this.gmzPK.setAlpha(iFloatValue);
            Bv3FS.this.zYD7SXW6.setAlpha(iFloatValue);
            Bv3FS.this.uTIfLNK0();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Bv3FS.this.oZ7qYn(500);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends AnimatorListenerAdapter {
        public boolean eszJ2B0a = false;

        public RFQ3AA8() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.eszJ2B0a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.eszJ2B0a) {
                this.eszJ2B0a = false;
                return;
            }
            if (((Float) Bv3FS.this.unpHX.getAnimatedValue()).floatValue() == 0.0f) {
                Bv3FS bv3FS = Bv3FS.this;
                bv3FS.jac3rpKK = 0;
                bv3FS.mTWLV(0);
            } else {
                Bv3FS bv3FS2 = Bv3FS.this;
                bv3FS2.jac3rpKK = 2;
                bv3FS2.uTIfLNK0();
            }
        }
    }

    public Bv3FS(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.unpHX = valueAnimatorOfFloat;
        this.jac3rpKK = 0;
        this.egwiL = new MY3jR();
        this.hPPIn = new AAnYcst();
        this.gmzPK = stateListDrawable;
        this.zYD7SXW6 = drawable;
        this.vskcqLTQ = stateListDrawable2;
        this.pz7TsV = drawable2;
        this.xINpNt2d = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.fdmP9GD = Math.max(i10, drawable.getIntrinsicWidth());
        this.dNE3s = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.i2VlO = Math.max(i10, drawable2.getIntrinsicWidth());
        this.njNibPNp = i11;
        this.vo5p9AUA = i12;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new RFQ3AA8());
        valueAnimatorOfFloat.addUpdateListener(new LNd998w());
        eszJ2B0a(recyclerView);
    }

    public final void aXYSYCVY() {
        this.qLTwSRg.removeCallbacks(this.egwiL);
    }

    public final int[] dUI84() {
        int[] iArr = this.lxTJQA;
        int i10 = this.vo5p9AUA;
        iArr[0] = i10;
        iArr[1] = this.lw3QOa - i10;
        return iArr;
    }

    public final void eLbhX59K() {
        this.qLTwSRg.removeItemDecoration(this);
        this.qLTwSRg.removeOnItemTouchListener(this);
        this.qLTwSRg.removeOnScrollListener(this.hPPIn);
        aXYSYCVY();
    }

    public void eszJ2B0a(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.qLTwSRg;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            eLbhX59K();
        }
        this.qLTwSRg = recyclerView;
        if (recyclerView != null) {
            rJCQt16();
        }
    }

    public final void ivfTYNl(Canvas canvas) {
        int i10 = this.ytgMq;
        int i11 = this.xINpNt2d;
        int i12 = i10 - i11;
        int i13 = this.ca3iT;
        int i14 = this.zigsCJW;
        int i15 = i13 - (i14 / 2);
        this.gmzPK.setBounds(0, 0, i11, i14);
        this.zYD7SXW6.setBounds(0, 0, this.fdmP9GD, this.lw3QOa);
        if (!zPJpxWz()) {
            canvas.translate(i12, 0.0f);
            this.zYD7SXW6.draw(canvas);
            canvas.translate(0.0f, i15);
            this.gmzPK.draw(canvas);
            canvas.translate(-i12, -i15);
            return;
        }
        this.zYD7SXW6.draw(canvas);
        canvas.translate(this.xINpNt2d, i15);
        canvas.scale(-1.0f, 1.0f);
        this.gmzPK.draw(canvas);
        canvas.scale(-1.0f, 1.0f);
        canvas.translate(-this.xINpNt2d, -i15);
    }

    public void jAM6dcNA() {
        int i10 = this.jac3rpKK;
        if (i10 != 0) {
            if (i10 != 3) {
                return;
            } else {
                this.unpHX.cancel();
            }
        }
        this.jac3rpKK = 1;
        ValueAnimator valueAnimator = this.unpHX;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.unpHX.setDuration(500L);
        this.unpHX.setStartDelay(0L);
        this.unpHX.start();
    }

    public void mTWLV(int i10) {
        if (i10 == 2 && this.gzG2nSGx != 2) {
            this.gmzPK.setState(tEbMphw);
            aXYSYCVY();
        }
        if (i10 == 0) {
            uTIfLNK0();
        } else {
            jAM6dcNA();
        }
        if (this.gzG2nSGx == 2 && i10 != 2) {
            this.gmzPK.setState(vzUOf);
            uYRSwDm(1200);
        } else if (i10 == 1) {
            uYRSwDm(1500);
        }
        this.gzG2nSGx = i10;
    }

    public void oZ7qYn(int i10) {
        int i11 = this.jac3rpKK;
        if (i11 == 1) {
            this.unpHX.cancel();
        } else if (i11 != 2) {
            return;
        }
        this.jac3rpKK = 3;
        ValueAnimator valueAnimator = this.unpHX;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.unpHX.setDuration(i10);
        this.unpHX.start();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn) {
        if (this.ytgMq != this.qLTwSRg.getWidth() || this.lw3QOa != this.qLTwSRg.getHeight()) {
            this.ytgMq = this.qLTwSRg.getWidth();
            this.lw3QOa = this.qLTwSRg.getHeight();
            mTWLV(0);
        } else if (this.jac3rpKK != 0) {
            if (this.kEFka3) {
                ivfTYNl(canvas);
            }
            if (this.nhkrxQ) {
                zDWsfFRp(canvas);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i10 = this.gzG2nSGx;
        if (i10 != 1) {
            return i10 == 2;
        }
        boolean zQ1ORKN = q1ORKN(motionEvent.getX(), motionEvent.getY());
        boolean zQLLw0g = qLLw0g(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0 || (!zQ1ORKN && !zQLLw0g)) {
            return false;
        }
        if (zQLLw0g) {
            this.aunfN = 1;
            this.sRtu3PUY = (int) motionEvent.getX();
        } else if (zQ1ORKN) {
            this.aunfN = 2;
            this.bBHqyf = (int) motionEvent.getY();
        }
        mTWLV(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.gzG2nSGx == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zQ1ORKN = q1ORKN(motionEvent.getX(), motionEvent.getY());
            boolean zQLLw0g = qLLw0g(motionEvent.getX(), motionEvent.getY());
            if (zQ1ORKN || zQLLw0g) {
                if (zQLLw0g) {
                    this.aunfN = 1;
                    this.sRtu3PUY = (int) motionEvent.getX();
                } else if (zQ1ORKN) {
                    this.aunfN = 2;
                    this.bBHqyf = (int) motionEvent.getY();
                }
                mTWLV(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.gzG2nSGx == 2) {
            this.bBHqyf = 0.0f;
            this.sRtu3PUY = 0.0f;
            mTWLV(1);
            this.aunfN = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.gzG2nSGx == 2) {
            jAM6dcNA();
            if (this.aunfN == 1) {
                rjljd6i(motionEvent.getX());
            }
            if (this.aunfN == 2) {
                oyaOvpOs(motionEvent.getY());
            }
        }
    }

    public final int[] osx7Pl0E() {
        int[] iArr = this.c7YX1WU9;
        int i10 = this.vo5p9AUA;
        iArr[0] = i10;
        iArr[1] = this.ytgMq - i10;
        return iArr;
    }

    public final void oyaOvpOs(float f10) {
        int[] iArrDUI84 = dUI84();
        float fMax = Math.max(iArrDUI84[0], Math.min(iArrDUI84[1], f10));
        if (Math.abs(this.ca3iT - fMax) < 2.0f) {
            return;
        }
        int iYxejkub = yxejkub(this.bBHqyf, fMax, iArrDUI84, this.qLTwSRg.computeVerticalScrollRange(), this.qLTwSRg.computeVerticalScrollOffset(), this.lw3QOa);
        if (iYxejkub != 0) {
            this.qLTwSRg.scrollBy(0, iYxejkub);
        }
        this.bBHqyf = fMax;
    }

    public boolean q1ORKN(float f10, float f11) {
        if (zPJpxWz()) {
            if (f10 > this.xINpNt2d) {
                return false;
            }
        } else if (f10 < this.ytgMq - this.xINpNt2d) {
            return false;
        }
        int i10 = this.ca3iT;
        int i11 = this.zigsCJW;
        return f11 >= ((float) (i10 - (i11 / 2))) && f11 <= ((float) (i10 + (i11 / 2)));
    }

    public boolean qLLw0g(float f10, float f11) {
        if (f11 < this.lw3QOa - this.dNE3s) {
            return false;
        }
        int i10 = this.cOkM2;
        int i11 = this.xnFvJEz;
        return f10 >= ((float) (i10 - (i11 / 2))) && f10 <= ((float) (i10 + (i11 / 2)));
    }

    public final void rJCQt16() {
        this.qLTwSRg.addItemDecoration(this);
        this.qLTwSRg.addOnItemTouchListener(this);
        this.qLTwSRg.addOnScrollListener(this.hPPIn);
    }

    public final void rjljd6i(float f10) {
        int[] iArrOsx7Pl0E = osx7Pl0E();
        float fMax = Math.max(iArrOsx7Pl0E[0], Math.min(iArrOsx7Pl0E[1], f10));
        if (Math.abs(this.cOkM2 - fMax) < 2.0f) {
            return;
        }
        int iYxejkub = yxejkub(this.sRtu3PUY, fMax, iArrOsx7Pl0E, this.qLTwSRg.computeHorizontalScrollRange(), this.qLTwSRg.computeHorizontalScrollOffset(), this.ytgMq);
        if (iYxejkub != 0) {
            this.qLTwSRg.scrollBy(iYxejkub, 0);
        }
        this.sRtu3PUY = fMax;
    }

    public void rtsRj(int i10, int i11) {
        int iComputeVerticalScrollRange = this.qLTwSRg.computeVerticalScrollRange();
        int i12 = this.lw3QOa;
        this.kEFka3 = iComputeVerticalScrollRange - i12 > 0 && i12 >= this.njNibPNp;
        int iComputeHorizontalScrollRange = this.qLTwSRg.computeHorizontalScrollRange();
        int i13 = this.ytgMq;
        boolean z10 = iComputeHorizontalScrollRange - i13 > 0 && i13 >= this.njNibPNp;
        this.nhkrxQ = z10;
        boolean z11 = this.kEFka3;
        if (!z11 && !z10) {
            if (this.gzG2nSGx != 0) {
                mTWLV(0);
                return;
            }
            return;
        }
        if (z11) {
            float f10 = i12;
            this.ca3iT = (int) ((f10 * (i11 + (f10 / 2.0f))) / iComputeVerticalScrollRange);
            this.zigsCJW = Math.min(i12, (i12 * i12) / iComputeVerticalScrollRange);
        }
        if (this.nhkrxQ) {
            float f11 = i13;
            this.cOkM2 = (int) ((f11 * (i10 + (f11 / 2.0f))) / iComputeHorizontalScrollRange);
            this.xnFvJEz = Math.min(i13, (i13 * i13) / iComputeHorizontalScrollRange);
        }
        int i14 = this.gzG2nSGx;
        if (i14 == 0 || i14 == 1) {
            mTWLV(1);
        }
    }

    public void uTIfLNK0() {
        this.qLTwSRg.invalidate();
    }

    public final void uYRSwDm(int i10) {
        aXYSYCVY();
        this.qLTwSRg.postDelayed(this.egwiL, i10);
    }

    public final int yxejkub(float f10, float f11, int[] iArr, int i10, int i11, int i12) {
        int i13 = iArr[1] - iArr[0];
        if (i13 == 0) {
            return 0;
        }
        int i14 = i10 - i12;
        int i15 = (int) (((f11 - f10) / i13) * i14);
        int i16 = i11 + i15;
        if (i16 >= i14 || i16 < 0) {
            return 0;
        }
        return i15;
    }

    public final void zDWsfFRp(Canvas canvas) {
        int i10 = this.lw3QOa;
        int i11 = this.dNE3s;
        int i12 = i10 - i11;
        int i13 = this.cOkM2;
        int i14 = this.xnFvJEz;
        int i15 = i13 - (i14 / 2);
        this.vskcqLTQ.setBounds(0, 0, i14, i11);
        this.pz7TsV.setBounds(0, 0, this.ytgMq, this.i2VlO);
        canvas.translate(0.0f, i12);
        this.pz7TsV.draw(canvas);
        canvas.translate(i15, 0.0f);
        this.vskcqLTQ.draw(canvas);
        canvas.translate(-i15, -i12);
    }

    public final boolean zPJpxWz() {
        return B7egvu.mK94T(this.qLTwSRg) == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
    public void onRequestDisallowInterceptTouchEvent(boolean z10) {
    }
}
