package com.jackpocket.scratchoff.views;

import L1.XbU7b;
import O1.MY3jR;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ScratchableLinearLayout extends LinearLayout implements MY3jR {
    public final XbU7b njNibPNp;

    public ScratchableLinearLayout(Context context) {
        super(context);
        this.njNibPNp = eszJ2B0a();
    }

    public XbU7b eszJ2B0a() {
        return new XbU7b(this);
    }

    @Override // O1.MY3jR
    public XbU7b getScratchoffController() {
        return this.njNibPNp;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.njNibPNp.q1ORKN(canvas);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        this.njNibPNp.fk0tr(parcelable);
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return this.njNibPNp.bsO5Vo(super.onSaveInstanceState());
    }

    public ScratchableLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = eszJ2B0a();
    }

    public ScratchableLinearLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = eszJ2B0a();
    }
}
