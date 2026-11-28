package com.google.android.material.carousel;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.google.android.material.carousel.MaskableFrameLayout;
import q2br1ibc.Gyx10a;
import q2br1ibc.LNd998w;
import q2br1ibc.NUIvmoc;
import q2br1ibc.SFMiYa;
import y5za1.Lx1jI;
import y5za1.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MaskableFrameLayout extends FrameLayout implements W7Cnq5, Gyx10a {
    public SFMiYa gmzPK;
    public float njNibPNp;
    public final RectF vo5p9AUA;
    public Boolean xINpNt2d;
    public final NUIvmoc zYD7SXW6;

    public MaskableFrameLayout(Context context) {
        this(context, null);
    }

    public static /* synthetic */ LNd998w eszJ2B0a(LNd998w lNd998w) {
        return lNd998w instanceof q2br1ibc.MY3jR ? q2br1ibc.RFQ3AA8.aXYSYCVY((q2br1ibc.MY3jR) lNd998w) : lNd998w;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.zYD7SXW6.ivfTYNl(canvas, new wbuavrfk.MY3jR.InterfaceC2314MY3jR() { // from class: y5za1.HicDZW
            @Override // wbuavrfk.MY3jR.InterfaceC2314MY3jR
            public final void eszJ2B0a(Canvas canvas2) {
                super/*android.view.View*/.dispatchDraw(canvas2);
            }
        });
    }

    public final void eLbhX59K() {
        this.zYD7SXW6.osx7Pl0E(this, this.vo5p9AUA);
    }

    @Override // android.view.View
    public void getFocusedRect(Rect rect) {
        RectF rectF = this.vo5p9AUA;
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    public RectF getMaskRectF() {
        return this.vo5p9AUA;
    }

    @Deprecated
    public float getMaskXPercentage() {
        return this.njNibPNp;
    }

    public SFMiYa getShapeAppearanceModel() {
        return this.gmzPK;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Boolean bool = this.xINpNt2d;
        if (bool != null) {
            this.zYD7SXW6.oZ7qYn(this, bool.booleanValue());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.xINpNt2d = Boolean.valueOf(this.zYD7SXW6.eLbhX59K());
        this.zYD7SXW6.oZ7qYn(this, true);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.njNibPNp != -1.0f) {
            zDWsfFRp();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.vo5p9AUA.isEmpty() && motionEvent.getAction() == 0) {
            if (!this.vo5p9AUA.contains(motionEvent.getX(), motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setForceCompatClipping(boolean z10) {
        this.zYD7SXW6.oZ7qYn(this, z10);
    }

    @Override // y5za1.W7Cnq5
    public void setMaskRectF(RectF rectF) {
        this.vo5p9AUA.set(rectF);
        eLbhX59K();
    }

    @Deprecated
    public void setMaskXPercentage(float f10) {
        float fAXYSYCVY = znp7wap.MY3jR.aXYSYCVY(f10, 0.0f, 1.0f);
        if (this.njNibPNp != fAXYSYCVY) {
            this.njNibPNp = fAXYSYCVY;
            zDWsfFRp();
        }
    }

    @Override // q2br1ibc.Gyx10a
    public void setShapeAppearanceModel(SFMiYa sFMiYa) {
        SFMiYa sFMiYaEImdmIyv = sFMiYa.eImdmIyv(new SFMiYa.RFQ3AA8() { // from class: y5za1.GU39Hcg
            @Override // q2br1ibc.SFMiYa.RFQ3AA8
            public final q2br1ibc.LNd998w eszJ2B0a(q2br1ibc.LNd998w lNd998w) {
                return MaskableFrameLayout.eszJ2B0a(lNd998w);
            }
        });
        this.gmzPK = sFMiYaEImdmIyv;
        this.zYD7SXW6.dUI84(this, sFMiYaEImdmIyv);
    }

    public final void zDWsfFRp() {
        if (this.njNibPNp != -1.0f) {
            float fAXYSYCVY = dkax3h0.MY3jR.aXYSYCVY(0.0f, getWidth() / 2.0f, 0.0f, 1.0f, this.njNibPNp);
            setMaskRectF(new RectF(fAXYSYCVY, 0.0f, getWidth() - fAXYSYCVY, getHeight()));
        }
    }

    public MaskableFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaskableFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = -1.0f;
        this.vo5p9AUA = new RectF();
        this.zYD7SXW6 = NUIvmoc.eszJ2B0a(this);
        this.xINpNt2d = null;
        setShapeAppearanceModel(SFMiYa.osx7Pl0E(context, attributeSet, i10, 0, 0).uTIfLNK0());
    }

    public void setOnMaskChangedListener(Lx1jI lx1jI) {
    }
}
