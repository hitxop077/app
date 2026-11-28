package com.google.android.material.circularreveal.coordinatorlayout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.circularreveal.AAnYcst;
import com.google.android.material.circularreveal.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class CircularRevealCoordinatorLayout extends CoordinatorLayout implements RFQ3AA8 {
    public final AAnYcst njNibPNp;

    public CircularRevealCoordinatorLayout(Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.circularreveal.AAnYcst.MY3jR
    public void aXYSYCVY(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        AAnYcst aAnYcst = this.njNibPNp;
        if (aAnYcst != null) {
            aAnYcst.eLbhX59K(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Override // com.google.android.material.circularreveal.AAnYcst.MY3jR
    public boolean eLbhX59K() {
        return super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.RFQ3AA8
    public void eszJ2B0a() {
        this.njNibPNp.aXYSYCVY();
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.njNibPNp.ivfTYNl();
    }

    @Override // com.google.android.material.circularreveal.RFQ3AA8
    public int getCircularRevealScrimColor() {
        return this.njNibPNp.osx7Pl0E();
    }

    @Override // com.google.android.material.circularreveal.RFQ3AA8
    public RFQ3AA8.N1vNRFSd getRevealInfo() {
        return this.njNibPNp.oZ7qYn();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        AAnYcst aAnYcst = this.njNibPNp;
        return aAnYcst != null ? aAnYcst.zPJpxWz() : super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.RFQ3AA8
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.njNibPNp.qLLw0g(drawable);
    }

    @Override // com.google.android.material.circularreveal.RFQ3AA8
    public void setCircularRevealScrimColor(int i10) {
        this.njNibPNp.q1ORKN(i10);
    }

    @Override // com.google.android.material.circularreveal.RFQ3AA8
    public void setRevealInfo(RFQ3AA8.N1vNRFSd n1vNRFSd) {
        this.njNibPNp.uTIfLNK0(n1vNRFSd);
    }

    @Override // com.google.android.material.circularreveal.RFQ3AA8
    public void zDWsfFRp() {
        this.njNibPNp.eszJ2B0a();
    }

    public CircularRevealCoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = new AAnYcst(this);
    }
}
