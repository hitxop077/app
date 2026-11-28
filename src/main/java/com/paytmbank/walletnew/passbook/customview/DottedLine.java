package com.paytmbank.walletnew.passbook.customview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class DottedLine extends View {
    public Paint njNibPNp;
    public int vo5p9AUA;

    public DottedLine(Context context) {
        super(context);
        this.vo5p9AUA = -3355444;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.njNibPNp == null) {
            Paint paint = new Paint();
            this.njNibPNp = paint;
            paint.setColor(this.vo5p9AUA);
            this.njNibPNp.setStrokeWidth(getWidth());
            this.njNibPNp.setPathEffect(new DashPathEffect(new float[]{20.0f, 7.0f}, 0.0f));
        }
        canvas.drawLine(0.0f, 0.0f, 0.0f, getHeight(), this.njNibPNp);
    }

    public void setColor(int i10) {
        this.vo5p9AUA = i10;
        invalidate();
    }

    public DottedLine(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.vo5p9AUA = -3355444;
    }

    public DottedLine(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.vo5p9AUA = -3355444;
    }
}
