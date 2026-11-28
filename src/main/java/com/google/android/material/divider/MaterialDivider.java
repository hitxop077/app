package com.google.android.material.divider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.B7egvu;
import com.google.android.material.internal.IMpOqqn;
import fc6oya3h.RFQ3AA8;
import g13xi.Bv3FS;
import g13xi.N1vNRFSd;
import g13xi.VVpVRy;
import q2br1ibc.HicDZW;
import v8wlk89.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MaterialDivider extends View {
    public static final int fdmP9GD = Bv3FS.Widget_MaterialComponents_MaterialDivider;
    public int gmzPK;
    public final HicDZW njNibPNp;
    public int vo5p9AUA;
    public int xINpNt2d;
    public int zYD7SXW6;

    public MaterialDivider(Context context) {
        this(context, null);
    }

    public int getDividerColor() {
        return this.gmzPK;
    }

    public int getDividerInsetEnd() {
        return this.xINpNt2d;
    }

    public int getDividerInsetStart() {
        return this.zYD7SXW6;
    }

    public int getDividerThickness() {
        return this.vo5p9AUA;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        int i10;
        super.onDraw(canvas);
        boolean z10 = B7egvu.mK94T(this) == 1;
        int i11 = z10 ? this.xINpNt2d : this.zYD7SXW6;
        if (z10) {
            width = getWidth();
            i10 = this.zYD7SXW6;
        } else {
            width = getWidth();
            i10 = this.xINpNt2d;
        }
        this.njNibPNp.setBounds(i11, 0, width - i10, getBottom() - getTop());
        this.njNibPNp.draw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i12 = this.vo5p9AUA;
            if (i12 > 0 && measuredHeight != i12) {
                measuredHeight = i12;
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    public void setDividerColor(int i10) {
        if (this.gmzPK != i10) {
            this.gmzPK = i10;
            this.njNibPNp.oqgjooY(ColorStateList.valueOf(i10));
            invalidate();
        }
    }

    public void setDividerColorResource(int i10) {
        setDividerColor(RFQ3AA8.eLbhX59K(getContext(), i10));
    }

    public void setDividerInsetEnd(int i10) {
        this.xINpNt2d = i10;
    }

    public void setDividerInsetEndResource(int i10) {
        setDividerInsetEnd(getContext().getResources().getDimensionPixelOffset(i10));
    }

    public void setDividerInsetStart(int i10) {
        this.zYD7SXW6 = i10;
    }

    public void setDividerInsetStartResource(int i10) {
        setDividerInsetStart(getContext().getResources().getDimensionPixelOffset(i10));
    }

    public void setDividerThickness(int i10) {
        if (this.vo5p9AUA != i10) {
            this.vo5p9AUA = i10;
            requestLayout();
        }
    }

    public void setDividerThicknessResource(int i10) {
        setDividerThickness(getContext().getResources().getDimensionPixelSize(i10));
    }

    public MaterialDivider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.materialDividerStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialDivider(Context context, AttributeSet attributeSet, int i10) {
        int i11 = fdmP9GD;
        super(MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        this.njNibPNp = new HicDZW();
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context2, attributeSet, VVpVRy.MaterialDivider, i10, i11, new int[0]);
        this.vo5p9AUA = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.MaterialDivider_dividerThickness, getResources().getDimensionPixelSize(N1vNRFSd.material_divider_thickness));
        this.zYD7SXW6 = typedArrayRjljd6i.getDimensionPixelOffset(VVpVRy.MaterialDivider_dividerInsetStart, 0);
        this.xINpNt2d = typedArrayRjljd6i.getDimensionPixelOffset(VVpVRy.MaterialDivider_dividerInsetEnd, 0);
        setDividerColor(qphrm.RFQ3AA8.eszJ2B0a(context2, typedArrayRjljd6i, VVpVRy.MaterialDivider_dividerColor).getDefaultColor());
        typedArrayRjljd6i.recycle();
    }
}
