package com.google.android.material.circularreveal.cardview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.circularreveal.AAnYcst;
import com.google.android.material.circularreveal.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class CircularRevealCardView extends MaterialCardView implements RFQ3AA8 {
    public final AAnYcst lw3QOa;

    public CircularRevealCardView(Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.circularreveal.AAnYcst.MY3jR
    public void aXYSYCVY(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        AAnYcst aAnYcst = this.lw3QOa;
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
        this.lw3QOa.aXYSYCVY();
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.lw3QOa.ivfTYNl();
    }

    @Override // com.google.android.material.circularreveal.RFQ3AA8
    public int getCircularRevealScrimColor() {
        return this.lw3QOa.osx7Pl0E();
    }

    @Override // com.google.android.material.circularreveal.RFQ3AA8
    public RFQ3AA8.N1vNRFSd getRevealInfo() {
        return this.lw3QOa.oZ7qYn();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        AAnYcst aAnYcst = this.lw3QOa;
        return aAnYcst != null ? aAnYcst.zPJpxWz() : super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.RFQ3AA8
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.lw3QOa.qLLw0g(drawable);
    }

    @Override // com.google.android.material.circularreveal.RFQ3AA8
    public void setCircularRevealScrimColor(int i10) {
        this.lw3QOa.q1ORKN(i10);
    }

    @Override // com.google.android.material.circularreveal.RFQ3AA8
    public void setRevealInfo(RFQ3AA8.N1vNRFSd n1vNRFSd) {
        this.lw3QOa.uTIfLNK0(n1vNRFSd);
    }

    @Override // com.google.android.material.circularreveal.RFQ3AA8
    public void zDWsfFRp() {
        this.lw3QOa.eszJ2B0a();
    }

    public CircularRevealCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.lw3QOa = new AAnYcst(this);
    }
}
