package com.google.android.exoplayer2.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class DefaultTimeBar extends View implements AL02fFI {
    public final Runnable aunfN;
    public final int bBHqyf;
    public final Point c7YX1WU9;
    public final int cOkM2;
    public final int ca3iT;
    public final Paint dNE3s;
    public long egwiL;
    public final Paint fdmP9GD;
    public boolean gWHlGdCk;
    public final Rect gmzPK;
    public final Formatter gzG2nSGx;
    public int hPPIn;
    public final Paint i2VlO;
    public long iAc5tE;
    public boolean[] iKLSkMU1;
    public int jac3rpKK;
    public long jjhZYMmG;
    public final int kEFka3;
    public int kTQyJgB;
    public final int lw3QOa;
    public final CopyOnWriteArraySet lxTJQA;
    public long mmRtg;
    public final StringBuilder nhkrxQ;
    public final Rect njNibPNp;
    public final Paint pz7TsV;
    public final int qLTwSRg;
    public long[] qfNLGfG;
    public boolean rNBr2J6;
    public final int sRtu3PUY;
    public Rect tEbMphw;
    public float tsE7SX;
    public final float unpHX;
    public final Rect vo5p9AUA;
    public final Paint vskcqLTQ;
    public ValueAnimator vzUOf;
    public long xDFeab8G;
    public final Paint xINpNt2d;
    public final int xnFvJEz;
    public final int ytgMq;
    public final Rect zYD7SXW6;
    public final Drawable zigsCJW;

    public DefaultTimeBar(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void aXYSYCVY(DefaultTimeBar defaultTimeBar, ValueAnimator valueAnimator) {
        defaultTimeBar.getClass();
        defaultTimeBar.tsE7SX = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        defaultTimeBar.invalidate(defaultTimeBar.njNibPNp);
    }

    private long getPositionIncrement() {
        long j10 = this.egwiL;
        if (j10 != -9223372036854775807L) {
            return j10;
        }
        long j11 = this.iAc5tE;
        if (j11 == -9223372036854775807L) {
            return 0L;
        }
        return j11 / ((long) this.jac3rpKK);
    }

    private String getProgressText() {
        return t3jmd7k.YcaGN.oqgjooY(this.nhkrxQ, this.gzG2nSGx, this.jjhZYMmG);
    }

    private long getScrubberPosition() {
        if (this.vo5p9AUA.width() <= 0 || this.iAc5tE == -9223372036854775807L) {
            return 0L;
        }
        return (((long) this.zYD7SXW6.width()) * this.iAc5tE) / ((long) this.vo5p9AUA.width());
    }

    public static int qLLw0g(float f10, int i10) {
        return (int) (i10 / f10);
    }

    public static boolean yxejkub(Drawable drawable, int i10) {
        return t3jmd7k.YcaGN.eszJ2B0a >= 23 && drawable.setLayoutDirection(i10);
    }

    public static int zDWsfFRp(float f10, int i10) {
        return (int) ((i10 * f10) + 0.5f);
    }

    public final void bsO5Vo() {
        Drawable drawable = this.zigsCJW;
        if (drawable != null && drawable.isStateful() && this.zigsCJW.setState(getDrawableState())) {
            invalidate();
        }
    }

    public void dUI84(long j10) {
        if (this.vzUOf.isStarted()) {
            this.vzUOf.cancel();
        }
        this.vzUOf.setFloatValues(this.tsE7SX, 0.0f);
        this.vzUOf.setDuration(j10);
        this.vzUOf.start();
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        bsO5Vo();
    }

    @Override // com.google.android.exoplayer2.ui.AL02fFI
    public void eszJ2B0a(AL02fFI.MY3jR mY3jR) {
        t3jmd7k.MY3jR.ivfTYNl(mY3jR);
        this.lxTJQA.add(mY3jR);
    }

    @Override // com.google.android.exoplayer2.ui.AL02fFI
    public long getPreferredUpdateDelay() {
        int iQLLw0g = qLLw0g(this.unpHX, this.vo5p9AUA.width());
        if (iQLLw0g == 0) {
            return LongCompanionObject.MAX_VALUE;
        }
        long j10 = this.iAc5tE;
        return (j10 == 0 || j10 == -9223372036854775807L) ? LongCompanionObject.MAX_VALUE : j10 / ((long) iQLLw0g);
    }

    public final void ivfTYNl(Canvas canvas) {
        int i10;
        if (this.iAc5tE <= 0) {
            return;
        }
        Rect rect = this.zYD7SXW6;
        int iMTWLV = t3jmd7k.YcaGN.mTWLV(rect.right, rect.left, this.vo5p9AUA.right);
        int iCenterY = this.zYD7SXW6.centerY();
        Drawable drawable = this.zigsCJW;
        if (drawable == null) {
            if (this.gWHlGdCk || isFocused()) {
                i10 = this.lw3QOa;
            } else {
                i10 = isEnabled() ? this.sRtu3PUY : this.ytgMq;
            }
            canvas.drawCircle(iMTWLV, iCenterY, (int) ((i10 * this.tsE7SX) / 2.0f), this.i2VlO);
            return;
        }
        int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.tsE7SX)) / 2;
        int intrinsicHeight = ((int) (this.zigsCJW.getIntrinsicHeight() * this.tsE7SX)) / 2;
        this.zigsCJW.setBounds(iMTWLV - intrinsicWidth, iCenterY - intrinsicHeight, iMTWLV + intrinsicWidth, iCenterY + intrinsicHeight);
        this.zigsCJW.draw(canvas);
    }

    public void jAM6dcNA(long j10) {
        if (this.vzUOf.isStarted()) {
            this.vzUOf.cancel();
        }
        this.rNBr2J6 = false;
        this.vzUOf.setFloatValues(this.tsE7SX, 1.0f);
        this.vzUOf.setDuration(j10);
        this.vzUOf.start();
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.zigsCJW;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    public final void mTWLV(int i10, int i11) {
        Rect rect = this.tEbMphw;
        if (rect != null && rect.width() == i10 && this.tEbMphw.height() == i11) {
            return;
        }
        Rect rect2 = new Rect(0, 0, i10, i11);
        this.tEbMphw = rect2;
        setSystemGestureExclusionRects(Collections.singletonList(rect2));
    }

    public final void n84TFkA9() {
        this.gmzPK.set(this.vo5p9AUA);
        this.zYD7SXW6.set(this.vo5p9AUA);
        long j10 = this.gWHlGdCk ? this.mmRtg : this.jjhZYMmG;
        if (this.iAc5tE > 0) {
            int iWidth = (int) ((((long) this.vo5p9AUA.width()) * this.xDFeab8G) / this.iAc5tE);
            Rect rect = this.gmzPK;
            Rect rect2 = this.vo5p9AUA;
            rect.right = Math.min(rect2.left + iWidth, rect2.right);
            int iWidth2 = (int) ((((long) this.vo5p9AUA.width()) * j10) / this.iAc5tE);
            Rect rect3 = this.zYD7SXW6;
            Rect rect4 = this.vo5p9AUA;
            rect3.right = Math.min(rect4.left + iWidth2, rect4.right);
        } else {
            Rect rect5 = this.gmzPK;
            int i10 = this.vo5p9AUA.left;
            rect5.right = i10;
            this.zYD7SXW6.right = i10;
        }
        invalidate(this.njNibPNp);
    }

    public void oZ7qYn(boolean z10) {
        if (this.vzUOf.isStarted()) {
            this.vzUOf.cancel();
        }
        this.rNBr2J6 = z10;
        this.tsE7SX = 0.0f;
        invalidate(this.njNibPNp);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        osx7Pl0E(canvas);
        ivfTYNl(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (!this.gWHlGdCk || z10) {
            return;
        }
        oyaOvpOs(false);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.iAc5tE <= 0) {
            return;
        }
        if (t3jmd7k.YcaGN.eszJ2B0a >= 21) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        } else {
            accessibilityNodeInfo.addAction(4096);
            accessibilityNodeInfo.addAction(8192);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (isEnabled()) {
            long positionIncrement = getPositionIncrement();
            if (i10 != 66) {
                switch (i10) {
                    case 21:
                        positionIncrement = -positionIncrement;
                        if (uTIfLNK0(positionIncrement)) {
                            removeCallbacks(this.aunfN);
                            postDelayed(this.aunfN, 1000L);
                            return true;
                        }
                        break;
                    case 22:
                        if (uTIfLNK0(positionIncrement)) {
                            removeCallbacks(this.aunfN);
                            postDelayed(this.aunfN, 1000L);
                            return true;
                        }
                        break;
                    case 23:
                        if (this.gWHlGdCk) {
                            oyaOvpOs(false);
                            return true;
                        }
                        break;
                }
            } else if (this.gWHlGdCk) {
                oyaOvpOs(false);
                return true;
            }
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int paddingBottom;
        int iMax;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i14 - getPaddingRight();
        int i16 = this.rNBr2J6 ? 0 : this.qLTwSRg;
        if (this.xnFvJEz == 1) {
            paddingBottom = (i15 - getPaddingBottom()) - this.bBHqyf;
            int paddingBottom2 = i15 - getPaddingBottom();
            int i17 = this.ca3iT;
            iMax = (paddingBottom2 - i17) - Math.max(i16 - (i17 / 2), 0);
        } else {
            paddingBottom = (i15 - this.bBHqyf) / 2;
            iMax = (i15 - this.ca3iT) / 2;
        }
        this.njNibPNp.set(paddingLeft, paddingBottom, paddingRight, this.bBHqyf + paddingBottom);
        Rect rect = this.vo5p9AUA;
        Rect rect2 = this.njNibPNp;
        rect.set(rect2.left + i16, iMax, rect2.right - i16, this.ca3iT + iMax);
        if (t3jmd7k.YcaGN.eszJ2B0a >= 29) {
            mTWLV(i14, i15);
        }
        n84TFkA9();
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == 0) {
            size = this.bBHqyf;
        } else if (mode != 1073741824) {
            size = Math.min(this.bBHqyf, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i10), size);
        bsO5Vo();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        Drawable drawable = this.zigsCJW;
        if (drawable == null || !yxejkub(drawable, i10)) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.iAc5tE > 0) {
            Point pointQ1ORKN = q1ORKN(motionEvent);
            int i10 = pointQ1ORKN.x;
            int i11 = pointQ1ORKN.y;
            int action = motionEvent.getAction();
            if (action == 0) {
                float f10 = i10;
                if (rjljd6i(f10, i11)) {
                    zPJpxWz(f10);
                    rtsRj(getScrubberPosition());
                    n84TFkA9();
                    invalidate();
                    return true;
                }
            } else if (action == 1) {
                if (this.gWHlGdCk) {
                    oyaOvpOs(motionEvent.getAction() == 3);
                    return true;
                }
            } else if (action != 2) {
                if (action == 3) {
                    if (this.gWHlGdCk) {
                        oyaOvpOs(motionEvent.getAction() == 3);
                        return true;
                    }
                }
            } else if (this.gWHlGdCk) {
                if (i11 < this.kEFka3) {
                    int i12 = this.hPPIn;
                    zPJpxWz(i12 + ((i10 - i12) / 3));
                } else {
                    this.hPPIn = i10;
                    zPJpxWz(i10);
                }
                sMxPLer(getScrubberPosition());
                n84TFkA9();
                invalidate();
                return true;
            }
        }
        return false;
    }

    public final void osx7Pl0E(Canvas canvas) {
        int iHeight = this.vo5p9AUA.height();
        int iCenterY = this.vo5p9AUA.centerY() - (iHeight / 2);
        int i10 = iHeight + iCenterY;
        if (this.iAc5tE <= 0) {
            Rect rect = this.vo5p9AUA;
            canvas.drawRect(rect.left, iCenterY, rect.right, i10, this.vskcqLTQ);
            return;
        }
        Rect rect2 = this.gmzPK;
        int i11 = rect2.left;
        int i12 = rect2.right;
        int iMax = Math.max(Math.max(this.vo5p9AUA.left, i12), this.zYD7SXW6.right);
        int i13 = this.vo5p9AUA.right;
        if (iMax < i13) {
            canvas.drawRect(iMax, iCenterY, i13, i10, this.vskcqLTQ);
        }
        int iMax2 = Math.max(i11, this.zYD7SXW6.right);
        if (i12 > iMax2) {
            canvas.drawRect(iMax2, iCenterY, i12, i10, this.fdmP9GD);
        }
        if (this.zYD7SXW6.width() > 0) {
            Rect rect3 = this.zYD7SXW6;
            canvas.drawRect(rect3.left, iCenterY, rect3.right, i10, this.xINpNt2d);
        }
        if (this.kTQyJgB == 0) {
            return;
        }
        long[] jArr = (long[]) t3jmd7k.MY3jR.ivfTYNl(this.qfNLGfG);
        boolean[] zArr = (boolean[]) t3jmd7k.MY3jR.ivfTYNl(this.iKLSkMU1);
        int i14 = this.cOkM2 / 2;
        for (int i15 = 0; i15 < this.kTQyJgB; i15++) {
            int iWidth = ((int) ((((long) this.vo5p9AUA.width()) * t3jmd7k.YcaGN.rJCQt16(jArr[i15], 0L, this.iAc5tE)) / this.iAc5tE)) - i14;
            Rect rect4 = this.vo5p9AUA;
            int iMin = rect4.left + Math.min(rect4.width() - this.cOkM2, Math.max(0, iWidth));
            canvas.drawRect(iMin, iCenterY, iMin + this.cOkM2, i10, zArr[i15] ? this.dNE3s : this.pz7TsV);
        }
    }

    public final void oyaOvpOs(boolean z10) {
        removeCallbacks(this.aunfN);
        this.gWHlGdCk = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator it2 = this.lxTJQA.iterator();
        while (it2.hasNext()) {
            ((AL02fFI.MY3jR) it2.next()).yxejkub(this, this.mmRtg, z10);
        }
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i10, Bundle bundle) {
        if (super.performAccessibilityAction(i10, bundle)) {
            return true;
        }
        if (this.iAc5tE <= 0) {
            return false;
        }
        if (i10 == 8192) {
            if (uTIfLNK0(-getPositionIncrement())) {
                oyaOvpOs(false);
            }
        } else {
            if (i10 != 4096) {
                return false;
            }
            if (uTIfLNK0(getPositionIncrement())) {
                oyaOvpOs(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public final Point q1ORKN(MotionEvent motionEvent) {
        this.c7YX1WU9.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.c7YX1WU9;
    }

    public void rJCQt16() {
        if (this.vzUOf.isStarted()) {
            this.vzUOf.cancel();
        }
        this.rNBr2J6 = false;
        this.tsE7SX = 1.0f;
        invalidate(this.njNibPNp);
    }

    public final boolean rjljd6i(float f10, float f11) {
        return this.njNibPNp.contains((int) f10, (int) f11);
    }

    public final void rtsRj(long j10) {
        this.mmRtg = j10;
        this.gWHlGdCk = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator it2 = this.lxTJQA.iterator();
        while (it2.hasNext()) {
            ((AL02fFI.MY3jR) it2.next()).bsO5Vo(this, j10);
        }
    }

    public final void sMxPLer(long j10) {
        if (this.mmRtg == j10) {
            return;
        }
        this.mmRtg = j10;
        Iterator it2 = this.lxTJQA.iterator();
        while (it2.hasNext()) {
            ((AL02fFI.MY3jR) it2.next()).oyaOvpOs(this, j10);
        }
    }

    @Override // com.google.android.exoplayer2.ui.AL02fFI
    public void setAdGroupTimesMs(long[] jArr, boolean[] zArr, int i10) {
        t3jmd7k.MY3jR.eszJ2B0a(i10 == 0 || !(jArr == null || zArr == null));
        this.kTQyJgB = i10;
        this.qfNLGfG = jArr;
        this.iKLSkMU1 = zArr;
        n84TFkA9();
    }

    public void setAdMarkerColor(int i10) {
        this.pz7TsV.setColor(i10);
        invalidate(this.njNibPNp);
    }

    public void setBufferedColor(int i10) {
        this.fdmP9GD.setColor(i10);
        invalidate(this.njNibPNp);
    }

    @Override // com.google.android.exoplayer2.ui.AL02fFI
    public void setBufferedPosition(long j10) {
        if (this.xDFeab8G == j10) {
            return;
        }
        this.xDFeab8G = j10;
        n84TFkA9();
    }

    @Override // com.google.android.exoplayer2.ui.AL02fFI
    public void setDuration(long j10) {
        if (this.iAc5tE == j10) {
            return;
        }
        this.iAc5tE = j10;
        if (this.gWHlGdCk && j10 == -9223372036854775807L) {
            oyaOvpOs(true);
        }
        n84TFkA9();
    }

    @Override // android.view.View, com.google.android.exoplayer2.ui.AL02fFI
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (!this.gWHlGdCk || z10) {
            return;
        }
        oyaOvpOs(true);
    }

    public void setKeyCountIncrement(int i10) {
        t3jmd7k.MY3jR.eszJ2B0a(i10 > 0);
        this.jac3rpKK = i10;
        this.egwiL = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j10) {
        t3jmd7k.MY3jR.eszJ2B0a(j10 > 0);
        this.jac3rpKK = -1;
        this.egwiL = j10;
    }

    public void setPlayedAdMarkerColor(int i10) {
        this.dNE3s.setColor(i10);
        invalidate(this.njNibPNp);
    }

    public void setPlayedColor(int i10) {
        this.xINpNt2d.setColor(i10);
        invalidate(this.njNibPNp);
    }

    @Override // com.google.android.exoplayer2.ui.AL02fFI
    public void setPosition(long j10) {
        if (this.jjhZYMmG == j10) {
            return;
        }
        this.jjhZYMmG = j10;
        setContentDescription(getProgressText());
        n84TFkA9();
    }

    public void setScrubberColor(int i10) {
        this.i2VlO.setColor(i10);
        invalidate(this.njNibPNp);
    }

    public void setUnplayedColor(int i10) {
        this.vskcqLTQ.setColor(i10);
        invalidate(this.njNibPNp);
    }

    public final boolean uTIfLNK0(long j10) {
        long j11 = this.iAc5tE;
        if (j11 <= 0) {
            return false;
        }
        long j12 = this.gWHlGdCk ? this.mmRtg : this.jjhZYMmG;
        long jRJCQt16 = t3jmd7k.YcaGN.rJCQt16(j12 + j10, 0L, j11);
        if (jRJCQt16 == j12) {
            return false;
        }
        if (this.gWHlGdCk) {
            sMxPLer(jRJCQt16);
        } else {
            rtsRj(jRJCQt16);
        }
        n84TFkA9();
        return true;
    }

    public final boolean uYRSwDm(Drawable drawable) {
        return t3jmd7k.YcaGN.eszJ2B0a >= 23 && yxejkub(drawable, getLayoutDirection());
    }

    public final void zPJpxWz(float f10) {
        Rect rect = this.zYD7SXW6;
        Rect rect2 = this.vo5p9AUA;
        rect.right = t3jmd7k.YcaGN.mTWLV((int) f10, rect2.left, rect2.right);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, attributeSet);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i10, AttributeSet attributeSet2) {
        this(context, attributeSet, i10, attributeSet2, 0);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i10, AttributeSet attributeSet2, int i11) {
        super(context, attributeSet, i10);
        this.njNibPNp = new Rect();
        this.vo5p9AUA = new Rect();
        this.gmzPK = new Rect();
        this.zYD7SXW6 = new Rect();
        Paint paint = new Paint();
        this.xINpNt2d = paint;
        Paint paint2 = new Paint();
        this.fdmP9GD = paint2;
        Paint paint3 = new Paint();
        this.vskcqLTQ = paint3;
        Paint paint4 = new Paint();
        this.pz7TsV = paint4;
        Paint paint5 = new Paint();
        this.dNE3s = paint5;
        Paint paint6 = new Paint();
        this.i2VlO = paint6;
        paint6.setAntiAlias(true);
        this.lxTJQA = new CopyOnWriteArraySet();
        this.c7YX1WU9 = new Point();
        float f10 = context.getResources().getDisplayMetrics().density;
        this.unpHX = f10;
        this.kEFka3 = zDWsfFRp(f10, -50);
        int iZDWsfFRp = zDWsfFRp(f10, 4);
        int iZDWsfFRp2 = zDWsfFRp(f10, 26);
        int iZDWsfFRp3 = zDWsfFRp(f10, 4);
        int iZDWsfFRp4 = zDWsfFRp(f10, 12);
        int iZDWsfFRp5 = zDWsfFRp(f10, 0);
        int iZDWsfFRp6 = zDWsfFRp(f10, 16);
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, JmXmcSi.DefaultTimeBar, i10, i11);
            try {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(JmXmcSi.DefaultTimeBar_scrubber_drawable);
                this.zigsCJW = drawable;
                if (drawable != null) {
                    uYRSwDm(drawable);
                    iZDWsfFRp2 = Math.max(drawable.getMinimumHeight(), iZDWsfFRp2);
                }
                this.ca3iT = typedArrayObtainStyledAttributes.getDimensionPixelSize(JmXmcSi.DefaultTimeBar_bar_height, iZDWsfFRp);
                this.bBHqyf = typedArrayObtainStyledAttributes.getDimensionPixelSize(JmXmcSi.DefaultTimeBar_touch_target_height, iZDWsfFRp2);
                this.xnFvJEz = typedArrayObtainStyledAttributes.getInt(JmXmcSi.DefaultTimeBar_bar_gravity, 0);
                this.cOkM2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(JmXmcSi.DefaultTimeBar_ad_marker_width, iZDWsfFRp3);
                this.sRtu3PUY = typedArrayObtainStyledAttributes.getDimensionPixelSize(JmXmcSi.DefaultTimeBar_scrubber_enabled_size, iZDWsfFRp4);
                this.ytgMq = typedArrayObtainStyledAttributes.getDimensionPixelSize(JmXmcSi.DefaultTimeBar_scrubber_disabled_size, iZDWsfFRp5);
                this.lw3QOa = typedArrayObtainStyledAttributes.getDimensionPixelSize(JmXmcSi.DefaultTimeBar_scrubber_dragged_size, iZDWsfFRp6);
                int i12 = typedArrayObtainStyledAttributes.getInt(JmXmcSi.DefaultTimeBar_played_color, -1);
                int i13 = typedArrayObtainStyledAttributes.getInt(JmXmcSi.DefaultTimeBar_scrubber_color, -1);
                int i14 = typedArrayObtainStyledAttributes.getInt(JmXmcSi.DefaultTimeBar_buffered_color, -855638017);
                int i15 = typedArrayObtainStyledAttributes.getInt(JmXmcSi.DefaultTimeBar_unplayed_color, 872415231);
                int i16 = typedArrayObtainStyledAttributes.getInt(JmXmcSi.DefaultTimeBar_ad_marker_color, -1291845888);
                int i17 = typedArrayObtainStyledAttributes.getInt(JmXmcSi.DefaultTimeBar_played_ad_marker_color, 872414976);
                paint.setColor(i12);
                paint6.setColor(i13);
                paint2.setColor(i14);
                paint3.setColor(i15);
                paint4.setColor(i16);
                paint5.setColor(i17);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        } else {
            this.ca3iT = iZDWsfFRp;
            this.bBHqyf = iZDWsfFRp2;
            this.xnFvJEz = 0;
            this.cOkM2 = iZDWsfFRp3;
            this.sRtu3PUY = iZDWsfFRp4;
            this.ytgMq = iZDWsfFRp5;
            this.lw3QOa = iZDWsfFRp6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.zigsCJW = null;
        }
        StringBuilder sb2 = new StringBuilder();
        this.nhkrxQ = sb2;
        this.gzG2nSGx = new Formatter(sb2, Locale.getDefault());
        this.aunfN = new Runnable() { // from class: com.google.android.exoplayer2.ui.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.oyaOvpOs(false);
            }
        };
        Drawable drawable2 = this.zigsCJW;
        if (drawable2 != null) {
            this.qLTwSRg = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.qLTwSRg = (Math.max(this.ytgMq, Math.max(this.sRtu3PUY, this.lw3QOa)) + 1) / 2;
        }
        this.tsE7SX = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.vzUOf = valueAnimator;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.N1vNRFSd
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                DefaultTimeBar.aXYSYCVY(this.eszJ2B0a, valueAnimator2);
            }
        });
        this.iAc5tE = -9223372036854775807L;
        this.egwiL = -9223372036854775807L;
        this.jac3rpKK = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }
}
