package easypay.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Editable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import fc6oya3h.RFQ3AA8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import qu.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class PinEntryEditText extends AppCompatEditText {
    public float bBHqyf;
    public float cOkM2;
    public long ca3iT;
    public Paint dNE3s;
    public int fdmP9GD;
    public int gmzPK;
    public long i2VlO;
    public float lw3QOa;
    public int njNibPNp;
    public Paint pz7TsV;
    public int sRtu3PUY;
    public int vo5p9AUA;
    public Paint vskcqLTQ;
    public float xINpNt2d;
    public boolean xnFvJEz;
    public Paint ytgMq;
    public int zYD7SXW6;
    public boolean zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
    }

    public PinEntryEditText(Context context) {
        super(context);
        this.bBHqyf = 4.0f;
        zDWsfFRp();
    }

    private final int aXYSYCVY(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? i10 : size;
        }
        return Math.min(i10, size);
    }

    private final float getDefaultDistanceInBetween() {
        return this.zYD7SXW6 / (this.gmzPK - 1);
    }

    private final void rjljd6i() {
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.gmzPK)});
    }

    private void setCornerRadius(float f10) {
        this.bBHqyf = f10;
        invalidate();
    }

    private void zDWsfFRp() {
        this.njNibPNp = (int) eszJ2B0a(62.0f);
        this.gmzPK = 6;
        this.xINpNt2d = eszJ2B0a(1.0f);
        this.fdmP9GD = RFQ3AA8.eLbhX59K(getContext(), qu.MY3jR.blue_00ade6);
        this.vskcqLTQ = new Paint();
        this.pz7TsV = new Paint();
        this.i2VlO = -1L;
        this.zigsCJW = true;
        this.ca3iT = 500L;
        this.cOkM2 = this.xINpNt2d;
        this.ytgMq = new Paint();
        rjljd6i();
        setMaxLines(1);
        this.vskcqLTQ.setColor(RFQ3AA8.eLbhX59K(getContext(), qu.MY3jR.black));
        this.vskcqLTQ.setTextSize(getTextSize());
        this.vskcqLTQ.setTextAlign(Paint.Align.CENTER);
        this.vskcqLTQ.setStyle(Paint.Style.FILL);
        Paint paint = new Paint();
        this.pz7TsV = paint;
        paint.setColor(this.fdmP9GD);
        this.pz7TsV.setStrokeWidth(getCursorThickness());
        Paint paint2 = new Paint();
        this.dNE3s = paint2;
        paint2.setColor(this.fdmP9GD);
        this.dNE3s.setStrokeWidth(3.0f);
        Paint paint3 = this.dNE3s;
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        this.ytgMq.setStyle(style);
        this.ytgMq.setStrokeWidth(1.0f);
        this.ytgMq.setColor(getResources().getColor(qu.MY3jR.gray));
        this.lw3QOa = eszJ2B0a(5.0f);
    }

    public final void dUI84(AttributeSet attributeSet) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, XbU7b.PinEntryEditText, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…rePinEntryEditText, 0, 0)");
        try {
            setNumberOfFields(typedArrayObtainStyledAttributes.getInt(XbU7b.PinEntryEditText_noOfFields, this.gmzPK));
            setCustomBackground(typedArrayObtainStyledAttributes.getBoolean(XbU7b.PinEntryEditText_isCustomBackground, false));
            setCornerRadius(typedArrayObtainStyledAttributes.getDimension(XbU7b.PinEntryEditText_cornerRadius, this.bBHqyf));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final Character eLbhX59K(int i10) {
        Editable text = getText();
        if (text != null) {
            return StringsKt.getOrNull(text, i10);
        }
        return null;
    }

    public final float eszJ2B0a(float f10) {
        return f10 * Resources.getSystem().getDisplayMetrics().density;
    }

    public final int getCursorPaintColor() {
        return this.fdmP9GD;
    }

    public final float getCursorThickness() {
        float f10 = this.xINpNt2d;
        return f10 + (0.7f * f10);
    }

    public final int getFieldBgColor() {
        return this.sRtu3PUY;
    }

    public final Paint getFieldBgPaint() {
        return this.ytgMq;
    }

    public final float getLineThickness() {
        return this.xINpNt2d;
    }

    public final int getNumberOfFields() {
        return this.gmzPK;
    }

    public final MY3jR getOnTextCompleteListener() {
        return null;
    }

    public final void ivfTYNl(Canvas canvas, float f10, float f11, float f12, float f13, Paint paint) {
        if (this.bBHqyf > 0.0f) {
            if (canvas != null) {
                canvas.drawRoundRect(f10, f11, f12, f13, 15.0f, 15.0f, paint);
            }
        } else if (canvas != null) {
            canvas.drawRoundRect(new RectF(f10, f11, f12, f13), 15.0f, 15.0f, paint);
        }
    }

    public final int oZ7qYn(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? i10 : size;
        }
        return Math.min(i10, size);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        PinEntryEditText pinEntryEditText = this;
        int i10 = pinEntryEditText.gmzPK;
        int i11 = 0;
        while (i11 < i10) {
            int i12 = pinEntryEditText.zYD7SXW6 * i11;
            float defaultDistanceInBetween = pinEntryEditText.getDefaultDistanceInBetween() / 2.0f;
            float f10 = i12 + defaultDistanceInBetween;
            float f11 = ((i12 + pinEntryEditText.zYD7SXW6) - defaultDistanceInBetween) - 5.0f;
            float f12 = (f11 - f10) / 2.0f;
            float height = (pinEntryEditText.getHeight() / 2) - f12;
            float height2 = (pinEntryEditText.getHeight() / 2) + f12;
            float f13 = f12 + f10;
            float textSize = ((height2 - height) / 2.0f) + height + (pinEntryEditText.vskcqLTQ.getTextSize() / 4.0f);
            Character chELbhX59K = pinEntryEditText.eLbhX59K(i11);
            pinEntryEditText.ivfTYNl(canvas, f10, height, f11, height2, pinEntryEditText.ytgMq);
            if (chELbhX59K != null && canvas != null) {
                canvas.drawText(String.valueOf(chELbhX59K), f13, textSize + 10.0f, pinEntryEditText.vskcqLTQ);
            }
            if (pinEntryEditText.hasFocus()) {
                Editable text = pinEntryEditText.getText();
                if (i11 == (text != null ? text.length() : 0)) {
                    float f14 = pinEntryEditText.lw3QOa;
                    pinEntryEditText.osx7Pl0E(canvas, f13, height + f14 + 1.0f, (height2 - f14) - 1.0f, pinEntryEditText.pz7TsV);
                    pinEntryEditText.zPJpxWz(canvas, f10, height, f11, height2, pinEntryEditText.dNE3s);
                }
            }
            i11++;
            pinEntryEditText = this;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        int iOZ7qYn = oZ7qYn(this.njNibPNp * this.gmzPK, i10);
        int i12 = iOZ7qYn / this.gmzPK;
        this.zYD7SXW6 = i12;
        setMeasuredDimension(iOZ7qYn, aXYSYCVY(i12, i11));
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int i10, int i11) {
        super.onSelectionChanged(i10, i11);
        Editable text = getText();
        if (text != null) {
            setSelection(text.length());
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        this.vo5p9AUA = charSequence != null ? charSequence.length() : 0;
        if (charSequence != null) {
            charSequence.length();
        }
    }

    public final void osx7Pl0E(Canvas canvas, float f10, float f11, float f12, Paint paint) {
        if (System.currentTimeMillis() - this.i2VlO > 500) {
            this.zigsCJW = true;
            this.i2VlO = System.currentTimeMillis();
        }
        if (this.zigsCJW && canvas != null) {
            canvas.drawLine(f10, f11 + 5.0f, f10, f12 - 5.0f, paint);
        }
        postInvalidateDelayed(this.ca3iT);
    }

    public final void setCursorPaintColor(int i10) {
        this.fdmP9GD = i10;
        this.pz7TsV.setColor(i10);
        invalidate();
    }

    public final void setCursorThickness(float f10) {
        this.cOkM2 = f10;
    }

    public void setCustomBackground(boolean z10) {
        if (!z10) {
            setBackgroundResource(qu.MY3jR.white);
        }
        this.xnFvJEz = z10;
    }

    public final void setFieldBgColor(int i10) {
        this.sRtu3PUY = i10;
        this.ytgMq.setStrokeWidth(1.0f);
        invalidate();
    }

    public final void setFieldBgPaint(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<set-?>");
        this.ytgMq = paint;
    }

    public final void setLineThickness(float f10) {
        this.xINpNt2d = f10;
        this.pz7TsV.setStrokeWidth(getCursorThickness());
        invalidate();
    }

    public final void setNumberOfFields(int i10) {
        this.gmzPK = i10;
        rjljd6i();
        invalidate();
    }

    public final void zPJpxWz(Canvas canvas, float f10, float f11, float f12, float f13, Paint paint) {
        if (System.currentTimeMillis() - this.i2VlO > 500) {
            this.zigsCJW = true;
            this.i2VlO = System.currentTimeMillis();
        }
        if (this.zigsCJW && canvas != null) {
            ivfTYNl(canvas, f10, f11, f12, f13, paint);
        }
        postInvalidateDelayed(this.ca3iT);
    }

    public PinEntryEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.bBHqyf = 4.0f;
        zDWsfFRp();
        dUI84(attributeSet);
    }

    public PinEntryEditText(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.bBHqyf = 4.0f;
        zDWsfFRp();
        dUI84(attributeSet);
    }

    public final void setOnTextCompleteListener(MY3jR mY3jR) {
    }
}
