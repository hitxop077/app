package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import androidx.core.view.B7egvu;
import com.google.android.material.internal.IMpOqqn;
import g13xi.Bv3FS;
import g13xi.VVpVRy;
import java.util.Arrays;
import jtlqyx5.AAnYcst;
import jtlqyx5.HicDZW;
import jtlqyx5.N1vNRFSd;
import jtlqyx5.W7Cnq5;
import jtlqyx5.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class BaseProgressIndicator<S extends jtlqyx5.AAnYcst> extends ProgressBar {
    public static final int cOkM2 = Bv3FS.Widget_MaterialComponents_ProgressIndicator;
    public final j7p73.AAnYcst bBHqyf;
    public final Runnable ca3iT;
    public boolean dNE3s;
    public final int fdmP9GD;
    public boolean gmzPK;
    public int i2VlO;
    public jtlqyx5.AAnYcst njNibPNp;
    public jtlqyx5.MY3jR pz7TsV;
    public int vo5p9AUA;
    public long vskcqLTQ;
    public final int xINpNt2d;
    public final j7p73.AAnYcst xnFvJEz;
    public boolean zYD7SXW6;
    public final Runnable zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public AAnYcst() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.zPJpxWz();
            BaseProgressIndicator.this.vskcqLTQ = -1L;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends j7p73.AAnYcst {
        public LNd998w() {
        }

        @Override // j7p73.AAnYcst
        public void aXYSYCVY(Drawable drawable) {
            super.aXYSYCVY(drawable);
            if (BaseProgressIndicator.this.dNE3s) {
                return;
            }
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            baseProgressIndicator.setVisibility(baseProgressIndicator.i2VlO);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.qLLw0g();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends j7p73.AAnYcst {
        public RFQ3AA8() {
        }

        @Override // j7p73.AAnYcst
        public void aXYSYCVY(Drawable drawable) {
            BaseProgressIndicator.this.setIndeterminate(false);
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            baseProgressIndicator.setProgressCompat(baseProgressIndicator.vo5p9AUA, BaseProgressIndicator.this.gmzPK);
        }
    }

    public BaseProgressIndicator(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, cOkM2), attributeSet, i10);
        this.vskcqLTQ = -1L;
        this.dNE3s = false;
        this.i2VlO = 4;
        this.zigsCJW = new MY3jR();
        this.ca3iT = new AAnYcst();
        this.bBHqyf = new RFQ3AA8();
        this.xnFvJEz = new LNd998w();
        Context context2 = getContext();
        this.njNibPNp = rjljd6i(context2, attributeSet);
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context2, attributeSet, VVpVRy.BaseProgressIndicator, i10, i11, new int[0]);
        this.xINpNt2d = typedArrayRjljd6i.getInt(VVpVRy.BaseProgressIndicator_showDelay, -1);
        this.fdmP9GD = Math.min(typedArrayRjljd6i.getInt(VVpVRy.BaseProgressIndicator_minHideDelay, -1), 1000);
        typedArrayRjljd6i.recycle();
        this.pz7TsV = new jtlqyx5.MY3jR();
        this.zYD7SXW6 = true;
    }

    private W7Cnq5 getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().sMxPLer();
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().c1pvtY();
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.njNibPNp.osx7Pl0E;
    }

    public int[] getIndicatorColor() {
        return this.njNibPNp.eLbhX59K;
    }

    public int getIndicatorTrackGapSize() {
        return this.njNibPNp.dUI84;
    }

    public int getShowAnimationBehavior() {
        return this.njNibPNp.ivfTYNl;
    }

    public int getTrackColor() {
        return this.njNibPNp.zDWsfFRp;
    }

    public int getTrackCornerRadius() {
        return this.njNibPNp.aXYSYCVY;
    }

    public int getTrackThickness() {
        return this.njNibPNp.eszJ2B0a;
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    public final void mTWLV() {
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().rtsRj(this.xnFvJEz);
            getIndeterminateDrawable().bsO5Vo().oZ7qYn();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().rtsRj(this.xnFvJEz);
        }
    }

    public void oZ7qYn(boolean z10) {
        if (this.zYD7SXW6) {
            ((XbU7b) getCurrentDrawable()).rJCQt16(rJCQt16(), false, z10);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        uYRSwDm();
        if (rJCQt16()) {
            qLLw0g();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.ca3iT);
        removeCallbacks(this.zigsCJW);
        ((XbU7b) getCurrentDrawable()).rjljd6i();
        mTWLV();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i10, int i11) {
        try {
            W7Cnq5 currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            setMeasuredDimension(currentDrawingDelegate.osx7Pl0E() < 0 ? View.getDefaultSize(getSuggestedMinimumWidth(), i10) : currentDrawingDelegate.osx7Pl0E() + getPaddingLeft() + getPaddingRight(), currentDrawingDelegate.ivfTYNl() < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i11) : currentDrawingDelegate.ivfTYNl() + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        oZ7qYn(i10 == 0);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        oZ7qYn(false);
    }

    public boolean q1ORKN() {
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    public final void qLLw0g() {
        if (this.fdmP9GD > 0) {
            this.vskcqLTQ = SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    public boolean rJCQt16() {
        return B7egvu.hOK23P5(this) && getWindowVisibility() == 0 && q1ORKN();
    }

    public abstract jtlqyx5.AAnYcst rjljd6i(Context context, AttributeSet attributeSet);

    public void setAnimatorDurationScaleProvider(jtlqyx5.MY3jR mY3jR) {
        this.pz7TsV = mY3jR;
        if (getProgressDrawable() != null) {
            getProgressDrawable().gmzPK = mY3jR;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().gmzPK = mY3jR;
        }
    }

    public void setHideAnimationBehavior(int i10) {
        this.njNibPNp.osx7Pl0E = i10;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z10) {
        try {
            if (z10 == isIndeterminate()) {
                return;
            }
            XbU7b xbU7b = (XbU7b) getCurrentDrawable();
            if (xbU7b != null) {
                xbU7b.rjljd6i();
            }
            super.setIndeterminate(z10);
            XbU7b xbU7b2 = (XbU7b) getCurrentDrawable();
            if (xbU7b2 != null) {
                xbU7b2.rJCQt16(rJCQt16(), false, false);
            }
            if ((xbU7b2 instanceof HicDZW) && rJCQt16()) {
                ((HicDZW) xbU7b2).bsO5Vo().dUI84();
            }
            this.dNE3s = false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof HicDZW)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((XbU7b) drawable).rjljd6i();
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{rhrh7l5.MY3jR.aXYSYCVY(getContext(), g13xi.RFQ3AA8.colorPrimary, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.njNibPNp.eLbhX59K = iArr;
        getIndeterminateDrawable().bsO5Vo().eLbhX59K();
        invalidate();
    }

    public void setIndicatorTrackGapSize(int i10) {
        jtlqyx5.AAnYcst aAnYcst = this.njNibPNp;
        if (aAnYcst.dUI84 != i10) {
            aAnYcst.dUI84 = i10;
            aAnYcst.ivfTYNl();
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i10) {
        if (isIndeterminate()) {
            return;
        }
        setProgressCompat(i10, false);
    }

    public void setProgressCompat(int i10, boolean z10) {
        if (!isIndeterminate()) {
            super.setProgress(i10);
            if (getProgressDrawable() == null || z10) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
            return;
        }
        if (getProgressDrawable() != null) {
            this.vo5p9AUA = i10;
            this.gmzPK = z10;
            this.dNE3s = true;
            if (!getIndeterminateDrawable().isVisible() || this.pz7TsV.eszJ2B0a(getContext().getContentResolver()) == 0.0f) {
                this.bBHqyf.aXYSYCVY(getIndeterminateDrawable());
            } else {
                getIndeterminateDrawable().bsO5Vo().osx7Pl0E();
            }
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof N1vNRFSd)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            N1vNRFSd n1vNRFSd = (N1vNRFSd) drawable;
            n1vNRFSd.rjljd6i();
            super.setProgressDrawable(n1vNRFSd);
            n1vNRFSd.nyeBEo(getProgress() / getMax());
        }
    }

    public void setShowAnimationBehavior(int i10) {
        this.njNibPNp.ivfTYNl = i10;
        invalidate();
    }

    public void setTrackColor(int i10) {
        jtlqyx5.AAnYcst aAnYcst = this.njNibPNp;
        if (aAnYcst.zDWsfFRp != i10) {
            aAnYcst.zDWsfFRp = i10;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i10) {
        jtlqyx5.AAnYcst aAnYcst = this.njNibPNp;
        if (aAnYcst.aXYSYCVY != i10) {
            aAnYcst.aXYSYCVY = Math.min(i10, aAnYcst.eszJ2B0a / 2);
            invalidate();
        }
    }

    public void setTrackThickness(int i10) {
        jtlqyx5.AAnYcst aAnYcst = this.njNibPNp;
        if (aAnYcst.eszJ2B0a != i10) {
            aAnYcst.eszJ2B0a = i10;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i10) {
        if (i10 != 0 && i10 != 4 && i10 != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.i2VlO = i10;
    }

    public final boolean uTIfLNK0() {
        if (getProgressDrawable() == null || !getProgressDrawable().isVisible()) {
            return getIndeterminateDrawable() == null || !getIndeterminateDrawable().isVisible();
        }
        return false;
    }

    public final void uYRSwDm() {
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().bsO5Vo().zDWsfFRp(this.bBHqyf);
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().uTIfLNK0(this.xnFvJEz);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().uTIfLNK0(this.xnFvJEz);
        }
    }

    public void yxejkub() {
        if (this.xINpNt2d <= 0) {
            this.zigsCJW.run();
        } else {
            removeCallbacks(this.zigsCJW);
            postDelayed(this.zigsCJW, this.xINpNt2d);
        }
    }

    public final void zPJpxWz() {
        ((XbU7b) getCurrentDrawable()).rJCQt16(false, false, true);
        if (uTIfLNK0()) {
            setVisibility(4);
        }
    }

    @Override // android.widget.ProgressBar
    public HicDZW getIndeterminateDrawable() {
        return (HicDZW) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    public N1vNRFSd getProgressDrawable() {
        return (N1vNRFSd) super.getProgressDrawable();
    }
}
