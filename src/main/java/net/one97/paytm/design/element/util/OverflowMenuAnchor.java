package net.one97.paytm.design.element.util;

import Kc.Bv3FS;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class OverflowMenuAnchor extends View {
    public float dNE3s;
    public PointF fdmP9GD;
    public Paint gmzPK;
    public int njNibPNp;
    public int pz7TsV;
    public int vo5p9AUA;
    public Path vskcqLTQ;
    public PointF xINpNt2d;
    public PointF zYD7SXW6;

    public OverflowMenuAnchor(Context context) {
        super(context);
        this.pz7TsV = -1;
        this.dNE3s = 0.0f;
        aXYSYCVY(context, null, 0);
    }

    public final void aXYSYCVY(Context context, AttributeSet attributeSet, int i10) {
        this.dNE3s *= context.getResources().getDisplayMetrics().density;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, Bv3FS.OverflowMenuAnchor, i10, 0);
        this.pz7TsV = typedArrayObtainStyledAttributes.getColor(Bv3FS.OverflowMenuAnchor_anchorColor, this.pz7TsV);
        typedArrayObtainStyledAttributes.recycle();
        this.zYD7SXW6 = new PointF();
        this.xINpNt2d = new PointF();
        this.fdmP9GD = new PointF();
        this.vskcqLTQ = new Path();
        Paint paint = new Paint(1);
        this.gmzPK = paint;
        paint.setStyle(Paint.Style.FILL);
        this.gmzPK.setColor(this.pz7TsV);
    }

    public final float eszJ2B0a(int i10, float f10) {
        return i10 != 0 ? i10 : f10;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i10;
        super.onDraw(canvas);
        if (this.vo5p9AUA <= 0 || (i10 = this.njNibPNp) <= 0) {
            return;
        }
        PointF pointF = this.zYD7SXW6;
        pointF.x = i10 / 2.0f;
        pointF.y = eszJ2B0a(getPaddingTop(), this.dNE3s);
        this.xINpNt2d.x = eszJ2B0a(getPaddingLeft(), this.dNE3s);
        this.xINpNt2d.y = this.vo5p9AUA - eszJ2B0a(getPaddingBottom(), this.dNE3s);
        this.fdmP9GD.x = this.njNibPNp - eszJ2B0a(getPaddingRight(), this.dNE3s);
        this.fdmP9GD.y = this.xINpNt2d.y;
        this.vskcqLTQ.reset();
        Path path = this.vskcqLTQ;
        PointF pointF2 = this.zYD7SXW6;
        path.moveTo(pointF2.x, pointF2.y);
        Path path2 = this.vskcqLTQ;
        PointF pointF3 = this.xINpNt2d;
        path2.lineTo(pointF3.x, pointF3.y);
        Path path3 = this.vskcqLTQ;
        PointF pointF4 = this.fdmP9GD;
        path3.lineTo(pointF4.x, pointF4.y);
        Path path4 = this.vskcqLTQ;
        PointF pointF5 = this.zYD7SXW6;
        path4.lineTo(pointF5.x, pointF5.y);
        this.vskcqLTQ.close();
        canvas.drawPath(this.vskcqLTQ, this.gmzPK);
        this.vskcqLTQ.reset();
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        this.vo5p9AUA = View.getDefaultSize(getSuggestedMinimumHeight(), i11);
        int defaultSize = View.getDefaultSize(getSuggestedMinimumWidth(), i10);
        this.njNibPNp = defaultSize;
        setMeasuredDimension(defaultSize, this.vo5p9AUA);
    }

    public void setAnchorColor(int i10) {
        this.gmzPK.setColor(i10);
        invalidate();
    }

    public OverflowMenuAnchor(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.pz7TsV = -1;
        this.dNE3s = 0.0f;
        aXYSYCVY(context, attributeSet, 0);
    }

    public OverflowMenuAnchor(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.pz7TsV = -1;
        this.dNE3s = 0.0f;
        aXYSYCVY(context, attributeSet, i10);
    }
}
