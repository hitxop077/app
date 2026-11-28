package net.one97.paytm.common.utils;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.TextView;
import androidx.appcompat.widget.AL02fFI;
import androidx.appcompat.widget.AppCompatEditText;
import java.util.ArrayList;
import java.util.Collection;
import java.util.regex.Pattern;
import net.one97.paytm.scanner.utils.JmXmcSi;
import net.one97.paytm.scannpay.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CustomAmountAnimatedEditText extends AppCompatEditText {
    public int aunfN;
    public float bBHqyf;
    public int cOkM2;
    public float ca3iT;
    public String dNE3s;
    public boolean fdmP9GD;
    public Paint gmzPK;
    public boolean gzG2nSGx;
    public StringBuilder i2VlO;
    public boolean kEFka3;
    public float lw3QOa;
    public int lxTJQA;
    public Collection nhkrxQ;
    public Paint njNibPNp;
    public SFMiYa pz7TsV;
    public boolean qLTwSRg;
    public int sRtu3PUY;
    public Paint vo5p9AUA;
    public boolean vskcqLTQ;
    public int xINpNt2d;
    public float xnFvJEz;
    public AnimatorSet ytgMq;
    public ColorStateList zYD7SXW6;
    public float zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends VVpVRy {
        public AAnYcst() {
            super();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            CustomAmountAnimatedEditText.this.setCursorVisible(true);
            CustomAmountAnimatedEditText customAmountAnimatedEditText = CustomAmountAnimatedEditText.this;
            customAmountAnimatedEditText.setSelection(customAmountAnimatedEditText.getText().length());
        }

        @Override // net.one97.paytm.common.utils.CustomAmountAnimatedEditText.VVpVRy, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            CustomAmountAnimatedEditText.this.setCursorVisible(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Bv3FS implements InputFilter {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public Pattern eszJ2B0a;

        public Bv3FS(int i10, int i11) {
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("(([₹]{1})?([\\s]{1})?([1-9]{1})([0-9,]{0,");
            sb2.append(i10 - 1);
            sb2.append("})?)(?:\\.[0-9]{0,");
            sb2.append(i11);
            sb2.append("})?");
            this.eszJ2B0a = Pattern.compile(sb2.toString());
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
            StringBuilder sb2 = new StringBuilder(spanned);
            sb2.replace(i12, i13, charSequence.subSequence(i10, i11).toString());
            try {
                if (this.eszJ2B0a.matcher(sb2.toString()).matches()) {
                    return null;
                }
                return "";
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ float eszJ2B0a;

        public GU39Hcg(float f10) {
            this.eszJ2B0a = f10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CustomAmountAnimatedEditText.this.bBHqyf = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            CustomAmountAnimatedEditText.this.bBHqyf -= this.eszJ2B0a;
            CustomAmountAnimatedEditText.this.invalidate();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW implements ValueAnimator.AnimatorUpdateListener {
        public HicDZW() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CustomAmountAnimatedEditText.this.xnFvJEz = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            CustomAmountAnimatedEditText.this.invalidate();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH implements ValueAnimator.AnimatorUpdateListener {
        public JQAVH() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CustomAmountAnimatedEditText.this.vo5p9AUA.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements ValueAnimator.AnimatorUpdateListener {
        public LNd998w() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CustomAmountAnimatedEditText.this.xnFvJEz = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            CustomAmountAnimatedEditText.this.invalidate();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Lx1jI implements ValueAnimator.AnimatorUpdateListener {
        public Lx1jI() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CustomAmountAnimatedEditText.this.vo5p9AUA.setTextSize(((Float) valueAnimator.getAnimatedValue()).floatValue());
            CustomAmountAnimatedEditText.this.invalidate();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ValueAnimator.AnimatorUpdateListener {
        public MY3jR() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CustomAmountAnimatedEditText customAmountAnimatedEditText = CustomAmountAnimatedEditText.this;
            customAmountAnimatedEditText.lw3QOa = customAmountAnimatedEditText.getCompoundPaddingLeft() + ((Float) valueAnimator.getAnimatedValue()).floatValue();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements ValueAnimator.AnimatorUpdateListener {
        public N1vNRFSd() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CustomAmountAnimatedEditText.this.vo5p9AUA.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends VVpVRy {
        public final /* synthetic */ TextView.BufferType aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(TextView.BufferType bufferType) {
            super();
            this.aXYSYCVY = bufferType;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            CustomAmountAnimatedEditText.super.setText((CharSequence) null, this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum SFMiYa {
        RIGHT_TO_LEFT,
        BOTTOM_UP,
        MIDDLE_UP,
        POP_IN,
        NONE
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface U080F {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface VI3TfJlk {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 extends VVpVRy {
        public W7Cnq5() {
            super();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            CustomAmountAnimatedEditText.this.getText().toString();
            CustomAmountAnimatedEditText.this.getText().toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements ValueAnimator.AnimatorUpdateListener {
        public XbU7b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CustomAmountAnimatedEditText.this.bBHqyf = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            CustomAmountAnimatedEditText.this.invalidate();
        }
    }

    public CustomAmountAnimatedEditText(Context context) {
        super(context);
        this.fdmP9GD = true;
        this.vskcqLTQ = true;
        this.pz7TsV = SFMiYa.BOTTOM_UP;
        this.dNE3s = null;
        this.i2VlO = null;
        this.zigsCJW = 0.0f;
        this.ca3iT = 0.0f;
        this.bBHqyf = 0.0f;
        this.xnFvJEz = 0.0f;
        this.cOkM2 = 0;
        this.sRtu3PUY = 0;
        this.ytgMq = null;
        this.lw3QOa = 0.0f;
        this.qLTwSRg = false;
        this.kEFka3 = false;
        this.nhkrxQ = new ArrayList();
        this.gzG2nSGx = false;
        this.aunfN = 6;
        this.lxTJQA = 2;
        init(context, null);
    }

    private void animatePopIn() {
        uYRSwDm(false, null);
    }

    private String getAnimText() {
        return TextUtils.isEmpty(this.dNE3s) ? TextUtils.substring(getText(), this.cOkM2, this.sRtu3PUY) : TextUtils.substring(getMaskChars(), this.cOkM2, this.sRtu3PUY);
    }

    private String getFixedText() {
        if (this.cOkM2 > -1) {
            return TextUtils.isEmpty(this.dNE3s) ? TextUtils.substring(getText(), 0, this.cOkM2) : TextUtils.substring(getMaskChars(), 0, this.cOkM2);
        }
        return "";
    }

    private CharSequence getFullText() {
        return TextUtils.isEmpty(this.dNE3s) ? getText() : getMaskChars();
    }

    private StringBuilder getMaskChars() {
        if (this.i2VlO == null) {
            this.i2VlO = new StringBuilder();
        }
        int length = getText().length();
        while (this.i2VlO.length() != length) {
            if (this.i2VlO.length() < length) {
                this.i2VlO.append(this.dNE3s);
            } else {
                StringBuilder sb2 = this.i2VlO;
                sb2.deleteCharAt(sb2.length() - 1);
            }
        }
        return this.i2VlO;
    }

    private void init(Context context, AttributeSet attributeSet) {
        setFilters(new InputFilter[]{new Bv3FS(getMaxDigitsBeforeDecimal(), getMaxDigitsAfterDecimal())});
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.AnimatedEditText, 0, 0);
        try {
            TypedValue typedValue = new TypedValue();
            typedArrayObtainStyledAttributes.getValue(R.styleable.AnimatedEditText_animationType, typedValue);
            int i10 = typedValue.data;
            if (i10 == 0) {
                SFMiYa sFMiYa = SFMiYa.BOTTOM_UP;
                this.pz7TsV = sFMiYa;
                setAnimationType(sFMiYa);
            } else if (i10 == 1) {
                SFMiYa sFMiYa2 = SFMiYa.RIGHT_TO_LEFT;
                this.pz7TsV = sFMiYa2;
                setAnimationType(sFMiYa2);
            } else if (i10 == 2) {
                SFMiYa sFMiYa3 = SFMiYa.MIDDLE_UP;
                this.pz7TsV = sFMiYa3;
                setAnimationType(sFMiYa3);
            } else if (i10 == 3) {
                SFMiYa sFMiYa4 = SFMiYa.POP_IN;
                this.pz7TsV = sFMiYa4;
                setAnimationType(sFMiYa4);
            } else if (i10 == -1) {
                SFMiYa sFMiYa5 = SFMiYa.NONE;
                this.pz7TsV = sFMiYa5;
                setAnimationType(sFMiYa5);
            }
            this.dNE3s = typedArrayObtainStyledAttributes.getString(R.styleable.AnimatedEditText_textMask);
            this.vskcqLTQ = typedArrayObtainStyledAttributes.getBoolean(R.styleable.AnimatedEditText_animateTextClear, this.vskcqLTQ);
            this.qLTwSRg = typedArrayObtainStyledAttributes.getBoolean(R.styleable.AnimatedEditText_animateCursor, this.qLTwSRg);
            typedArrayObtainStyledAttributes.recycle();
            if ((getInputType() & 128) == 128 && TextUtils.isEmpty(this.dNE3s)) {
                this.dNE3s = "●";
            } else if ((getInputType() & 16) == 16 && TextUtils.isEmpty(this.dNE3s)) {
                this.dNE3s = "●";
            }
            if (!TextUtils.isEmpty(this.dNE3s)) {
                this.i2VlO = getMaskChars();
            }
            this.gmzPK = new Paint(1);
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.colorControlActivated, typedValue2, true);
            this.gmzPK.setColor(typedValue2.data);
            this.gmzPK.setStrokeWidth(context.getResources().getDisplayMetrics().density * 2.0f);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public final void bsO5Vo() {
        if (this.zYD7SXW6 == null) {
            return;
        }
        int[] iArr = {isEnabled() ? android.R.attr.state_enabled : -16842910, isFocused() ? android.R.attr.state_focused : -16842908, isSelected() ? android.R.attr.state_selected : -16842913};
        ColorStateList colorStateList = this.zYD7SXW6;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        this.njNibPNp.setColor(colorForState);
        int alpha = this.vo5p9AUA.getAlpha();
        this.vo5p9AUA.setColor(colorForState);
        this.vo5p9AUA.setAlpha(alpha);
    }

    public final void dUI84() {
        oZ7qYn(false, null);
    }

    public int getMaxDigitsAfterDecimal() {
        return this.lxTJQA;
    }

    public int getMaxDigitsBeforeDecimal() {
        return this.aunfN;
    }

    public VI3TfJlk getRupeeVisibility() {
        return null;
    }

    public final void jAM6dcNA(Canvas canvas) {
        canvas.translate(getScrollX(), 0.0f);
        String fixedText = getFixedText();
        float fMeasureText = this.njNibPNp.measureText(fixedText);
        float fMeasureText2 = this.njNibPNp.measureText(getAnimText());
        float f10 = (fMeasureText + fMeasureText2) / 2.0f;
        float width = (getWidth() / 2) - f10;
        float width2 = ((getWidth() / 2) + f10) - fMeasureText2;
        rJCQt16(canvas, fixedText, width, getLineBounds(0, null));
        yxejkub(canvas, getFullText(), width2, getLineBounds(0, null));
        mTWLV(canvas, width2);
    }

    public final void mTWLV(Canvas canvas, float f10) {
        if (this.qLTwSRg && isFocused() && !isCursorVisible()) {
            float f11 = f10 + this.lw3QOa;
            canvas.drawLine(f11, getCompoundPaddingTop(), f11, getHeight() - (getContext().getResources().getDisplayMetrics().scaledDensity * 11.0f), this.gmzPK);
        }
    }

    public final void n84TFkA9() {
        this.njNibPNp = new Paint(getPaint());
        this.vo5p9AUA = new Paint(getPaint());
        this.zYD7SXW6 = getTextColors();
        if (!TextUtils.isEmpty(this.dNE3s)) {
            Paint paint = this.njNibPNp;
            Typeface typeface = Typeface.MONOSPACE;
            paint.setTypeface(typeface);
            this.vo5p9AUA.setTypeface(typeface);
        }
        ColorStateList colorStateList = this.zYD7SXW6;
        if (colorStateList != null) {
            this.njNibPNp.setColor(colorStateList.getDefaultColor());
            this.vo5p9AUA.setColor(this.zYD7SXW6.getDefaultColor());
            this.xINpNt2d = this.vo5p9AUA.getAlpha();
        }
        if (this.pz7TsV != SFMiYa.NONE) {
            setTextColor(0);
        }
        if (TextUtils.isEmpty(getText())) {
            return;
        }
        this.cOkM2 = 0;
        this.sRtu3PUY = getText().length();
        invalidate();
    }

    public final void oZ7qYn(boolean z10, VVpVRy vVpVRy) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(z10 ? 0.0f : (getHeight() - getCompoundPaddingBottom()) - getCompoundPaddingTop(), z10 ? (getHeight() - getCompoundPaddingBottom()) - getCompoundPaddingTop() : 0.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new OvershootInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new LNd998w());
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(z10 ? this.xINpNt2d : 0, z10 ? 0 : this.xINpNt2d);
        valueAnimatorOfInt.setDuration(z10 ? 100L : 300L);
        valueAnimatorOfInt.addUpdateListener(new N1vNRFSd());
        AnimatorSet animatorSet = new AnimatorSet();
        this.ytgMq = animatorSet;
        if (vVpVRy != null) {
            animatorSet.addListener(vVpVRy);
        }
        this.nhkrxQ.clear();
        this.nhkrxQ.add(valueAnimatorOfInt);
        this.nhkrxQ.add(valueAnimatorOfFloat);
        if (this.kEFka3) {
            this.nhkrxQ.add(uTIfLNK0(z10));
        }
        this.ytgMq.playTogether(this.nhkrxQ);
        this.ytgMq.start();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
            if (this.fdmP9GD) {
                bsO5Vo();
                boolean z10 = true;
                boolean z11 = (getGravity() & 5) == 5 || (getGravity() & 8388613) == 8388613;
                if ((getGravity() & 3) != 3 && (getGravity() & 8388611) != 8388611) {
                    z10 = false;
                }
                if (z11) {
                    oyaOvpOs(canvas);
                } else if (z10) {
                    rtsRj(canvas);
                } else {
                    jAM6dcNA(canvas);
                }
            }
        } catch (Exception e10) {
            e10.toString();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        this.kEFka3 = this.qLTwSRg && z10;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            keyEvent.getAction();
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        n84TFkA9();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        if (this.fdmP9GD) {
            if (this.njNibPNp == null) {
                invalidate();
                return;
            }
            int i13 = i10 + i12;
            String strSubstring = TextUtils.substring(charSequence, i10, i13);
            int length = charSequence.length();
            if (i12 == 1 && strSubstring.equals(" ")) {
                return;
            }
            if (i11 == i12) {
                this.cOkM2 = length - 1;
                this.sRtu3PUY = length;
                return;
            }
            if (i11 >= i12 || length != i13 || this.gzG2nSGx) {
                this.cOkM2 = 0;
                this.sRtu3PUY = charSequence.length();
                return;
            }
            AnimatorSet animatorSet = this.ytgMq;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.ytgMq = null;
            }
            if (i11 == 0) {
                this.cOkM2 = i10;
                this.sRtu3PUY = i13;
            } else {
                this.cOkM2 = length - 1;
                this.sRtu3PUY = length;
            }
            int iOrdinal = this.pz7TsV.ordinal();
            if (iOrdinal == 0) {
                qLLw0g();
                return;
            }
            if (iOrdinal == 1) {
                dUI84();
                return;
            }
            if (iOrdinal == 2) {
                rjljd6i();
            } else {
                if (iOrdinal == 3) {
                    animatePopIn();
                    return;
                }
                this.cOkM2 = 0;
                this.sRtu3PUY = charSequence.length();
                invalidate();
            }
        }
    }

    public final void oyaOvpOs(Canvas canvas) {
        canvas.translate(getScrollX(), 0.0f);
        String fixedText = getFixedText();
        float fMeasureText = this.njNibPNp.measureText(fixedText);
        float fMeasureText2 = this.njNibPNp.measureText(getAnimText());
        float width = getWidth() - getCompoundPaddingRight();
        rJCQt16(canvas, fixedText, width - (fMeasureText + fMeasureText2), getLineBounds(0, null));
        yxejkub(canvas, getFullText(), width - fMeasureText2, getLineBounds(0, null));
    }

    public final void q1ORKN(boolean z10, VVpVRy vVpVRy) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(z10 ? 0.0f : getWidth() + (getContext().getResources().getDisplayMetrics().widthPixels - getWidth()), z10 ? getWidth() + (getContext().getResources().getDisplayMetrics().widthPixels - getWidth()) : 0.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new XbU7b());
        AnimatorSet animatorSet = new AnimatorSet();
        this.ytgMq = animatorSet;
        if (vVpVRy != null) {
            animatorSet.addListener(vVpVRy);
        }
        this.nhkrxQ.clear();
        this.nhkrxQ.add(valueAnimatorOfFloat);
        if (this.kEFka3) {
            this.nhkrxQ.add(uTIfLNK0(z10));
        }
        this.ytgMq.playTogether(this.nhkrxQ);
        this.ytgMq.start();
    }

    public final void qLLw0g() {
        q1ORKN(false, null);
    }

    public final void rJCQt16(Canvas canvas, String str, float f10, float f11) {
        canvas.drawText(str, f10 + this.zigsCJW, f11 + this.ca3iT, this.njNibPNp);
    }

    public final void rjljd6i() {
        zPJpxWz(false, new W7Cnq5());
    }

    public final void rtsRj(Canvas canvas) {
        String fixedText = getFixedText();
        float fMeasureText = this.njNibPNp.measureText(fixedText);
        float compoundPaddingLeft = getCompoundPaddingLeft();
        rJCQt16(canvas, fixedText, compoundPaddingLeft, getLineBounds(0, null));
        float f10 = compoundPaddingLeft + fMeasureText;
        yxejkub(canvas, getFullText(), f10, getLineBounds(0, null));
        mTWLV(canvas, f10);
    }

    public void setAnimationType(SFMiYa sFMiYa) {
        if (this.pz7TsV != null && sFMiYa != SFMiYa.NONE) {
            this.pz7TsV = sFMiYa;
        } else {
            this.pz7TsV = SFMiYa.NONE;
            setTextAnimated(false);
        }
    }

    public void setCursorAnimated(boolean z10) {
        this.qLTwSRg = z10 && !AL02fFI.aXYSYCVY(this);
    }

    public void setMaxDigitsAfterDecimal(int i10) {
        this.lxTJQA = i10;
    }

    public void setMaxDigitsBeforeDecimal(int i10) {
        this.aunfN = i10;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (!this.fdmP9GD || !this.vskcqLTQ || this.njNibPNp == null || !TextUtils.isEmpty(charSequence)) {
            super.setText(charSequence, bufferType);
            return;
        }
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(bufferType);
        this.cOkM2 = 0;
        this.sRtu3PUY = getText().length();
        int iOrdinal = this.pz7TsV.ordinal();
        if (iOrdinal == 0) {
            q1ORKN(true, rfq3aa8);
            return;
        }
        if (iOrdinal == 1) {
            oZ7qYn(true, rfq3aa8);
            return;
        }
        if (iOrdinal == 2) {
            zPJpxWz(true, rfq3aa8);
        } else if (iOrdinal != 3) {
            super.setText(charSequence, bufferType);
        } else {
            uYRSwDm(true, rfq3aa8);
        }
    }

    public void setTextAnimated(boolean z10) {
        this.fdmP9GD = z10;
        if (z10) {
            setTextColor(0);
            return;
        }
        ColorStateList colorStateList = this.zYD7SXW6;
        if (colorStateList != null) {
            setTextColor(colorStateList);
        }
    }

    public final ValueAnimator uTIfLNK0(boolean z10) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(z10 ? getPaint().measureText(getAnimText()) : 0.0f, z10 ? 0.0f : getPaint().measureText(getAnimText()));
        valueAnimatorOfFloat.addUpdateListener(new MY3jR());
        if (isCursorVisible()) {
            valueAnimatorOfFloat.addListener(new AAnYcst());
        }
        return valueAnimatorOfFloat;
    }

    public final void uYRSwDm(boolean z10, VVpVRy vVpVRy) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(z10 ? getPaint().getTextSize() : 1.0f, z10 ? 1.0f : getPaint().getTextSize());
        valueAnimatorOfFloat.setInterpolator(new OvershootInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new Lx1jI());
        AnimatorSet animatorSet = new AnimatorSet();
        this.ytgMq = animatorSet;
        if (vVpVRy != null) {
            animatorSet.addListener(vVpVRy);
        }
        this.nhkrxQ.clear();
        this.nhkrxQ.add(valueAnimatorOfFloat);
        if (this.kEFka3) {
            this.nhkrxQ.add(uTIfLNK0(z10));
        }
        this.ytgMq.playTogether(this.nhkrxQ);
        this.ytgMq.setDuration(200L);
        this.ytgMq.start();
    }

    public final void yxejkub(Canvas canvas, CharSequence charSequence, float f10, float f11) {
        canvas.drawText(charSequence, this.cOkM2, this.sRtu3PUY, f10 + this.bBHqyf, f11 + this.xnFvJEz, this.vo5p9AUA);
    }

    public final void zPJpxWz(boolean z10, VVpVRy vVpVRy) {
        int i10 = 0;
        try {
            float fMeasureText = this.njNibPNp.measureText(TextUtils.substring(getText(), 0, this.cOkM2));
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(z10 ? fMeasureText : getWidth() / 3, z10 ? getWidth() / 3 : fMeasureText);
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfFloat.setDuration(150L);
            valueAnimatorOfFloat.addUpdateListener(new GU39Hcg(fMeasureText));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(z10 ? 0.0f : (getHeight() - getCompoundPaddingBottom()) - getCompoundPaddingTop(), z10 ? (getHeight() - getCompoundPaddingBottom()) - getCompoundPaddingTop() : 0.0f);
            valueAnimatorOfFloat2.setDuration(200L);
            valueAnimatorOfFloat2.addUpdateListener(new HicDZW());
            int i11 = z10 ? this.xINpNt2d : 0;
            if (!z10) {
                i10 = this.xINpNt2d;
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i11, i10);
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.addUpdateListener(new JQAVH());
            AnimatorSet animatorSet = new AnimatorSet();
            this.ytgMq = animatorSet;
            if (vVpVRy != null) {
                animatorSet.addListener(vVpVRy);
            }
            this.nhkrxQ.clear();
            this.nhkrxQ.add(valueAnimatorOfInt);
            this.nhkrxQ.add(valueAnimatorOfFloat);
            if (this.kEFka3) {
                this.nhkrxQ.add(uTIfLNK0(z10));
            }
            this.ytgMq.playTogether(this.nhkrxQ);
            this.ytgMq.start();
        } catch (IndexOutOfBoundsException e10) {
            e10.toString();
            new net.one97.paytm.scanner.utils.JQAVH(Ec.MY3jR.eszJ2B0a()).aXYSYCVY(JmXmcSi.EXCEPTION, new net.one97.paytm.scanner.utils.LNd998w(net.one97.paytm.scanner.utils.XbU7b.EXCEPTION_ERROR, new net.one97.paytm.scanner.utils.W7Cnq5(e10).eszJ2B0a(), null));
        }
    }

    public CustomAmountAnimatedEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.fdmP9GD = true;
        this.vskcqLTQ = true;
        this.pz7TsV = SFMiYa.BOTTOM_UP;
        this.dNE3s = null;
        this.i2VlO = null;
        this.zigsCJW = 0.0f;
        this.ca3iT = 0.0f;
        this.bBHqyf = 0.0f;
        this.xnFvJEz = 0.0f;
        this.cOkM2 = 0;
        this.sRtu3PUY = 0;
        this.ytgMq = null;
        this.lw3QOa = 0.0f;
        this.qLTwSRg = false;
        this.kEFka3 = false;
        this.nhkrxQ = new ArrayList();
        this.gzG2nSGx = false;
        this.aunfN = 6;
        this.lxTJQA = 2;
        init(context, attributeSet);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public abstract class VVpVRy implements Animator.AnimatorListener {
        public VVpVRy() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public void setOnEditTextImeBackListener(U080F u080f) {
    }

    public void setRupeeVisibility(VI3TfJlk vI3TfJlk) {
    }

    public CustomAmountAnimatedEditText(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.fdmP9GD = true;
        this.vskcqLTQ = true;
        this.pz7TsV = SFMiYa.BOTTOM_UP;
        this.dNE3s = null;
        this.i2VlO = null;
        this.zigsCJW = 0.0f;
        this.ca3iT = 0.0f;
        this.bBHqyf = 0.0f;
        this.xnFvJEz = 0.0f;
        this.cOkM2 = 0;
        this.sRtu3PUY = 0;
        this.ytgMq = null;
        this.lw3QOa = 0.0f;
        this.qLTwSRg = false;
        this.kEFka3 = false;
        this.nhkrxQ = new ArrayList();
        this.gzG2nSGx = false;
        this.aunfN = 6;
        this.lxTJQA = 2;
        init(context, attributeSet);
    }
}
