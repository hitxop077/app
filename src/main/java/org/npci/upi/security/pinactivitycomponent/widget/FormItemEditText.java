package org.npci.upi.security.pinactivitycomponent.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.B7egvu;
import java.util.Locale;
import java.util.Objects;
import org.npci.upi.security.pinactivitycomponent.o000Oo0;
import p497q7.SFMiYa;
import phbrmr.MY3jR;
import wavr5b6k.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class FormItemEditText extends AppCompatEditText {
    public RectF[] OooO;
    public String OooO00o;
    public StringBuilder OooO0O0;
    public float OooO0OO;
    public int OooO0Oo;
    public float OooO0o;
    public float OooO0o0;
    public float OooO0oO;
    public int OooO0oo;
    public Paint OooOO0;
    public Paint OooOO0O;
    public Paint OooOO0o;
    public final Rect OooOOO;
    public Drawable OooOOO0;
    public boolean OooOOOO;
    public boolean OooOOOo;
    public boolean OooOOo;
    public int OooOOo0;
    public View.OnClickListener OooOOoo;
    public float OooOo;
    public Paint OooOo0;
    public boolean OooOo00;
    public Paint OooOo0O;
    public Paint OooOo0o;
    public boolean OooOoO;
    public float OooOoO0;
    public boolean OooOoOO;
    public final int[] OooOoo;
    public final int[][] OooOoo0;
    public ColorStateList OooOooO;

    public FormItemEditText(Context context) {
        super(context);
        this.OooO00o = null;
        this.OooO0O0 = null;
        this.OooO0OO = 5.0f;
        this.OooO0Oo = 0;
        this.OooO0o = 4.0f;
        this.OooO0oO = 8.0f;
        this.OooO0oo = 6;
        this.OooOOO = new Rect();
        this.OooOOOO = false;
        this.OooOOOo = false;
        this.OooOOo0 = 0;
        this.OooOOo = false;
        this.OooOo0 = new Paint(1);
        this.OooOo0O = new Paint(1);
        this.OooOo0o = new Paint(1);
        this.OooOo = 1.0f;
        this.OooOoO0 = 2.0f;
        this.OooOoO = false;
        this.OooOoOO = false;
        int[][] iArr = {new int[]{R.attr.state_selected}, new int[]{R.attr.state_active}, new int[]{R.attr.state_focused}, new int[]{-16842908}};
        this.OooOoo0 = iArr;
        int[] iArr2 = {-16711936, -65536, SFMiYa.QR_KEY_BLACK, -7829368};
        this.OooOoo = iArr2;
        this.OooOooO = new ColorStateList(iArr, iArr2);
    }

    private Paint getErrorPaint() {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Color.rgb(204, 99, 64));
        return paint;
    }

    private StringBuilder getMaskChars() {
        if (this.OooO0O0 == null) {
            this.OooO0O0 = new StringBuilder();
        }
        Editable text = getText();
        Objects.requireNonNull(text);
        int length = text.length();
        while (this.OooO0O0.length() != length) {
            if (this.OooO0O0.length() < length) {
                this.OooO0O0.append(this.OooO00o);
            } else {
                StringBuilder sb2 = this.OooO0O0;
                sb2.deleteCharAt(sb2.length() - 1);
            }
        }
        return this.OooO0O0;
    }

    public final void OooO00o(Context context, AttributeSet attributeSet) {
        this.OooOo = OooO00o(this.OooOo);
        this.OooOoO0 = OooO00o(this.OooOoO0);
        this.OooO0oO = OooO00o(this.OooO0oO);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText, 0, 0);
        try {
            TypedValue typedValue = new TypedValue();
            this.OooOOo0 = typedArrayObtainStyledAttributes.getInt(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinShapeType, 0);
            typedArrayObtainStyledAttributes.getValue(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinAnimationType, typedValue);
            this.OooO0Oo = typedValue.data;
            this.OooO00o = typedArrayObtainStyledAttributes.getString(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinCharacterMask);
            this.OooOo = typedArrayObtainStyledAttributes.getDimension(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinLineStroke, this.OooOo);
            this.OooOoO0 = typedArrayObtainStyledAttributes.getDimension(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinLineStrokeSelected, this.OooOoO0);
            this.OooOo00 = typedArrayObtainStyledAttributes.getBoolean(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinLineStrokeCentered, false);
            this.OooO0oO = typedArrayObtainStyledAttributes.getDimension(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinTextBottomPadding, this.OooO0oO);
            this.OooOOOO = typedArrayObtainStyledAttributes.getBoolean(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinBackgroundIsSquare, this.OooOOOO);
            this.OooOOO0 = typedArrayObtainStyledAttributes.getDrawable(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinBackgroundDrawable);
            ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinLineColors);
            if (colorStateList != null) {
                this.OooOooO = colorStateList;
            }
            typedArrayObtainStyledAttributes.recycle();
            this.OooOO0 = new Paint(getPaint());
            this.OooOO0O = new Paint(getPaint());
            this.OooOO0o = new Paint(getPaint());
            new Paint(getPaint()).setStrokeWidth(this.OooOo);
            setFontSize(this.OooO0o0);
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(MY3jR.colorControlActivated, typedValue2, true);
            int i10 = typedValue2.data;
            int[] iArr = this.OooOoo;
            iArr[0] = i10;
            iArr[1] = -7829368;
            iArr[2] = -7829368;
            setBackgroundResource(0);
            int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLength", 6);
            this.OooO0oo = attributeIntValue;
            this.OooO0o = attributeIntValue;
            super.setOnClickListener(new View.OnClickListener() { // from class: iu.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.OooO00o(view);
                }
            });
            super.setOnLongClickListener(new View.OnLongClickListener() { // from class: iu.AAnYcst
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return this.njNibPNp.OooO0O0(view);
                }
            });
            if ((getInputType() & 128) == 128 && TextUtils.isEmpty(this.OooO00o)) {
                this.OooO00o = "●";
            } else if ((getInputType() & 16) == 16 && TextUtils.isEmpty(this.OooO00o)) {
                this.OooO00o = "●";
            }
            if (!TextUtils.isEmpty(this.OooO00o)) {
                this.OooO0O0 = getMaskChars();
            }
            getPaint().getTextBounds("|", 0, 1, this.OooOOO);
            this.OooOoO = this.OooO0Oo > -1;
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public final /* synthetic */ boolean OooO0O0(View view) {
        Editable text = getText();
        Objects.requireNonNull(text);
        setSelection(text.length());
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        float f10;
        float f11;
        float f12 = 2.0f;
        if (this.OooOOo0 == 1) {
            o000Oo0.OooO00o("onDraw", "dash");
            Editable text = getText();
            int length = text != null ? text.length() : 0;
            float f13 = this.OooO0o;
            float width = (getWidth() - ((f13 * 50.0f) + ((f13 - 1.0f) * 40.0f))) / 2.0f;
            float height = getHeight() * 0.7f;
            float f14 = height - 10.0f;
            TextPaint paint = getPaint();
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setColor(Color.rgb(0, 0, 100));
            paint.setStyle(Paint.Style.FILL);
            Paint paint2 = new Paint();
            paint2.setStrokeWidth(3.0f);
            paint2.setColor(-7829368);
            int i10 = 0;
            while (true) {
                float f15 = i10;
                if (f15 >= this.OooO0o) {
                    break;
                }
                float f16 = (f15 * 90.0f) + width;
                float f17 = f16 + 25.0f;
                float f18 = f12;
                int i11 = i10;
                float f19 = height;
                canvas.drawLine(f16, f19, f16 + 50.0f, height, paint2);
                if (i11 < length) {
                    canvas.drawText(String.valueOf(text.charAt(i11)), f17, f14, paint);
                }
                i10 = i11 + 1;
                height = f19;
                f12 = f18;
            }
            float f20 = height;
            float f21 = f12;
            if (this.OooOOo) {
                Paint paint3 = new Paint(paint);
                paint3.setColor(-7829368);
                paint3.setTextSize(paint.getTextSize() * 0.8f);
                int i12 = 0;
                while (true) {
                    float f22 = i12;
                    f11 = this.OooO0o;
                    if (f22 >= f11 || i12 >= 4) {
                        break;
                    }
                    float f23 = (f22 * 90.0f) + width + 25.0f;
                    String str = i12 < 2 ? "M" : "Y";
                    if (i12 >= length) {
                        canvas.drawText(str, f23, f20 - 5.0f, paint3);
                    }
                    i12++;
                }
                if (f11 >= 4.0f) {
                    canvas.drawText("/", (((90.0f + width) + 25.0f) + ((width + 180.0f) + 25.0f)) / f21, f20 - 5.0f, paint3);
                    return;
                }
                return;
            }
            return;
        }
        o000Oo0.OooO00o("onDraw", "Circle");
        Editable text2 = getText();
        int length2 = text2 != null ? text2.length() : 0;
        int width2 = getWidth();
        int height2 = getHeight();
        float fOooO00o = OooO00o(20);
        float fOooO00o2 = OooO00o(10);
        float f24 = this.OooO0o;
        float f25 = f24 * 2.0f * fOooO00o2;
        float f26 = f24 - 1.0f;
        float f27 = (f26 * fOooO00o) + f25;
        float f28 = width2;
        if (f27 > f28) {
            fOooO00o = (f28 - f25) / f26;
            f10 = fOooO00o2;
        } else {
            f10 = (f28 - f27) / 2.0f;
        }
        float f29 = height2 / 2.0f;
        int i13 = 0;
        while (true) {
            float f30 = i13;
            if (f30 >= this.OooO0o) {
                return;
            }
            float f31 = f10 + fOooO00o2 + (f30 * ((fOooO00o2 * 2.0f) + fOooO00o));
            this.OooOo0.setStyle(Paint.Style.STROKE);
            this.OooOo0.setStrokeWidth(3.0f);
            this.OooOo0.setColor(-7829368);
            canvas.drawCircle(f31, f29, fOooO00o2, this.OooOo0);
            if (i13 < length2) {
                this.OooOo0O.setStyle(Paint.Style.FILL);
                this.OooOo0O.setColor(Color.rgb(38, 56, 126));
                canvas.drawCircle(f31, f29, fOooO00o2, this.OooOo0O);
            }
            if (this.OooOOOo) {
                canvas.drawCircle(f31, f29, fOooO00o2, getErrorPaint());
            }
            i13++;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        int iGA0EO;
        super.onSizeChanged(i10, i11, i12, i13);
        ColorStateList textColors = getTextColors();
        if (textColors != null) {
            this.OooOO0O.setColor(textColors.getDefaultColor());
            this.OooOO0.setColor(textColors.getDefaultColor());
            this.OooOO0o.setColor(getCurrentHintTextColor());
        }
        int width = (getWidth() - B7egvu.jdF33N(this)) - B7egvu.gA0EO(this);
        float f10 = this.OooO0OO;
        if (f10 < 0.0f) {
            this.OooO0o0 = width / ((this.OooO0o * 2.0f) - 1.0f);
        } else if (this.OooO0o0 == 0.0f) {
            float f11 = this.OooO0o;
            this.OooO0o0 = (width - (f10 * (f11 - 1.0f))) / f11;
        }
        int i14 = (int) this.OooO0o;
        this.OooO = new RectF[i14];
        float[] fArr = new float[i14];
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        int i15 = 1;
        if (VI3TfJlk.eszJ2B0a(Locale.getDefault()) == 1) {
            iGA0EO = (int) ((getWidth() - B7egvu.gA0EO(this)) - this.OooO0o0);
            i15 = -1;
        } else {
            iGA0EO = B7egvu.gA0EO(this);
        }
        for (int i16 = 0; i16 < this.OooO0o; i16++) {
            float f12 = iGA0EO;
            float f13 = height;
            this.OooO[i16] = new RectF(f12, f13, this.OooO0o0 + f12, f13);
            if (this.OooOOO0 != null) {
                if (this.OooOOOO) {
                    this.OooO[i16].top = getPaddingTop();
                    RectF rectF = this.OooO[i16];
                    rectF.right = f12 + rectF.height();
                } else {
                    this.OooO[i16].top -= this.OooOOO.height() + (this.OooO0oO * 2.0f);
                }
            }
            float f14 = this.OooO0OO;
            iGA0EO += f14 < 0.0f ? (int) (i15 * this.OooO0o0 * 2.0f) : (int) (i15 * (this.OooO0o0 + f14));
            RectF rectF2 = this.OooO[i16];
            float f15 = rectF2.bottom;
            fArr[i16] = f15 - this.OooO0oO;
            if (this.OooOo00) {
                rectF2.top /= 2.0f;
                rectF2.bottom = f15 / 2.0f;
            }
        }
    }

    public void setCharSize(float f10) {
        this.OooO0o0 = f10;
        invalidate();
    }

    public void setColorStates(ColorStateList colorStateList) {
        this.OooOooO = colorStateList;
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        throw new RuntimeException("setCustomSelectionActionModeCallback() not supported.");
    }

    public void setError(boolean z10) {
        this.OooOoOO = z10;
    }

    public void setFontSize(float f10) {
        this.OooOO0.setTextSize(f10);
        this.OooOO0O.setTextSize(f10);
        this.OooOO0o.setTextSize(f10);
    }

    public void setLineStroke(float f10) {
        this.OooOo = f10;
        invalidate();
    }

    public void setLineStrokeCentered(boolean z10) {
        this.OooOo00 = z10;
        invalidate();
    }

    public void setLineStrokeSelected(float f10) {
        this.OooOoO0 = f10;
        invalidate();
    }

    public void setMargin(int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.setMargins(iArr[0], iArr[1], iArr[2], iArr[3]);
        setLayoutParams(marginLayoutParams);
    }

    public void setMaxLength(int i10) {
        this.OooO0oo = i10;
        this.OooO0o = i10;
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i10)});
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.OooOOoo = onClickListener;
    }

    public void setOverLimit(boolean z10) {
        this.OooOOOo = z10;
        invalidate();
    }

    public void setSpace(float f10) {
        this.OooO0OO = f10;
        invalidate();
    }

    public void setValidityField(boolean z10) {
        this.OooOOo = z10;
        invalidate();
    }

    public void setViewShape(int i10) {
        this.OooOOo0 = i10;
        invalidate();
    }

    public FormItemEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooO00o = null;
        this.OooO0O0 = null;
        this.OooO0OO = 5.0f;
        this.OooO0Oo = 0;
        this.OooO0o = 4.0f;
        this.OooO0oO = 8.0f;
        this.OooO0oo = 6;
        this.OooOOO = new Rect();
        this.OooOOOO = false;
        this.OooOOOo = false;
        this.OooOOo0 = 0;
        this.OooOOo = false;
        this.OooOo0 = new Paint(1);
        this.OooOo0O = new Paint(1);
        this.OooOo0o = new Paint(1);
        this.OooOo = 1.0f;
        this.OooOoO0 = 2.0f;
        this.OooOoO = false;
        this.OooOoOO = false;
        int[][] iArr = {new int[]{R.attr.state_selected}, new int[]{R.attr.state_active}, new int[]{R.attr.state_focused}, new int[]{-16842908}};
        this.OooOoo0 = iArr;
        int[] iArr2 = {-16711936, -65536, SFMiYa.QR_KEY_BLACK, -7829368};
        this.OooOoo = iArr2;
        this.OooOooO = new ColorStateList(iArr, iArr2);
        OooO00o(context, attributeSet);
    }

    public final /* synthetic */ void OooO00o(View view) {
        Editable text = getText();
        Objects.requireNonNull(text);
        setSelection(text.length());
        View.OnClickListener onClickListener = this.OooOOoo;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public FormItemEditText(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.OooO00o = null;
        this.OooO0O0 = null;
        this.OooO0OO = 5.0f;
        this.OooO0Oo = 0;
        this.OooO0o = 4.0f;
        this.OooO0oO = 8.0f;
        this.OooO0oo = 6;
        this.OooOOO = new Rect();
        this.OooOOOO = false;
        this.OooOOOo = false;
        this.OooOOo0 = 0;
        this.OooOOo = false;
        this.OooOo0 = new Paint(1);
        this.OooOo0O = new Paint(1);
        this.OooOo0o = new Paint(1);
        this.OooOo = 1.0f;
        this.OooOoO0 = 2.0f;
        this.OooOoO = false;
        this.OooOoOO = false;
        int[][] iArr = {new int[]{R.attr.state_selected}, new int[]{R.attr.state_active}, new int[]{R.attr.state_focused}, new int[]{-16842908}};
        this.OooOoo0 = iArr;
        int[] iArr2 = {-16711936, -65536, SFMiYa.QR_KEY_BLACK, -7829368};
        this.OooOoo = iArr2;
        this.OooOooO = new ColorStateList(iArr, iArr2);
        OooO00o(context, attributeSet);
    }

    public final float OooO00o(int i10) {
        return TypedValue.applyDimension(1, i10, getResources().getDisplayMetrics());
    }

    public int OooO00o(float f10) {
        return (int) (f10 * (getResources().getDisplayMetrics().densityDpi / 160.0f));
    }
}
