package com.paytm.paymentsettings.common.widget;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.B7egvu;
import java.util.Locale;
import wavr5b6k.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class OtpEditText extends AppCompatEditText {
    public boolean aunfN;
    public int bBHqyf;
    public boolean c7YX1WU9;
    public float cOkM2;
    public int ca3iT;
    public boolean dNE3s;
    public int egwiL;
    public Paint fdmP9GD;
    public RectF[] gmzPK;
    public Paint gzG2nSGx;
    public int hPPIn;
    public String i2VlO;
    public int jac3rpKK;
    public float kEFka3;
    public View.OnClickListener lw3QOa;
    public boolean lxTJQA;
    public float nhkrxQ;
    public float[] njNibPNp;
    public Rect pz7TsV;
    public View.OnLongClickListener qLTwSRg;
    public ColorStateList rNBr2J6;
    public float sRtu3PUY;
    public int tEbMphw;
    public boolean tsE7SX;
    public boolean unpHX;
    public int vo5p9AUA;
    public Drawable vskcqLTQ;
    public int vzUOf;
    public Paint xINpNt2d;
    public float xnFvJEz;
    public float ytgMq;
    public float[] zYD7SXW6;
    public StringBuilder zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            OtpEditText otpEditText = OtpEditText.this;
            otpEditText.setSelection(otpEditText.getText().length());
            View.OnClickListener onClickListener = OtpEditText.this.lw3QOa;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface GU39Hcg {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements ValueAnimator.AnimatorUpdateListener {
        public LNd998w() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            OtpEditText.this.fdmP9GD.setTextSize(((Float) valueAnimator.getAnimatedValue()).floatValue());
            OtpEditText.this.invalidate();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int eszJ2B0a;

        public N1vNRFSd(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            OtpEditText.this.zYD7SXW6[this.eszJ2B0a] = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            OtpEditText.this.invalidate();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnLongClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            OtpEditText otpEditText = OtpEditText.this;
            otpEditText.setSelection(otpEditText.getText().length());
            View.OnLongClickListener onLongClickListener = OtpEditText.this.qLTwSRg;
            if (onLongClickListener == null) {
                return false;
            }
            return onLongClickListener.onLongClick(view);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface W7Cnq5 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements ValueAnimator.AnimatorUpdateListener {
        public XbU7b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            OtpEditText.this.fdmP9GD.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    public OtpEditText(Context context) {
        super(context);
        this.vo5p9AUA = 6;
        this.pz7TsV = new Rect();
        this.dNE3s = false;
        this.i2VlO = null;
        this.zigsCJW = null;
        this.ca3iT = 0;
        this.bBHqyf = 0;
        this.xnFvJEz = 24.0f;
        this.sRtu3PUY = 6.0f;
        this.ytgMq = 8.0f;
        this.kEFka3 = 1.0f;
        this.nhkrxQ = 2.0f;
        this.aunfN = false;
        this.lxTJQA = false;
        this.c7YX1WU9 = false;
        this.unpHX = false;
        this.jac3rpKK = 0;
        this.tsE7SX = true;
    }

    private CharSequence getFullText() {
        return this.i2VlO == null ? getText() : getMaskChars();
    }

    private StringBuilder getMaskChars() {
        if (this.zigsCJW == null) {
            this.zigsCJW = new StringBuilder();
        }
        int length = getText().length();
        while (this.zigsCJW.length() != length) {
            if (this.zigsCJW.length() < length) {
                this.zigsCJW.append(this.i2VlO);
            } else {
                StringBuilder sb2 = this.zigsCJW;
                sb2.deleteCharAt(sb2.length() - 1);
            }
        }
        return this.zigsCJW;
    }

    private void init(Context context, AttributeSet attributeSet) {
        float f10 = context.getResources().getDisplayMetrics().density;
        this.kEFka3 *= f10;
        this.nhkrxQ *= f10;
        this.xnFvJEz *= f10;
        this.ytgMq = f10 * this.ytgMq;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p526r6.W7Cnq5.OtpEditText, 0, 0);
        try {
            TypedValue typedValue = new TypedValue();
            typedArrayObtainStyledAttributes.getValue(p526r6.W7Cnq5.OtpEditText_otpInputAnimStyle, typedValue);
            this.ca3iT = typedValue.data;
            typedArrayObtainStyledAttributes.getValue(p526r6.W7Cnq5.OtpEditText_otpErrorAnimStyle, typedValue);
            this.bBHqyf = typedValue.data;
            this.kEFka3 = typedArrayObtainStyledAttributes.getDimension(p526r6.W7Cnq5.OtpEditText_otpStrokeLineHeight, this.kEFka3);
            this.nhkrxQ = typedArrayObtainStyledAttributes.getDimension(p526r6.W7Cnq5.OtpEditText_otpStrokeLineSelectedHeight, this.nhkrxQ);
            this.xnFvJEz = typedArrayObtainStyledAttributes.getDimension(p526r6.W7Cnq5.OtpEditText_otpCharacterSpacing, this.xnFvJEz);
            this.ytgMq = typedArrayObtainStyledAttributes.getDimension(p526r6.W7Cnq5.OtpEditText_otpTextBottomLinePadding, this.ytgMq);
            this.dNE3s = typedArrayObtainStyledAttributes.getBoolean(p526r6.W7Cnq5.OtpEditText_otpBackgroundIsSquare, this.dNE3s);
            this.vskcqLTQ = typedArrayObtainStyledAttributes.getDrawable(p526r6.W7Cnq5.OtpEditText_otpBackgroundDrawable);
            this.jac3rpKK = typedArrayObtainStyledAttributes.getColor(p526r6.W7Cnq5.OtpEditText_otpErrorTextColor, -7829368);
            this.vzUOf = typedArrayObtainStyledAttributes.getColor(p526r6.W7Cnq5.OtpEditText_otpLineErrorColor, getTextColors().getColorForState(new int[]{R.attr.state_active}, Color.parseColor("#fd5c5c")));
            this.hPPIn = typedArrayObtainStyledAttributes.getColor(p526r6.W7Cnq5.OtpEditText_otpLineFocusedColor, getTextColors().getColorForState(new int[]{R.attr.state_focused}, -12303292));
            this.tEbMphw = typedArrayObtainStyledAttributes.getColor(p526r6.W7Cnq5.OtpEditText_otpLineNextCharColor, getTextColors().getColorForState(new int[]{R.attr.state_focused}, -12303292));
            this.egwiL = typedArrayObtainStyledAttributes.getColor(p526r6.W7Cnq5.OtpEditText_otpLineUnFocusedColor, getTextColors().getColorForState(new int[]{R.attr.state_active}, -7829368));
            typedArrayObtainStyledAttributes.recycle();
            this.xINpNt2d = new Paint(getPaint());
            this.fdmP9GD = new Paint(getPaint());
            Paint paint = new Paint(getPaint());
            this.gzG2nSGx = paint;
            paint.setStrokeWidth(this.kEFka3);
            setBackgroundResource(0);
            int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLength", 6);
            this.vo5p9AUA = attributeIntValue;
            float f11 = attributeIntValue;
            this.sRtu3PUY = f11;
            this.njNibPNp = new float[(int) f11];
            super.setCustomSelectionActionModeCallback(new MY3jR());
            super.setOnClickListener(new AAnYcst());
            super.setOnLongClickListener(new RFQ3AA8());
            if ((getInputType() & 128) == 128 || (getInputType() & 16) == 16) {
                this.i2VlO = "●";
            }
            if (!TextUtils.isEmpty(this.i2VlO)) {
                this.zigsCJW = getMaskChars();
            }
            getPaint().getTextBounds("|", 0, 1, this.pz7TsV);
            this.aunfN = this.ca3iT > -1;
            this.lxTJQA = this.bBHqyf > -1;
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public final void animateBottomUp(CharSequence charSequence, int i10) {
        float[] fArr = this.zYD7SXW6;
        float f10 = this.gmzPK[i10].bottom - this.ytgMq;
        fArr[i10] = f10;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10 + getPaint().getTextSize(), this.zYD7SXW6[i10]);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new OvershootInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new N1vNRFSd(i10));
        this.fdmP9GD.setAlpha(255);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 255);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new XbU7b());
        AnimatorSet animatorSet = new AnimatorSet();
        charSequence.length();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfInt);
        animatorSet.start();
    }

    public final void animatePopIn() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, getPaint().getTextSize());
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new OvershootInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new LNd998w());
        getText().length();
        valueAnimatorOfFloat.start();
    }

    public final int convertDpToPixel(int i10) {
        return (int) TypedValue.applyDimension(1, i10, getContext().getApplicationContext().getResources().getDisplayMetrics());
    }

    @Override // android.widget.TextView
    public CharSequence getError() {
        return super.getError();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        CharSequence fullText = getFullText();
        int length = fullText.length();
        float[] fArr = this.njNibPNp;
        if (length > fArr.length) {
            length = fArr.length;
        }
        int i10 = length;
        getPaint().getTextWidths(fullText, 0, i10, this.njNibPNp);
        int i11 = 0;
        while (i11 < this.sRtu3PUY) {
            if (this.vskcqLTQ != null) {
                updateDrawableState(i11 < i10, i11 == i10);
                Drawable drawable = this.vskcqLTQ;
                RectF rectF = this.gmzPK[i11];
                drawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                canvas2 = canvas;
                this.vskcqLTQ.draw(canvas2);
            } else {
                canvas2 = canvas;
            }
            float f10 = this.gmzPK[i11].left + (this.cOkM2 / 2.0f);
            if (i10 > i11) {
                if (this.aunfN && i11 == i10 - 1) {
                    canvas2.drawText(fullText, i11, i11 + 1, f10 - (this.njNibPNp[i11] / 2.0f), this.zYD7SXW6[i11], this.fdmP9GD);
                } else {
                    canvas.drawText(fullText, i11, i11 + 1, f10 - (this.njNibPNp[i11] / 2.0f), this.zYD7SXW6[i11], this.xINpNt2d);
                }
            }
            if (this.vskcqLTQ == null) {
                updateColorForLines(i11, i10);
                RectF rectF2 = this.gmzPK[i11];
                canvas.drawLine(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, this.gzG2nSGx);
            }
            i11++;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        int iGA0EO;
        super.onSizeChanged(i10, i11, i12, i13);
        ColorStateList textColors = getTextColors();
        this.rNBr2J6 = textColors;
        if (textColors != null) {
            this.fdmP9GD.setColor(textColors.getDefaultColor());
            this.xINpNt2d.setColor(this.rNBr2J6.getDefaultColor());
        }
        int width = (getWidth() - B7egvu.jdF33N(this)) - B7egvu.gA0EO(this);
        float f10 = this.xnFvJEz;
        if (f10 < 0.0f) {
            this.cOkM2 = width / ((this.sRtu3PUY * 2.0f) - 1.0f);
        } else {
            float f11 = this.sRtu3PUY;
            this.cOkM2 = ((width - (f10 * (f11 - 1.0f))) / f11) + convertDpToPixel(2);
        }
        float f12 = this.sRtu3PUY;
        this.gmzPK = new RectF[(int) f12];
        this.zYD7SXW6 = new float[(int) f12];
        int height = getHeight() - getPaddingBottom();
        int i14 = 1;
        if (VI3TfJlk.eszJ2B0a(Locale.getDefault()) == 1) {
            iGA0EO = (int) ((getWidth() - B7egvu.gA0EO(this)) - this.cOkM2);
            i14 = -1;
        } else {
            iGA0EO = B7egvu.gA0EO(this) + convertDpToPixel(2);
        }
        for (int i15 = 0; i15 < this.sRtu3PUY; i15++) {
            float f13 = iGA0EO;
            float f14 = height;
            this.gmzPK[i15] = new RectF(f13, f14, this.cOkM2 + f13, f14);
            if (this.vskcqLTQ != null) {
                if (this.dNE3s) {
                    this.gmzPK[i15].top = getPaddingTop();
                    RectF rectF = this.gmzPK[i15];
                    rectF.right = rectF.height() + f13;
                } else {
                    this.gmzPK[i15].top -= this.pz7TsV.height() + (this.ytgMq * 2.0f);
                }
            }
            float f15 = this.xnFvJEz;
            iGA0EO = (int) (f15 < 0.0f ? f13 + (i14 * this.cOkM2 * 2.0f) : f13 + (i14 * (this.cOkM2 + f15)));
            this.zYD7SXW6[i15] = this.gmzPK[i15].bottom - this.ytgMq;
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        setError(false);
        if (this.unpHX || this.c7YX1WU9) {
            this.unpHX = false;
            this.c7YX1WU9 = false;
            ColorStateList colorStateList = this.rNBr2J6;
            if (colorStateList != null) {
                this.fdmP9GD.setColor(colorStateList.getDefaultColor());
                this.xINpNt2d.setColor(this.rNBr2J6.getDefaultColor());
            }
        }
        if (this.gmzPK == null || !this.aunfN) {
            return;
        }
        int i13 = this.ca3iT;
        if (i13 == -1) {
            invalidate();
        } else if (i12 > i11) {
            if (i13 == 0) {
                animatePopIn();
            } else {
                animateBottomUp(charSequence, i10);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i10) {
        boolean zOnTextContextMenuItem = super.onTextContextMenuItem(i10);
        if (i10 != 16908322) {
            return zOnTextContextMenuItem;
        }
        throw null;
    }

    public void setActive(boolean z10) {
        this.tsE7SX = z10;
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        throw new RuntimeException("setCustomSelectionActionModeCallback() is not allowed.");
    }

    public void setMaxLength(int i10) {
        this.vo5p9AUA = i10;
        float f10 = i10;
        this.sRtu3PUY = f10;
        this.njNibPNp = new float[(int) f10];
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i10)});
        setText((CharSequence) null);
        invalidate();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.lw3QOa = onClickListener;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.qLTwSRg = onLongClickListener;
    }

    public final void updateColorForLines(int i10, int i11) {
        int i12;
        if (this.c7YX1WU9) {
            this.gzG2nSGx.setColor(this.vzUOf);
            return;
        }
        if (!isFocused()) {
            this.gzG2nSGx.setStrokeWidth(this.kEFka3);
            this.gzG2nSGx.setColor(this.egwiL);
            return;
        }
        this.gzG2nSGx.setStrokeWidth(this.nhkrxQ);
        if (i10 == i11 || (i11 == (i12 = this.vo5p9AUA) && i10 == i12 - 1 && this.tsE7SX)) {
            this.gzG2nSGx.setColor(this.tEbMphw);
        } else if (i10 < i11) {
            this.gzG2nSGx.setColor(this.hPPIn);
        } else {
            this.gzG2nSGx.setColor(this.egwiL);
        }
    }

    public void updateDrawableState(boolean z10, boolean z11) {
        if (this.c7YX1WU9) {
            this.vskcqLTQ.setState(new int[]{R.attr.state_active});
            return;
        }
        if (!isFocused()) {
            this.vskcqLTQ.setState(new int[]{-16842908});
            return;
        }
        this.vskcqLTQ.setState(new int[]{R.attr.state_focused});
        if (z11) {
            this.vskcqLTQ.setState(new int[]{R.attr.state_focused, R.attr.state_selected});
        } else if (z10) {
            this.vskcqLTQ.setState(new int[]{R.attr.state_focused, R.attr.state_checked});
        }
    }

    @Override // android.widget.TextView
    public void setError(CharSequence charSequence, Drawable drawable) {
    }

    public void setError(boolean z10) {
        this.c7YX1WU9 = z10;
    }

    public OtpEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.vo5p9AUA = 6;
        this.pz7TsV = new Rect();
        this.dNE3s = false;
        this.i2VlO = null;
        this.zigsCJW = null;
        this.ca3iT = 0;
        this.bBHqyf = 0;
        this.xnFvJEz = 24.0f;
        this.sRtu3PUY = 6.0f;
        this.ytgMq = 8.0f;
        this.kEFka3 = 1.0f;
        this.nhkrxQ = 2.0f;
        this.aunfN = false;
        this.lxTJQA = false;
        this.c7YX1WU9 = false;
        this.unpHX = false;
        this.jac3rpKK = 0;
        this.tsE7SX = true;
        init(context, attributeSet);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ActionMode.Callback {
        public MY3jR() {
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
        }
    }

    @Override // android.widget.TextView
    public void setError(CharSequence charSequence) {
    }

    public void setOnPinEnteredListener(W7Cnq5 w7Cnq5) {
    }

    public void setOnTextChangedListener(GU39Hcg gU39Hcg) {
    }

    public OtpEditText(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.vo5p9AUA = 6;
        this.pz7TsV = new Rect();
        this.dNE3s = false;
        this.i2VlO = null;
        this.zigsCJW = null;
        this.ca3iT = 0;
        this.bBHqyf = 0;
        this.xnFvJEz = 24.0f;
        this.sRtu3PUY = 6.0f;
        this.ytgMq = 8.0f;
        this.kEFka3 = 1.0f;
        this.nhkrxQ = 2.0f;
        this.aunfN = false;
        this.lxTJQA = false;
        this.c7YX1WU9 = false;
        this.unpHX = false;
        this.jac3rpKK = 0;
        this.tsE7SX = true;
        init(context, attributeSet);
    }
}
