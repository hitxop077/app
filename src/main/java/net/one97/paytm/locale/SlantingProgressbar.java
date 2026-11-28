package net.one97.paytm.locale;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import net.one97.paytm.NkLCk;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class SlantingProgressbar extends View {
    public String dNE3s;
    public int fdmP9GD;
    public int gmzPK;
    public String i2VlO;
    public float njNibPNp;
    public String pz7TsV;
    public float vo5p9AUA;
    public String vskcqLTQ;
    public int xINpNt2d;
    public float zYD7SXW6;

    public SlantingProgressbar(Context context) {
        super(context);
        this.njNibPNp = 0.0f;
        this.vo5p9AUA = 0.0f;
        this.gmzPK = 5;
        this.zYD7SXW6 = 0.0f;
        this.xINpNt2d = 0;
        this.vskcqLTQ = "";
        this.pz7TsV = "";
        this.dNE3s = "#fc3d39";
        this.i2VlO = "CUSTOM_TAG";
    }

    private float getProcessedProgress() {
        return (this.xINpNt2d == 99 ? getWidth() * 98 : getWidth() * this.xINpNt2d) / 100;
    }

    private int getProcessedProgressColor() {
        return this.xINpNt2d > 100 ? Color.parseColor(this.dNE3s) : Color.parseColor(this.pz7TsV);
    }

    private int getRoundedBorderColor() {
        return this.fdmP9GD;
    }

    public final void eszJ2B0a(Canvas canvas, int i10) {
        float height = getHeight();
        float width = getWidth();
        Paint paint = new Paint();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(i10);
        paint.setAntiAlias(true);
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        float f10 = height / 2.0f;
        path.lineTo(0.0f, f10);
        int i11 = this.gmzPK;
        path.quadTo(height / i11, height / i11, f10, 0.0f);
        path.lineTo(0.0f, 0.0f);
        canvas.drawPath(path, paint);
        path.reset();
        path.moveTo(0.0f, height);
        path.lineTo(f10, height);
        int i12 = this.gmzPK;
        path.quadTo(height / i12, height - (height / i12), 0.0f, f10);
        path.lineTo(0.0f, height);
        canvas.drawPath(path, paint);
        path.reset();
        path.moveTo(width, 0.0f);
        float f11 = width - f10;
        path.lineTo(f11, 0.0f);
        int i13 = this.gmzPK;
        path.quadTo(width - (height / i13), height / i13, width, f10);
        path.lineTo(width, 0.0f);
        canvas.drawPath(path, paint);
        path.reset();
        path.moveTo(width, height);
        path.lineTo(f11, height);
        int i14 = this.gmzPK;
        path.quadTo(width - (height / i14), height - (height / i14), width, f10);
        path.lineTo(width, height);
        canvas.drawPath(path, paint);
        Paint paint2 = new Paint();
        paint2.setStyle(style);
        paint2.setColor((i10 & 16777215) | 1711276032);
        canvas.drawRect(0.0f, 0.0f, 1.0f, height, paint2);
        canvas.drawRect(width - 1.0f, 0.0f, width, height, paint2);
    }

    public int getProgress() {
        return this.xINpNt2d;
    }

    public float getViewHeight() {
        return this.njNibPNp;
    }

    public float getViewWidth() {
        return this.vo5p9AUA;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.njNibPNp = getHeight();
        this.vo5p9AUA = getWidth();
        this.zYD7SXW6 = getProcessedProgress();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Color.parseColor(this.vskcqLTQ));
        canvas.drawPaint(paint);
        paint.setColor(getProcessedProgressColor());
        paint.setAntiAlias(true);
        canvas.drawRect(0.0f, 0.0f, this.zYD7SXW6, this.njNibPNp, paint);
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        path.moveTo(this.zYD7SXW6, 0.0f);
        path.lineTo(this.zYD7SXW6 + this.njNibPNp, 0.0f);
        path.lineTo(this.zYD7SXW6, this.njNibPNp);
        path.close();
        canvas.drawPath(path, paint);
        eszJ2B0a(canvas, getRoundedBorderColor());
    }

    public void setBackgroundColor(String str) {
        if (TextUtils.isEmpty(str)) {
            this.vskcqLTQ = "#CBF1FD";
        } else {
            this.vskcqLTQ = str;
        }
    }

    public void setBorderRadius(int i10) {
        this.gmzPK = i10;
    }

    public void setProgress(int i10) {
        if (i10 >= 0) {
            this.xINpNt2d = i10;
            invalidate();
        }
    }

    public void setProgressColor(String str) {
        if (TextUtils.isEmpty(str)) {
            this.pz7TsV = "#00b9f5";
        } else {
            this.pz7TsV = str;
        }
    }

    public void setRoundedBorderColor(int i10) {
        if (i10 == 0) {
            this.fdmP9GD = getResources().getColor(R.color.white);
        } else {
            this.fdmP9GD = i10;
        }
    }

    public void setSlantingProgressFullColor(String str) {
        if (TextUtils.isEmpty(this.dNE3s)) {
            this.dNE3s = "#fc3d39";
        }
    }

    public void setViewHeight(float f10) {
        this.njNibPNp = f10;
    }

    public void setViewWidth(float f10) {
        this.vo5p9AUA = f10;
    }

    public SlantingProgressbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = 0.0f;
        this.vo5p9AUA = 0.0f;
        this.gmzPK = 5;
        this.zYD7SXW6 = 0.0f;
        this.xINpNt2d = 0;
        this.vskcqLTQ = "";
        this.pz7TsV = "";
        this.dNE3s = "#fc3d39";
        this.i2VlO = "CUSTOM_TAG";
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, NkLCk.SlantingProgressBarLocale, 0, 0);
        try {
            setProgress(typedArrayObtainStyledAttributes.getInt(3, 0));
            setBackgroundColor(typedArrayObtainStyledAttributes.getString(2));
            setBorderRadius(typedArrayObtainStyledAttributes.getInt(1, 20));
            setRoundedBorderColor(typedArrayObtainStyledAttributes.getInt(0, 0));
            setProgressColor(typedArrayObtainStyledAttributes.getString(4));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
