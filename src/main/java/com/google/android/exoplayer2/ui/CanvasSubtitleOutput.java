package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
final class CanvasSubtitleOutput extends View implements SubtitleView.MY3jR {
    public float fdmP9GD;
    public int gmzPK;
    public final List njNibPNp;
    public List vo5p9AUA;
    public AAnYcst xINpNt2d;
    public float zYD7SXW6;

    public CanvasSubtitleOutput(Context context) {
        this(context, null);
    }

    public static ce98vs.AAnYcst aXYSYCVY(ce98vs.AAnYcst aAnYcst) {
        ce98vs.AAnYcst.C0786AAnYcst c0786AAnYcstMTWLV = aAnYcst.aXYSYCVY().qLLw0g(-3.4028235E38f).q1ORKN(Integer.MIN_VALUE).mTWLV(null);
        if (aAnYcst.fdmP9GD == 0) {
            c0786AAnYcstMTWLV.oZ7qYn(1.0f - aAnYcst.xINpNt2d, 0);
        } else {
            c0786AAnYcstMTWLV.oZ7qYn((-aAnYcst.xINpNt2d) - 1.0f, 1);
        }
        int i10 = aAnYcst.vskcqLTQ;
        if (i10 == 0) {
            c0786AAnYcstMTWLV.rjljd6i(2);
        } else if (i10 == 2) {
            c0786AAnYcstMTWLV.rjljd6i(0);
        }
        return c0786AAnYcstMTWLV.eszJ2B0a();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List list = this.vo5p9AUA;
        if (list.isEmpty()) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i10 = paddingBottom - paddingTop;
        float fOsx7Pl0E = ZQB7k.osx7Pl0E(this.gmzPK, this.zYD7SXW6, height, i10);
        if (fOsx7Pl0E <= 0.0f) {
            return;
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            ce98vs.AAnYcst aAnYcstAXYSYCVY = (ce98vs.AAnYcst) list.get(i11);
            if (aAnYcstAXYSYCVY.sRtu3PUY != Integer.MIN_VALUE) {
                aAnYcstAXYSYCVY = aXYSYCVY(aAnYcstAXYSYCVY);
            }
            ((Kuh1mAB7) this.njNibPNp.get(i11)).aXYSYCVY(aAnYcstAXYSYCVY, this.xINpNt2d, fOsx7Pl0E, ZQB7k.osx7Pl0E(aAnYcstAXYSYCVY.xnFvJEz, aAnYcstAXYSYCVY.cOkM2, height, i10), this.fdmP9GD, canvas, paddingLeft, paddingTop, width, paddingBottom);
        }
    }

    @Override // com.google.android.exoplayer2.ui.SubtitleView.MY3jR
    public void eszJ2B0a(List list, AAnYcst aAnYcst, float f10, int i10, float f11) {
        this.vo5p9AUA = list;
        this.xINpNt2d = aAnYcst;
        this.zYD7SXW6 = f10;
        this.gmzPK = i10;
        this.fdmP9GD = f11;
        while (this.njNibPNp.size() < list.size()) {
            this.njNibPNp.add(new Kuh1mAB7(getContext()));
        }
        invalidate();
    }

    public CanvasSubtitleOutput(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = new ArrayList();
        this.vo5p9AUA = Collections.EMPTY_LIST;
        this.gmzPK = 0;
        this.zYD7SXW6 = 0.0533f;
        this.xINpNt2d = AAnYcst.dUI84;
        this.fdmP9GD = 0.08f;
    }
}
