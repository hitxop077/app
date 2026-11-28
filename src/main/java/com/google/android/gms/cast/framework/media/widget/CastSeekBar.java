package com.google.android.gms.cast.framework.media.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import f5zilcb.Lx1jI;
import java.util.ArrayList;
import java.util.List;
import mo6arccs.MY3jR;
import n6gcj6.Bv3FS;
import n6gcj6.VVpVRy;
import n6gcj6.XbU7b;
import u0o4ehiy.AAnYcst;
import u0o4ehiy.LNd998w;
import u0o4ehiy.N1vNRFSd;
import u0o4ehiy.RFQ3AA8;
import u0o4ehiy.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class CastSeekBar extends View {
    public final int bBHqyf;
    public final int cOkM2;
    public final Paint ca3iT;
    public final float dNE3s;
    public LNd998w fdmP9GD;
    public Integer gmzPK;
    public final float i2VlO;
    public Point lw3QOa;
    public N1vNRFSd njNibPNp;
    public final float pz7TsV;
    public Runnable qLTwSRg;
    public final int sRtu3PUY;
    public boolean vo5p9AUA;
    public final float vskcqLTQ;
    public List xINpNt2d;
    public final int xnFvJEz;
    public int[] ytgMq;
    public RFQ3AA8 zYD7SXW6;
    public final float zigsCJW;

    public CastSeekBar(Context context) {
        this(context, null);
    }

    public final void dUI84(Canvas canvas, int i10, int i11, int i12, int i13, int i14) {
        this.ca3iT.setColor(i14);
        float f10 = i12;
        float f11 = i13;
        float f12 = this.dNE3s;
        canvas.drawRect((i10 / f10) * f11, -f12, (i11 / f10) * f11, f12, this.ca3iT);
    }

    public int getMaxProgress() {
        return this.njNibPNp.aXYSYCVY;
    }

    public int getProgress() {
        Integer num = this.gmzPK;
        return num != null ? num.intValue() : this.njNibPNp.eszJ2B0a;
    }

    public final void ivfTYNl(N1vNRFSd n1vNRFSd) {
        if (this.vo5p9AUA) {
            return;
        }
        N1vNRFSd n1vNRFSd2 = new N1vNRFSd();
        n1vNRFSd2.eszJ2B0a = n1vNRFSd.eszJ2B0a;
        n1vNRFSd2.aXYSYCVY = n1vNRFSd.aXYSYCVY;
        n1vNRFSd2.eLbhX59K = n1vNRFSd.eLbhX59K;
        n1vNRFSd2.zDWsfFRp = n1vNRFSd.zDWsfFRp;
        n1vNRFSd2.ivfTYNl = n1vNRFSd.ivfTYNl;
        n1vNRFSd2.osx7Pl0E = n1vNRFSd.osx7Pl0E;
        this.njNibPNp = n1vNRFSd2;
        this.gmzPK = null;
        LNd998w lNd998w = this.fdmP9GD;
        if (lNd998w != null) {
            lNd998w.eszJ2B0a(this, getProgress(), false);
        }
        postInvalidate();
    }

    public final void oZ7qYn(int i10) {
        N1vNRFSd n1vNRFSd = this.njNibPNp;
        if (n1vNRFSd.osx7Pl0E) {
            this.gmzPK = Integer.valueOf(MY3jR.eLbhX59K(i10, n1vNRFSd.zDWsfFRp, n1vNRFSd.ivfTYNl));
            LNd998w lNd998w = this.fdmP9GD;
            if (lNd998w != null) {
                lNd998w.eszJ2B0a(this, getProgress(), true);
            }
            Runnable runnable = this.qLTwSRg;
            if (runnable == null) {
                this.qLTwSRg = new Runnable() { // from class: u0o4ehiy.MY3jR
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.sendAccessibilityEvent(4);
                    }
                };
            } else {
                removeCallbacks(runnable);
            }
            postDelayed(this.qLTwSRg, 200L);
            postInvalidate();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        Runnable runnable = this.qLTwSRg;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i10;
        int i11;
        int i12;
        int iSave = canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        RFQ3AA8 rfq3aa8 = this.zYD7SXW6;
        if (rfq3aa8 == null) {
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            int measuredHeight = getMeasuredHeight();
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            int progress = getProgress();
            int iSave2 = canvas.save();
            canvas.translate(0.0f, ((measuredHeight - paddingTop) - paddingBottom) / 2);
            N1vNRFSd n1vNRFSd = this.njNibPNp;
            if (n1vNRFSd.osx7Pl0E) {
                int i13 = n1vNRFSd.zDWsfFRp;
                if (i13 > 0) {
                    dUI84(canvas, 0, i13, n1vNRFSd.aXYSYCVY, measuredWidth, this.cOkM2);
                }
                N1vNRFSd n1vNRFSd2 = this.njNibPNp;
                int i14 = n1vNRFSd2.zDWsfFRp;
                if (progress > i14) {
                    dUI84(canvas, i14, progress, n1vNRFSd2.aXYSYCVY, measuredWidth, this.bBHqyf);
                    i12 = progress;
                } else {
                    i12 = progress;
                }
                N1vNRFSd n1vNRFSd3 = this.njNibPNp;
                int i15 = n1vNRFSd3.ivfTYNl;
                if (i15 > i12) {
                    dUI84(canvas, i12, i15, n1vNRFSd3.aXYSYCVY, measuredWidth, this.xnFvJEz);
                }
                N1vNRFSd n1vNRFSd4 = this.njNibPNp;
                int i16 = n1vNRFSd4.aXYSYCVY;
                int i17 = n1vNRFSd4.ivfTYNl;
                if (i16 > i17) {
                    dUI84(canvas, i17, i16, i16, measuredWidth, this.cOkM2);
                }
            } else {
                int iMax = Math.max(n1vNRFSd.eLbhX59K, 0);
                if (iMax > 0) {
                    i10 = iMax;
                    dUI84(canvas, 0, i10, this.njNibPNp.aXYSYCVY, measuredWidth, this.cOkM2);
                } else {
                    i10 = iMax;
                }
                if (progress > i10) {
                    dUI84(canvas, i10, progress, this.njNibPNp.aXYSYCVY, measuredWidth, this.bBHqyf);
                    i11 = progress;
                } else {
                    i11 = progress;
                }
                int i18 = this.njNibPNp.aXYSYCVY;
                if (i18 > i11) {
                    dUI84(canvas, i11, i18, i18, measuredWidth, this.cOkM2);
                }
            }
            canvas.restoreToCount(iSave2);
            List<AAnYcst> list = this.xINpNt2d;
            if (list != null && !list.isEmpty()) {
                this.ca3iT.setColor(this.sRtu3PUY);
                int measuredWidth2 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                int measuredHeight2 = getMeasuredHeight();
                int paddingTop2 = getPaddingTop();
                int paddingBottom2 = getPaddingBottom();
                int iSave3 = canvas.save();
                canvas.translate(0.0f, ((measuredHeight2 - paddingTop2) - paddingBottom2) / 2);
                for (AAnYcst aAnYcst : list) {
                    if (aAnYcst != null) {
                        int iMin = Math.min(aAnYcst.eszJ2B0a, this.njNibPNp.aXYSYCVY);
                        int i19 = aAnYcst.eLbhX59K ? aAnYcst.aXYSYCVY : 1;
                        float f10 = measuredWidth2;
                        float f11 = this.njNibPNp.aXYSYCVY;
                        float f12 = (iMin * f10) / f11;
                        float f13 = ((iMin + i19) * f10) / f11;
                        float f14 = this.zigsCJW;
                        if (f13 - f12 < f14) {
                            f13 = f12 + f14;
                        }
                        if (f13 <= f10) {
                            f10 = f13;
                        }
                        if (f10 - f12 < f14) {
                            f12 = f10 - f14;
                        }
                        float f15 = this.dNE3s;
                        canvas.drawRect(f12, -f15, f10, f15, this.ca3iT);
                    }
                }
                canvas.restoreToCount(iSave3);
            }
            if (isEnabled() && this.njNibPNp.osx7Pl0E) {
                this.ca3iT.setColor(this.bBHqyf);
                int measuredWidth3 = getMeasuredWidth();
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int measuredHeight3 = getMeasuredHeight();
                int paddingTop3 = getPaddingTop();
                int paddingBottom3 = getPaddingBottom();
                int progress2 = getProgress();
                int i20 = this.njNibPNp.aXYSYCVY;
                int iSave4 = canvas.save();
                canvas.drawCircle((int) ((((double) progress2) / ((double) i20)) * ((double) ((measuredWidth3 - paddingLeft) - paddingRight))), ((measuredHeight3 - paddingTop3) - paddingBottom3) / 2.0f, this.i2VlO, this.ca3iT);
                canvas.restoreToCount(iSave4);
            }
        } else {
            int measuredWidth4 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            int measuredHeight4 = getMeasuredHeight();
            int paddingTop4 = getPaddingTop();
            int paddingBottom4 = getPaddingBottom();
            int iSave5 = canvas.save();
            canvas.translate(0.0f, ((measuredHeight4 - paddingTop4) - paddingBottom4) / 2);
            dUI84(canvas, 0, rfq3aa8.eszJ2B0a, rfq3aa8.aXYSYCVY, measuredWidth4, this.sRtu3PUY);
            int i21 = rfq3aa8.eszJ2B0a;
            int i22 = rfq3aa8.aXYSYCVY;
            dUI84(canvas, i21, i22, i22, measuredWidth4, this.cOkM2);
            canvas.restoreToCount(iSave5);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public synchronized void onMeasure(int i10, int i11) {
        setMeasuredDimension(View.resolveSizeAndState((int) (this.vskcqLTQ + getPaddingLeft() + getPaddingRight()), i10, 0), View.resolveSizeAndState((int) (this.pz7TsV + getPaddingTop() + getPaddingBottom()), i11, 0));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled() || !this.njNibPNp.osx7Pl0E) {
            return false;
        }
        if (this.lw3QOa == null) {
            this.lw3QOa = new Point();
        }
        if (this.ytgMq == null) {
            this.ytgMq = new int[2];
        }
        getLocationOnScreen(this.ytgMq);
        this.lw3QOa.set((((int) motionEvent.getRawX()) - this.ytgMq[0]) - getPaddingLeft(), ((int) motionEvent.getRawY()) - this.ytgMq[1]);
        int action = motionEvent.getAction();
        if (action == 0) {
            rjljd6i();
            oZ7qYn(osx7Pl0E(this.lw3QOa.x));
            return true;
        }
        if (action == 1) {
            oZ7qYn(osx7Pl0E(this.lw3QOa.x));
            zPJpxWz();
            return true;
        }
        if (action == 2) {
            oZ7qYn(osx7Pl0E(this.lw3QOa.x));
            return true;
        }
        if (action != 3) {
            return false;
        }
        this.vo5p9AUA = false;
        this.gmzPK = null;
        LNd998w lNd998w = this.fdmP9GD;
        if (lNd998w != null) {
            lNd998w.eszJ2B0a(this, getProgress(), true);
            this.fdmP9GD.eLbhX59K(this);
        }
        postInvalidate();
        return true;
    }

    public final int osx7Pl0E(int i10) {
        return (int) ((((double) i10) / ((double) ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()))) * ((double) this.njNibPNp.aXYSYCVY));
    }

    public final void rjljd6i() {
        this.vo5p9AUA = true;
        LNd998w lNd998w = this.fdmP9GD;
        if (lNd998w != null) {
            lNd998w.aXYSYCVY(this);
        }
    }

    public final void zDWsfFRp(List list) {
        if (Lx1jI.eszJ2B0a(this.xINpNt2d, list)) {
            return;
        }
        this.xINpNt2d = list == null ? null : new ArrayList(list);
        postInvalidate();
    }

    public final void zPJpxWz() {
        this.vo5p9AUA = false;
        LNd998w lNd998w = this.fdmP9GD;
        if (lNd998w != null) {
            lNd998w.eLbhX59K(this);
        }
    }

    public CastSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CastSeekBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.xINpNt2d = new ArrayList();
        setAccessibilityDelegate(new W7Cnq5(this, null));
        Paint paint = new Paint(1);
        this.ca3iT = paint;
        paint.setStyle(Paint.Style.FILL);
        this.vskcqLTQ = context.getResources().getDimension(XbU7b.cast_seek_bar_minimum_width);
        this.pz7TsV = context.getResources().getDimension(XbU7b.cast_seek_bar_minimum_height);
        this.dNE3s = context.getResources().getDimension(XbU7b.cast_seek_bar_progress_height) / 2.0f;
        this.i2VlO = context.getResources().getDimension(XbU7b.cast_seek_bar_thumb_size) / 2.0f;
        this.zigsCJW = context.getResources().getDimension(XbU7b.cast_seek_bar_ad_break_minimum_width);
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        this.njNibPNp = n1vNRFSd;
        n1vNRFSd.aXYSYCVY = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, VVpVRy.CastExpandedController, n6gcj6.LNd998w.castExpandedControllerStyle, Bv3FS.CastExpandedController);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(VVpVRy.CastExpandedController_castSeekBarProgressAndThumbColor, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(VVpVRy.CastExpandedController_castSeekBarSecondaryProgressColor, 0);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(VVpVRy.CastExpandedController_castSeekBarUnseekableProgressColor, 0);
        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(VVpVRy.CastExpandedController_castAdBreakMarkerColor, 0);
        this.bBHqyf = context.getResources().getColor(resourceId);
        this.xnFvJEz = context.getResources().getColor(resourceId2);
        this.cOkM2 = context.getResources().getColor(resourceId3);
        this.sRtu3PUY = context.getResources().getColor(resourceId4);
        typedArrayObtainStyledAttributes.recycle();
    }
}
