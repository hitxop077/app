package net.one97.paytm.nativesdk.transcation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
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
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.B7egvu;
import java.util.Locale;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import wavr5b6k.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class OtpEditText extends AppCompatEditText {
    private static final String TAG = "OtpEditText";
    private boolean isActive;
    protected boolean mActivateError;
    protected float mAllowedNumChars;
    protected boolean mAnimateOnError;
    protected boolean mAnimateOnInput;
    protected Drawable mCharBackground;
    protected float[] mCharBottom;
    private float[] mCharDrawSize;
    protected Paint mCharPaint;
    protected float mCharSize;
    protected float mCharsSpace;
    protected View.OnClickListener mClickListener;
    protected int mErrorAnimationType;
    protected boolean mHasError;
    protected int mInputAnimationType;
    protected boolean mIsCharInSquare;
    protected Paint mLastCharPaint;
    protected RectF[] mLineCoords;
    protected int mLineErrorTextColor;
    protected int mLineFocusedColor;
    protected int mLineNextCharColor;
    protected int mLineUnFocusedColor;
    protected Paint mLinesPaint;
    protected View.OnLongClickListener mLongClickListener;
    protected String mMask;
    protected StringBuilder mMaskChars;
    protected int mMaxCharLength;
    protected OnOtpEnteredListener mOnPinEnteredListener;
    protected OnTextChangedListener mOnTextChangedListener;
    protected ColorStateList mOriginalTextColors;
    protected int mOtpErrorColor;
    protected float mStrokeLineSelectedWidth;
    protected float mStrokeLineWidth;
    protected float mTextBottomLinePadding;
    protected Rect mTextHeight;

    /* JADX INFO: compiled from: Obfuscated */
    public interface OnOtpEnteredListener {
        void onOtpCompleted(CharSequence charSequence);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface OnTextChangedListener {
        void onTextChanged();

        void onTextPasted();
    }

    public OtpEditText(Context context) {
        super(context);
        this.mMaxCharLength = 6;
        this.mTextHeight = new Rect();
        this.mIsCharInSquare = false;
        this.mMask = null;
        this.mMaskChars = null;
        this.mInputAnimationType = 0;
        this.mErrorAnimationType = 0;
        this.mCharsSpace = 24.0f;
        this.mAllowedNumChars = 6.0f;
        this.mTextBottomLinePadding = 8.0f;
        this.mOnPinEnteredListener = null;
        this.mOnTextChangedListener = null;
        this.mStrokeLineWidth = 1.0f;
        this.mStrokeLineSelectedWidth = 2.0f;
        this.mAnimateOnInput = false;
        this.mAnimateOnError = false;
        this.mHasError = false;
        this.mActivateError = false;
        this.mOtpErrorColor = 0;
        this.isActive = true;
    }

    private void animateBottomUp(CharSequence charSequence, final int i10) {
        float[] fArr = this.mCharBottom;
        float f10 = this.mLineCoords[i10].bottom - this.mTextBottomLinePadding;
        fArr[i10] = f10;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10 + getPaint().getTextSize(), this.mCharBottom[i10]);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new OvershootInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.nativesdk.transcation.OtpEditText.6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                OtpEditText.this.mCharBottom[i10] = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                OtpEditText.this.invalidate();
            }
        });
        this.mLastCharPaint.setAlpha(255);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 255);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.nativesdk.transcation.OtpEditText.7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                OtpEditText.this.mLastCharPaint.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        if (charSequence.length() == this.mMaxCharLength && this.mOnPinEnteredListener != null) {
            animatorSet.addListener(new Animator.AnimatorListener() { // from class: net.one97.paytm.nativesdk.transcation.OtpEditText.8
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    OtpEditText otpEditText = OtpEditText.this;
                    otpEditText.mOnPinEnteredListener.onOtpCompleted(otpEditText.getText());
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
            });
        }
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfInt);
        animatorSet.start();
    }

    private void animateBounceOnError() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(1000L);
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, "translationY", 0.0f, 0.0f, -30.0f, 0.0f, -15.0f, 0.0f, 0.0f));
        animatorSet.start();
    }

    private void animatePopIn() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, getPaint().getTextSize());
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new OvershootInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.nativesdk.transcation.OtpEditText.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                OtpEditText.this.mLastCharPaint.setTextSize(((Float) valueAnimator.getAnimatedValue()).floatValue());
                OtpEditText.this.invalidate();
            }
        });
        if (getText().length() == this.mMaxCharLength && this.mOnPinEnteredListener != null) {
            valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: net.one97.paytm.nativesdk.transcation.OtpEditText.5
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    OtpEditText otpEditText = OtpEditText.this;
                    otpEditText.mOnPinEnteredListener.onOtpCompleted(otpEditText.getText());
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
            });
        }
        valueAnimatorOfFloat.start();
    }

    private void animateShakeOnError() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(1000L);
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, "translationX", 0.0f, 25.0f, -25.0f, 25.0f, -25.0f, 15.0f, -15.0f, 6.0f, -6.0f, 0.0f));
        animatorSet.start();
    }

    private int convertDpToPixel(int i10) {
        return (int) TypedValue.applyDimension(1, i10, getContext().getApplicationContext().getResources().getDisplayMetrics());
    }

    private CharSequence getFullText() {
        return this.mMask == null ? getText() : getMaskChars();
    }

    private StringBuilder getMaskChars() {
        if (this.mMaskChars == null) {
            this.mMaskChars = new StringBuilder();
        }
        int length = getText().length();
        while (this.mMaskChars.length() != length) {
            if (this.mMaskChars.length() < length) {
                this.mMaskChars.append(this.mMask);
            } else {
                StringBuilder sb2 = this.mMaskChars;
                sb2.deleteCharAt(sb2.length() - 1);
            }
        }
        return this.mMaskChars;
    }

    private void init(Context context, AttributeSet attributeSet) {
        float f10 = context.getResources().getDisplayMetrics().density;
        this.mStrokeLineWidth *= f10;
        this.mStrokeLineSelectedWidth *= f10;
        this.mCharsSpace *= f10;
        this.mTextBottomLinePadding = f10 * this.mTextBottomLinePadding;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.OtpEditText, 0, 0);
        try {
            TypedValue typedValue = new TypedValue();
            typedArrayObtainStyledAttributes.getValue(R.styleable.OtpEditText_otpInputAnimStyle, typedValue);
            this.mInputAnimationType = typedValue.data;
            typedArrayObtainStyledAttributes.getValue(R.styleable.OtpEditText_otpErrorAnimStyle, typedValue);
            this.mErrorAnimationType = typedValue.data;
            this.mStrokeLineWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.OtpEditText_otpStrokeLineHeight, this.mStrokeLineWidth);
            this.mStrokeLineSelectedWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.OtpEditText_otpStrokeLineSelectedHeight, this.mStrokeLineSelectedWidth);
            this.mCharsSpace = typedArrayObtainStyledAttributes.getDimension(R.styleable.OtpEditText_otpCharacterSpacing, this.mCharsSpace);
            this.mTextBottomLinePadding = typedArrayObtainStyledAttributes.getDimension(R.styleable.OtpEditText_otpTextBottomLinePadding, this.mTextBottomLinePadding);
            this.mIsCharInSquare = typedArrayObtainStyledAttributes.getBoolean(R.styleable.OtpEditText_otpBackgroundIsSquare, this.mIsCharInSquare);
            this.mCharBackground = typedArrayObtainStyledAttributes.getDrawable(R.styleable.OtpEditText_otpBackgroundDrawable);
            int i10 = R.styleable.OtpEditText_otpErrorTextColor;
            int i11 = Kc.AAnYcst.textNeutralMedium;
            int i12 = R.color.pg_text_neutral_medium;
            this.mOtpErrorColor = typedArrayObtainStyledAttributes.getColor(i10, SafeColors.color(context, i11, i12));
            this.mLineErrorTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.OtpEditText_otpLineErrorColor, getTextColors().getColorForState(new int[]{android.R.attr.state_active}, SafeColors.color(context, Kc.AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong)));
            int i13 = R.styleable.OtpEditText_otpLineFocusedColor;
            ColorStateList textColors = getTextColors();
            int[] iArr = {android.R.attr.state_focused};
            int i14 = Kc.AAnYcst.textNeutralModerate;
            int i15 = R.color.pg_text_neutral_moderate;
            this.mLineFocusedColor = typedArrayObtainStyledAttributes.getColor(i13, textColors.getColorForState(iArr, SafeColors.color(context, i14, i15)));
            this.mLineNextCharColor = typedArrayObtainStyledAttributes.getColor(R.styleable.OtpEditText_otpLineNextCharColor, getTextColors().getColorForState(new int[]{android.R.attr.state_focused}, SafeColors.color(context, i14, i15)));
            this.mLineUnFocusedColor = typedArrayObtainStyledAttributes.getColor(R.styleable.OtpEditText_otpLineUnFocusedColor, getTextColors().getColorForState(new int[]{android.R.attr.state_active}, SafeColors.color(context, i11, i12)));
            typedArrayObtainStyledAttributes.recycle();
            this.mCharPaint = new Paint(getPaint());
            this.mLastCharPaint = new Paint(getPaint());
            Paint paint = new Paint(getPaint());
            this.mLinesPaint = paint;
            paint.setStrokeWidth(this.mStrokeLineWidth);
            setBackgroundResource(0);
            int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLength", 6);
            this.mMaxCharLength = attributeIntValue;
            float f11 = attributeIntValue;
            this.mAllowedNumChars = f11;
            this.mCharDrawSize = new float[(int) f11];
            super.setCustomSelectionActionModeCallback(new ActionMode.Callback() { // from class: net.one97.paytm.nativesdk.transcation.OtpEditText.1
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
            });
            setCursorVisible(false);
            super.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.transcation.OtpEditText.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    OtpEditText otpEditText = OtpEditText.this;
                    otpEditText.setSelection(otpEditText.getText().length());
                    View.OnClickListener onClickListener = OtpEditText.this.mClickListener;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                }
            });
            super.setOnLongClickListener(new View.OnLongClickListener() { // from class: net.one97.paytm.nativesdk.transcation.OtpEditText.3
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    OtpEditText otpEditText = OtpEditText.this;
                    otpEditText.setSelection(otpEditText.getText().length());
                    View.OnLongClickListener onLongClickListener = OtpEditText.this.mLongClickListener;
                    if (onLongClickListener == null) {
                        return false;
                    }
                    return onLongClickListener.onLongClick(view);
                }
            });
            if ((getInputType() & 128) == 128 || (getInputType() & 16) == 16) {
                this.mMask = "●";
            }
            if (!TextUtils.isEmpty(this.mMask)) {
                this.mMaskChars = getMaskChars();
            }
            getPaint().getTextBounds("|", 0, 1, this.mTextHeight);
            this.mAnimateOnInput = this.mInputAnimationType > -1;
            this.mAnimateOnError = this.mErrorAnimationType > -1;
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    private void updateColorForLines(int i10, int i11) {
        int i12;
        if (this.mHasError) {
            this.mLinesPaint.setColor(this.mLineErrorTextColor);
            return;
        }
        if (!isFocused()) {
            this.mLinesPaint.setStrokeWidth(this.mStrokeLineWidth);
            this.mLinesPaint.setColor(this.mLineUnFocusedColor);
            return;
        }
        this.mLinesPaint.setStrokeWidth(this.mStrokeLineSelectedWidth);
        if (i10 == i11 || (i11 == (i12 = this.mMaxCharLength) && i10 == i12 - 1 && this.isActive)) {
            this.mLinesPaint.setColor(this.mLineNextCharColor);
        } else if (i10 < i11) {
            this.mLinesPaint.setColor(this.mLineFocusedColor);
        } else {
            this.mLinesPaint.setColor(this.mLineUnFocusedColor);
        }
    }

    public void activateOtpError() {
        this.mActivateError = true;
        this.mHasError = true;
        this.mCharPaint.setColor(this.mOtpErrorColor);
        this.mLastCharPaint.setColor(this.mOtpErrorColor);
        invalidate();
        if (this.mAnimateOnError) {
            if (this.mErrorAnimationType == 0) {
                animateShakeOnError();
            } else {
                animateBounceOnError();
            }
        }
    }

    public void animateText(boolean z10) {
        this.mAnimateOnInput = z10;
    }

    public void focus() {
        requestFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(this, 0);
        }
    }

    @Override // android.widget.TextView
    public CharSequence getError() {
        return super.getError();
    }

    public boolean isActive() {
        return this.isActive;
    }

    public boolean isError() {
        return this.mHasError;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        CharSequence fullText = getFullText();
        int length = fullText.length();
        float[] fArr = this.mCharDrawSize;
        if (length > fArr.length) {
            length = fArr.length;
        }
        int i10 = length;
        getPaint().getTextWidths(fullText, 0, i10, this.mCharDrawSize);
        int i11 = 0;
        while (i11 < this.mAllowedNumChars) {
            if (this.mCharBackground != null) {
                updateDrawableState(i11 < i10, i11 == i10);
                Drawable drawable = this.mCharBackground;
                RectF rectF = this.mLineCoords[i11];
                drawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                canvas2 = canvas;
                this.mCharBackground.draw(canvas2);
            } else {
                canvas2 = canvas;
            }
            float f10 = this.mLineCoords[i11].left + (this.mCharSize / 2.0f);
            if (i10 > i11) {
                if (this.mAnimateOnInput && i11 == i10 - 1) {
                    canvas2.drawText(fullText, i11, i11 + 1, f10 - (this.mCharDrawSize[i11] / 2.0f), this.mCharBottom[i11], this.mLastCharPaint);
                } else {
                    canvas.drawText(fullText, i11, i11 + 1, f10 - (this.mCharDrawSize[i11] / 2.0f), this.mCharBottom[i11], this.mCharPaint);
                }
            }
            if (this.mCharBackground == null) {
                updateColorForLines(i11, i10);
                RectF rectF2 = this.mLineCoords[i11];
                canvas.drawLine(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, this.mLinesPaint);
            }
            i11++;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        int iGA0EO;
        super.onSizeChanged(i10, i11, i12, i13);
        ColorStateList textColors = getTextColors();
        this.mOriginalTextColors = textColors;
        if (textColors != null) {
            this.mLastCharPaint.setColor(textColors.getDefaultColor());
            this.mCharPaint.setColor(this.mOriginalTextColors.getDefaultColor());
        }
        int width = (getWidth() - B7egvu.jdF33N(this)) - B7egvu.gA0EO(this);
        float f10 = this.mCharsSpace;
        if (f10 < 0.0f) {
            this.mCharSize = width / ((this.mAllowedNumChars * 2.0f) - 1.0f);
        } else {
            float f11 = this.mAllowedNumChars;
            this.mCharSize = ((width - (f10 * (f11 - 1.0f))) / f11) + convertDpToPixel(2);
        }
        float f12 = this.mAllowedNumChars;
        this.mLineCoords = new RectF[(int) f12];
        this.mCharBottom = new float[(int) f12];
        int height = getHeight() - getPaddingBottom();
        int i14 = 1;
        if (VI3TfJlk.eszJ2B0a(Locale.getDefault()) == 1) {
            iGA0EO = (int) ((getWidth() - B7egvu.gA0EO(this)) - this.mCharSize);
            i14 = -1;
        } else {
            iGA0EO = B7egvu.gA0EO(this) + convertDpToPixel(2);
        }
        for (int i15 = 0; i15 < this.mAllowedNumChars; i15++) {
            float f13 = iGA0EO;
            float f14 = height;
            this.mLineCoords[i15] = new RectF(f13, f14, this.mCharSize + f13, f14);
            if (this.mCharBackground != null) {
                if (this.mIsCharInSquare) {
                    this.mLineCoords[i15].top = getPaddingTop();
                    RectF rectF = this.mLineCoords[i15];
                    rectF.right = rectF.height() + f13;
                } else {
                    this.mLineCoords[i15].top -= this.mTextHeight.height() + (this.mTextBottomLinePadding * 2.0f);
                }
            }
            float f15 = this.mCharsSpace;
            iGA0EO = (int) (f15 < 0.0f ? f13 + (i14 * this.mCharSize * 2.0f) : f13 + (i14 * (this.mCharSize + f15)));
            this.mCharBottom[i15] = this.mLineCoords[i15].bottom - this.mTextBottomLinePadding;
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        setError(false);
        OnTextChangedListener onTextChangedListener = this.mOnTextChangedListener;
        if (onTextChangedListener != null) {
            onTextChangedListener.onTextChanged();
        }
        if (this.mActivateError || this.mHasError) {
            this.mActivateError = false;
            this.mHasError = false;
            ColorStateList colorStateList = this.mOriginalTextColors;
            if (colorStateList != null) {
                this.mLastCharPaint.setColor(colorStateList.getDefaultColor());
                this.mCharPaint.setColor(this.mOriginalTextColors.getDefaultColor());
            }
        }
        if (this.mLineCoords == null || !this.mAnimateOnInput) {
            if (this.mOnPinEnteredListener == null || charSequence.length() != this.mMaxCharLength) {
                return;
            }
            this.mOnPinEnteredListener.onOtpCompleted(charSequence);
            return;
        }
        int i13 = this.mInputAnimationType;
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
        OnTextChangedListener onTextChangedListener;
        boolean zOnTextContextMenuItem = super.onTextContextMenuItem(i10);
        if (i10 == 16908322 && (onTextChangedListener = this.mOnTextChangedListener) != null) {
            onTextChangedListener.onTextPasted();
        }
        return zOnTextContextMenuItem;
    }

    public void setActive(boolean z10) {
        this.isActive = z10;
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        throw new RuntimeException("setCustomSelectionActionModeCallback() is not allowed.");
    }

    public void setMaxLength(int i10) {
        this.mMaxCharLength = i10;
        float f10 = i10;
        this.mAllowedNumChars = f10;
        this.mCharDrawSize = new float[(int) f10];
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i10)});
        setText((CharSequence) null);
        invalidate();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.mClickListener = onClickListener;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.mLongClickListener = onLongClickListener;
    }

    public void setOnPinEnteredListener(OnOtpEnteredListener onOtpEnteredListener) {
        this.mOnPinEnteredListener = onOtpEnteredListener;
    }

    public void setOnTextChangedListener(OnTextChangedListener onTextChangedListener) {
        this.mOnTextChangedListener = onTextChangedListener;
    }

    public void updateDrawableState(boolean z10, boolean z11) {
        if (this.mHasError) {
            this.mCharBackground.setState(new int[]{android.R.attr.state_active});
            return;
        }
        if (!isFocused()) {
            this.mCharBackground.setState(new int[]{-16842908});
            return;
        }
        this.mCharBackground.setState(new int[]{android.R.attr.state_focused});
        if (z11) {
            this.mCharBackground.setState(new int[]{android.R.attr.state_focused, android.R.attr.state_selected});
        } else if (z10) {
            this.mCharBackground.setState(new int[]{android.R.attr.state_focused, android.R.attr.state_checked});
        }
    }

    @Override // android.widget.TextView
    public void setError(CharSequence charSequence, Drawable drawable) {
    }

    public void setError(boolean z10) {
        this.mHasError = z10;
    }

    public OtpEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMaxCharLength = 6;
        this.mTextHeight = new Rect();
        this.mIsCharInSquare = false;
        this.mMask = null;
        this.mMaskChars = null;
        this.mInputAnimationType = 0;
        this.mErrorAnimationType = 0;
        this.mCharsSpace = 24.0f;
        this.mAllowedNumChars = 6.0f;
        this.mTextBottomLinePadding = 8.0f;
        this.mOnPinEnteredListener = null;
        this.mOnTextChangedListener = null;
        this.mStrokeLineWidth = 1.0f;
        this.mStrokeLineSelectedWidth = 2.0f;
        this.mAnimateOnInput = false;
        this.mAnimateOnError = false;
        this.mHasError = false;
        this.mActivateError = false;
        this.mOtpErrorColor = 0;
        this.isActive = true;
        init(context, attributeSet);
    }

    @Override // android.widget.TextView
    public void setError(CharSequence charSequence) {
    }

    public OtpEditText(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mMaxCharLength = 6;
        this.mTextHeight = new Rect();
        this.mIsCharInSquare = false;
        this.mMask = null;
        this.mMaskChars = null;
        this.mInputAnimationType = 0;
        this.mErrorAnimationType = 0;
        this.mCharsSpace = 24.0f;
        this.mAllowedNumChars = 6.0f;
        this.mTextBottomLinePadding = 8.0f;
        this.mOnPinEnteredListener = null;
        this.mOnTextChangedListener = null;
        this.mStrokeLineWidth = 1.0f;
        this.mStrokeLineSelectedWidth = 2.0f;
        this.mAnimateOnInput = false;
        this.mAnimateOnError = false;
        this.mHasError = false;
        this.mActivateError = false;
        this.mOtpErrorColor = 0;
        this.isActive = true;
        init(context, attributeSet);
    }

    public OtpEditText(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        this.mMaxCharLength = 6;
        this.mTextHeight = new Rect();
        this.mIsCharInSquare = false;
        this.mMask = null;
        this.mMaskChars = null;
        this.mInputAnimationType = 0;
        this.mErrorAnimationType = 0;
        this.mCharsSpace = 24.0f;
        this.mAllowedNumChars = 6.0f;
        this.mTextBottomLinePadding = 8.0f;
        this.mOnPinEnteredListener = null;
        this.mOnTextChangedListener = null;
        this.mStrokeLineWidth = 1.0f;
        this.mStrokeLineSelectedWidth = 2.0f;
        this.mAnimateOnInput = false;
        this.mAnimateOnError = false;
        this.mHasError = false;
        this.mActivateError = false;
        this.mOtpErrorColor = 0;
        this.isActive = true;
        init(context, attributeSet);
    }
}
