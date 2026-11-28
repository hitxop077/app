package com.paytm.android.chat.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.paytm.android.chat.IMpOqqn;
import com.paytm.android.chat.utils.O5Z56VT6;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class CircleProgressBar extends ProgressBar {
    public Paint.Cap aunfN;
    public float bBHqyf;
    public int cOkM2;
    public float ca3iT;
    public float dNE3s;
    public final Paint fdmP9GD;
    public final Paint gmzPK;
    public int gzG2nSGx;
    public int i2VlO;
    public String kEFka3;
    public int lw3QOa;
    public int nhkrxQ;
    public final RectF njNibPNp;
    public float pz7TsV;
    public boolean qLTwSRg;
    public int sRtu3PUY;
    public final Rect vo5p9AUA;
    public float vskcqLTQ;
    public final Paint xINpNt2d;
    public float xnFvJEz;
    public int ytgMq;
    public final Paint zYD7SXW6;
    public int zigsCJW;

    public CircleProgressBar(Context context) {
        this(context, null);
    }

    public final void aXYSYCVY(Canvas canvas) {
        if (this.i2VlO != 0) {
            float f10 = this.pz7TsV;
            canvas.drawCircle(f10, f10, this.vskcqLTQ, this.xINpNt2d);
        }
    }

    public final void dUI84(Canvas canvas) {
        canvas.drawArc(this.njNibPNp, -90.0f, 360.0f, false, this.zYD7SXW6);
        canvas.drawArc(this.njNibPNp, -90.0f, (getProgress() * 360.0f) / getMax(), true, this.gmzPK);
    }

    public final void eLbhX59K(Canvas canvas) {
        float f10 = (float) (6.283185307179586d / ((double) this.zigsCJW));
        float f11 = this.vskcqLTQ;
        float f12 = f11 - this.ca3iT;
        int progress = (int) ((getProgress() / getMax()) * this.zigsCJW);
        for (int i10 = 0; i10 < this.zigsCJW; i10++) {
            double d10 = i10 * f10;
            float fSin = this.pz7TsV + (((float) Math.sin(d10)) * f12);
            float fCos = this.pz7TsV - (((float) Math.cos(d10)) * f12);
            float fSin2 = this.pz7TsV + (((float) Math.sin(d10)) * f11);
            float fCos2 = this.pz7TsV - (((float) Math.cos(d10)) * f11);
            if (i10 < progress) {
                canvas.drawLine(fSin, fCos, fSin2, fCos2, this.gmzPK);
            } else {
                canvas.drawLine(fSin, fCos, fSin2, fCos2, this.zYD7SXW6);
            }
        }
    }

    public final void eszJ2B0a() {
        try {
            Field declaredField = ProgressBar.class.getDeclaredField("mOnlyIndeterminate");
            declaredField.setAccessible(true);
            Boolean bool = Boolean.FALSE;
            declaredField.set(this, bool);
            Field declaredField2 = ProgressBar.class.getDeclaredField("mIndeterminate");
            declaredField2.setAccessible(true);
            declaredField2.set(this, bool);
            Field declaredField3 = ProgressBar.class.getDeclaredField("mCurrentDrawable");
            declaredField3.setAccessible(true);
            declaredField3.set(this, null);
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
    }

    public int getBackgroundColor() {
        return this.i2VlO;
    }

    public Paint.Cap getCap() {
        return this.aunfN;
    }

    public int getLineCount() {
        return this.zigsCJW;
    }

    public float getLineWidth() {
        return this.ca3iT;
    }

    public int getProgressBackgroundColor() {
        return this.lw3QOa;
    }

    public int getProgressEndColor() {
        return this.sRtu3PUY;
    }

    public int getProgressStartColor() {
        return this.cOkM2;
    }

    public float getProgressStrokeWidth() {
        return this.bBHqyf;
    }

    public int getProgressTextColor() {
        return this.ytgMq;
    }

    public String getProgressTextFormatPattern() {
        return this.kEFka3;
    }

    public float getProgressTextSize() {
        return this.xnFvJEz;
    }

    public int getShader() {
        return this.gzG2nSGx;
    }

    public int getStyle() {
        return this.nhkrxQ;
    }

    public final void ivfTYNl(Canvas canvas) {
        if (this.qLTwSRg) {
            String str = String.format(this.kEFka3, Integer.valueOf(getProgress()));
            this.fdmP9GD.setTextSize(this.xnFvJEz);
            this.fdmP9GD.setColor(this.ytgMq);
            this.fdmP9GD.getTextBounds(str, 0, str.length(), this.vo5p9AUA);
            canvas.drawText(str, this.pz7TsV, this.dNE3s + (this.vo5p9AUA.height() / 2), this.fdmP9GD);
        }
    }

    public final void oZ7qYn(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, IMpOqqn.CircleProgressBar);
        this.i2VlO = typedArrayObtainStyledAttributes.getColor(IMpOqqn.CircleProgressBar_background_color, 0);
        this.qLTwSRg = typedArrayObtainStyledAttributes.getBoolean(IMpOqqn.CircleProgressBar_draw_progress_text, true);
        this.zigsCJW = typedArrayObtainStyledAttributes.getInt(IMpOqqn.CircleProgressBar_line_count, 45);
        int i10 = IMpOqqn.CircleProgressBar_progress_text_format_pattern;
        this.kEFka3 = typedArrayObtainStyledAttributes.hasValue(i10) ? typedArrayObtainStyledAttributes.getString(i10) : "%d%%";
        this.nhkrxQ = typedArrayObtainStyledAttributes.getInt(IMpOqqn.CircleProgressBar_style, 0);
        this.gzG2nSGx = typedArrayObtainStyledAttributes.getInt(IMpOqqn.CircleProgressBar_progress_shader, 0);
        int i11 = IMpOqqn.CircleProgressBar_progress_stroke_cap;
        this.aunfN = typedArrayObtainStyledAttributes.hasValue(i11) ? Paint.Cap.values()[typedArrayObtainStyledAttributes.getInt(i11, 0)] : Paint.Cap.BUTT;
        this.ca3iT = typedArrayObtainStyledAttributes.getDimensionPixelSize(IMpOqqn.CircleProgressBar_pb_line_width, O5Z56VT6.aXYSYCVY(4.0f));
        this.xnFvJEz = typedArrayObtainStyledAttributes.getDimensionPixelSize(IMpOqqn.CircleProgressBar_progress_text_size, O5Z56VT6.aXYSYCVY(11.0f));
        this.bBHqyf = typedArrayObtainStyledAttributes.getDimensionPixelSize(IMpOqqn.CircleProgressBar_progress_stroke_width, O5Z56VT6.aXYSYCVY(1.0f));
        this.cOkM2 = typedArrayObtainStyledAttributes.getColor(IMpOqqn.CircleProgressBar_progress_start_color, Color.parseColor("#fff2a670"));
        this.sRtu3PUY = typedArrayObtainStyledAttributes.getColor(IMpOqqn.CircleProgressBar_progress_end_color, Color.parseColor("#fff2a670"));
        this.ytgMq = typedArrayObtainStyledAttributes.getColor(IMpOqqn.CircleProgressBar_progress_text_color, Color.parseColor("#fff2a670"));
        this.lw3QOa = typedArrayObtainStyledAttributes.getColor(IMpOqqn.CircleProgressBar_progress_background_color, Color.parseColor("#ffe3e3e5"));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        aXYSYCVY(canvas);
        zDWsfFRp(canvas);
        ivfTYNl(canvas);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        float f10 = i10 / 2;
        this.pz7TsV = f10;
        float f11 = i11 / 2;
        this.dNE3s = f11;
        float fMin = Math.min(f10, f11);
        this.vskcqLTQ = fMin;
        RectF rectF = this.njNibPNp;
        float f12 = this.dNE3s;
        rectF.top = f12 - fMin;
        rectF.bottom = f12 + fMin;
        float f13 = this.pz7TsV;
        rectF.left = f13 - fMin;
        rectF.right = f13 + fMin;
        zPJpxWz();
        RectF rectF2 = this.njNibPNp;
        float f14 = this.bBHqyf;
        rectF2.inset(f14 / 2.0f, f14 / 2.0f);
    }

    public final void osx7Pl0E(Canvas canvas) {
        canvas.drawArc(this.njNibPNp, -90.0f, 360.0f, false, this.zYD7SXW6);
        canvas.drawArc(this.njNibPNp, -90.0f, (getProgress() * 360.0f) / getMax(), false, this.gmzPK);
    }

    public final void rjljd6i() {
        this.fdmP9GD.setTextAlign(Paint.Align.CENTER);
        this.fdmP9GD.setTextSize(this.xnFvJEz);
        this.gmzPK.setStyle(this.nhkrxQ == 1 ? Paint.Style.FILL : Paint.Style.STROKE);
        this.gmzPK.setStrokeWidth(this.bBHqyf);
        this.gmzPK.setColor(this.cOkM2);
        this.gmzPK.setStrokeCap(this.aunfN);
        this.zYD7SXW6.setStyle(this.nhkrxQ == 1 ? Paint.Style.FILL : Paint.Style.STROKE);
        this.zYD7SXW6.setStrokeWidth(this.bBHqyf);
        this.zYD7SXW6.setColor(this.lw3QOa);
        this.zYD7SXW6.setStrokeCap(this.aunfN);
        this.xINpNt2d.setStyle(Paint.Style.FILL);
        this.xINpNt2d.setColor(this.i2VlO);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.i2VlO = i10;
        this.xINpNt2d.setColor(i10);
        invalidate();
    }

    public void setCap(Paint.Cap cap) {
        this.aunfN = cap;
        this.gmzPK.setStrokeCap(cap);
        this.zYD7SXW6.setStrokeCap(cap);
        invalidate();
    }

    public void setLineCount(int i10) {
        this.zigsCJW = i10;
        invalidate();
    }

    public void setLineWidth(float f10) {
        this.ca3iT = f10;
        invalidate();
    }

    public void setProgressBackgroundColor(int i10) {
        this.lw3QOa = i10;
        this.zYD7SXW6.setColor(i10);
        invalidate();
    }

    public void setProgressEndColor(int i10) {
        this.sRtu3PUY = i10;
        zPJpxWz();
        invalidate();
    }

    public void setProgressStartColor(int i10) {
        this.cOkM2 = i10;
        zPJpxWz();
        invalidate();
    }

    public void setProgressStrokeWidth(float f10) {
        this.bBHqyf = f10;
        this.njNibPNp.inset(f10 / 2.0f, f10 / 2.0f);
        invalidate();
    }

    public void setProgressTextColor(int i10) {
        this.ytgMq = i10;
        invalidate();
    }

    public void setProgressTextFormatPattern(String str) {
        this.kEFka3 = str;
        invalidate();
    }

    public void setProgressTextSize(float f10) {
        this.xnFvJEz = f10;
        invalidate();
    }

    public void setShader(int i10) {
        this.gzG2nSGx = i10;
        zPJpxWz();
        invalidate();
    }

    public void setShowProgressText(boolean z10) {
        this.qLTwSRg = z10;
        invalidate();
    }

    public void setStyle(int i10) {
        this.nhkrxQ = i10;
        this.gmzPK.setStyle(i10 == 1 ? Paint.Style.FILL : Paint.Style.STROKE);
        this.zYD7SXW6.setStyle(this.nhkrxQ == 1 ? Paint.Style.FILL : Paint.Style.STROKE);
        invalidate();
    }

    public final void zDWsfFRp(Canvas canvas) {
        int i10 = this.nhkrxQ;
        if (i10 == 1) {
            dUI84(canvas);
        } else if (i10 != 2) {
            eLbhX59K(canvas);
        } else {
            osx7Pl0E(canvas);
        }
    }

    public final void zPJpxWz() {
        Shader linearGradient = null;
        if (this.cOkM2 == this.sRtu3PUY) {
            this.gmzPK.setShader(null);
            this.gmzPK.setColor(this.cOkM2);
            return;
        }
        int i10 = this.gzG2nSGx;
        if (i10 == 0) {
            RectF rectF = this.njNibPNp;
            float f10 = rectF.left;
            linearGradient = new LinearGradient(f10, rectF.top, f10, rectF.bottom, this.cOkM2, this.sRtu3PUY, Shader.TileMode.CLAMP);
        } else if (i10 == 1) {
            linearGradient = new RadialGradient(this.pz7TsV, this.dNE3s, this.vskcqLTQ, this.cOkM2, this.sRtu3PUY, Shader.TileMode.CLAMP);
        } else if (i10 == 2) {
            float degrees = (float) ((-90.0d) - ((this.aunfN == Paint.Cap.BUTT && this.nhkrxQ == 2) ? 0.0d : Math.toDegrees((float) (((((double) this.bBHqyf) / 3.141592653589793d) * 2.0d) / ((double) this.vskcqLTQ)))));
            linearGradient = new SweepGradient(this.pz7TsV, this.dNE3s, new int[]{this.cOkM2, this.sRtu3PUY}, new float[]{0.0f, 1.0f});
            Matrix matrix = new Matrix();
            matrix.postRotate(degrees, this.pz7TsV, this.dNE3s);
            linearGradient.setLocalMatrix(matrix);
        }
        this.gmzPK.setShader(linearGradient);
    }

    public CircleProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = new RectF();
        this.vo5p9AUA = new Rect();
        this.gmzPK = new Paint(1);
        this.zYD7SXW6 = new Paint(1);
        this.xINpNt2d = new Paint(1);
        this.fdmP9GD = new Paint(1);
        eszJ2B0a();
        oZ7qYn(context, attributeSet);
        rjljd6i();
    }
}
