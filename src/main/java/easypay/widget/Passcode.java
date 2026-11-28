package easypay.widget;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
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
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.B7egvu;
import java.util.Locale;
import wavr5b6k.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Passcode extends AppCompatEditText {
    private static final String TAG = "Passcode";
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
    protected W7Cnq5 mOnPinEnteredListener;
    protected GU39Hcg mOnTextChangedListener;
    protected ColorStateList mOriginalTextColors;
    protected int mOtpErrorColor;
    protected float mStrokeLineSelectedWidth;
    protected float mStrokeLineWidth;
    protected float mTextBottomLinePadding;
    protected Rect mTextHeight;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Passcode passcode = Passcode.this;
            passcode.setSelection(passcode.getText().length());
            View.OnClickListener onClickListener = Passcode.this.mClickListener;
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
            Passcode.this.mLastCharPaint.setTextSize(((Float) valueAnimator.getAnimatedValue()).floatValue());
            Passcode.this.postInvalidate();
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
            Passcode.this.mCharBottom[this.eszJ2B0a] = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            Passcode.this.postInvalidate();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnLongClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            Passcode passcode = Passcode.this;
            passcode.setSelection(passcode.getText().length());
            View.OnLongClickListener onLongClickListener = Passcode.this.mLongClickListener;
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
            Passcode.this.mLastCharPaint.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    public Passcode(Context context) {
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
        this.mStrokeLineWidth = 1.0f;
        this.mStrokeLineSelectedWidth = 2.0f;
        this.mAnimateOnInput = false;
        this.mAnimateOnError = false;
        this.mHasError = false;
        this.mActivateError = false;
        this.mOtpErrorColor = 0;
        this.isActive = true;
    }

    private void animateBottomUp(CharSequence charSequence, int i10) {
        float[] fArr = this.mCharBottom;
        float f10 = this.mLineCoords[i10].bottom - this.mTextBottomLinePadding;
        fArr[i10] = f10;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10 + getPaint().getTextSize(), this.mCharBottom[i10]);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new OvershootInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new N1vNRFSd(i10));
        this.mLastCharPaint.setAlpha(255);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 255);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new XbU7b());
        AnimatorSet animatorSet = new AnimatorSet();
        charSequence.length();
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
        valueAnimatorOfFloat.addUpdateListener(new LNd998w());
        getText().length();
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, qu.XbU7b.Passcode, 0, 0);
        try {
            TypedValue typedValue = new TypedValue();
            typedArrayObtainStyledAttributes.getValue(qu.XbU7b.Passcode_passcodeInputAnimStyle, typedValue);
            this.mInputAnimationType = typedValue.data;
            typedArrayObtainStyledAttributes.getValue(qu.XbU7b.Passcode_passcodeErrorAnimStyle, typedValue);
            this.mErrorAnimationType = typedValue.data;
            this.mStrokeLineWidth = typedArrayObtainStyledAttributes.getDimension(qu.XbU7b.Passcode_passcodeStrokeLineHeight, this.mStrokeLineWidth);
            this.mStrokeLineSelectedWidth = typedArrayObtainStyledAttributes.getDimension(qu.XbU7b.Passcode_passcodeStrokeLineSelectedHeight, this.mStrokeLineSelectedWidth);
            this.mCharsSpace = typedArrayObtainStyledAttributes.getDimension(qu.XbU7b.Passcode_passcodeCharacterSpacing, this.mCharsSpace);
            this.mTextBottomLinePadding = typedArrayObtainStyledAttributes.getDimension(qu.XbU7b.Passcode_passcodeTextBottomLinePadding, this.mTextBottomLinePadding);
            this.mIsCharInSquare = typedArrayObtainStyledAttributes.getBoolean(qu.XbU7b.Passcode_passcodeBackgroundIsSquare, this.mIsCharInSquare);
            this.mCharBackground = typedArrayObtainStyledAttributes.getDrawable(qu.XbU7b.Passcode_passcodeBackgroundDrawable);
            this.mOtpErrorColor = typedArrayObtainStyledAttributes.getColor(qu.XbU7b.Passcode_passcodeErrorTextColor, -7829368);
            this.mLineErrorTextColor = typedArrayObtainStyledAttributes.getColor(qu.XbU7b.Passcode_passcodeLineErrorColor, getTextColors().getColorForState(new int[]{R.attr.state_active}, Color.parseColor("#fd5c5c")));
            this.mLineFocusedColor = typedArrayObtainStyledAttributes.getColor(qu.XbU7b.Passcode_passcodeLineFocusedColor, getTextColors().getColorForState(new int[]{R.attr.state_focused}, -12303292));
            this.mLineNextCharColor = typedArrayObtainStyledAttributes.getColor(qu.XbU7b.Passcode_passcodeLineNextCharColor, getTextColors().getColorForState(new int[]{R.attr.state_focused}, -12303292));
            this.mLineUnFocusedColor = typedArrayObtainStyledAttributes.getColor(qu.XbU7b.Passcode_passcodeLineUnFocusedColor, getTextColors().getColorForState(new int[]{R.attr.state_active}, -7829368));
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
            super.setCustomSelectionActionModeCallback(new MY3jR());
            super.setOnClickListener(new AAnYcst());
            super.setOnLongClickListener(new RFQ3AA8());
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
        Paint paint;
        int i12;
        int i13;
        if (this.mHasError) {
            paint = this.mLinesPaint;
            i12 = this.mLineErrorTextColor;
        } else {
            if (isFocused()) {
                this.mLinesPaint.setStrokeWidth(this.mStrokeLineSelectedWidth);
                if (i10 == i11 || (i11 == (i13 = this.mMaxCharLength) && i10 == i13 - 1 && this.isActive)) {
                    paint = this.mLinesPaint;
                    i12 = this.mLineNextCharColor;
                } else if (i10 < i11) {
                    paint = this.mLinesPaint;
                    i12 = this.mLineFocusedColor;
                }
            } else {
                this.mLinesPaint.setStrokeWidth(this.mStrokeLineWidth);
            }
            paint = this.mLinesPaint;
            i12 = this.mLineUnFocusedColor;
        }
        paint.setColor(i12);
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
        int i10;
        float f10;
        float f11;
        Paint paint;
        Canvas canvas3;
        CharSequence fullText = getFullText();
        int length = fullText.length();
        float[] fArr = this.mCharDrawSize;
        if (length > fArr.length) {
            length = fArr.length;
        }
        int i11 = length;
        getPaint().getTextWidths(fullText, 0, i11, this.mCharDrawSize);
        int i12 = 0;
        while (i12 < this.mAllowedNumChars) {
            if (this.mCharBackground != null) {
                updateDrawableState(i12 < i11, i12 == i11);
                Drawable drawable = this.mCharBackground;
                RectF rectF = this.mLineCoords[i12];
                drawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                canvas2 = canvas;
                this.mCharBackground.draw(canvas2);
            } else {
                canvas2 = canvas;
            }
            float f12 = this.mLineCoords[i12].left + (this.mCharSize / 2.0f);
            if (i11 > i12) {
                if (this.mAnimateOnInput && i12 == i11 - 1) {
                    i10 = i12 + 1;
                    f10 = f12 - (this.mCharDrawSize[i12] / 2.0f);
                    f11 = this.mCharBottom[i12];
                    paint = this.mLastCharPaint;
                    canvas3 = canvas2;
                } else {
                    i10 = i12 + 1;
                    f10 = f12 - (this.mCharDrawSize[i12] / 2.0f);
                    f11 = this.mCharBottom[i12];
                    paint = this.mCharPaint;
                    canvas3 = canvas;
                }
                canvas3.drawText(fullText, i12, i10, f10, f11, paint);
            }
            if (this.mCharBackground == null) {
                updateColorForLines(i12, i11);
                RectF rectF2 = this.mLineCoords[i12];
                canvas.drawLine(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, this.mLinesPaint);
            }
            i12++;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        float fConvertDpToPixel;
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
        float f11 = width;
        if (f10 < 0.0f) {
            fConvertDpToPixel = f11 / ((this.mAllowedNumChars * 2.0f) - 1.0f);
        } else {
            float f12 = this.mAllowedNumChars;
            fConvertDpToPixel = ((f11 - (f10 * (f12 - 1.0f))) / f12) + convertDpToPixel(2);
        }
        this.mCharSize = fConvertDpToPixel;
        int i14 = (int) this.mAllowedNumChars;
        this.mLineCoords = new RectF[i14];
        this.mCharBottom = new float[i14];
        int height = getHeight() - getPaddingBottom();
        int i15 = 1;
        if (VI3TfJlk.eszJ2B0a(Locale.getDefault()) == 1) {
            iGA0EO = (int) ((getWidth() - B7egvu.gA0EO(this)) - this.mCharSize);
            i15 = -1;
        } else {
            iGA0EO = B7egvu.gA0EO(this) + convertDpToPixel(2);
        }
        for (int i16 = 0; i16 < this.mAllowedNumChars; i16++) {
            float f13 = iGA0EO;
            float f14 = height;
            this.mLineCoords[i16] = new RectF(f13, f14, this.mCharSize + f13, f14);
            if (this.mCharBackground != null) {
                if (this.mIsCharInSquare) {
                    this.mLineCoords[i16].top = getPaddingTop();
                    RectF rectF = this.mLineCoords[i16];
                    rectF.right = rectF.height() + f13;
                } else {
                    this.mLineCoords[i16].top -= this.mTextHeight.height() + (this.mTextBottomLinePadding * 2.0f);
                }
            }
            float f15 = this.mCharsSpace;
            iGA0EO = (int) (f15 < 0.0f ? f13 + (i15 * this.mCharSize * 2.0f) : f13 + (i15 * (this.mCharSize + f15)));
            this.mCharBottom[i16] = this.mLineCoords[i16].bottom - this.mTextBottomLinePadding;
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        setError(false);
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
        boolean zOnTextContextMenuItem = super.onTextContextMenuItem(i10);
        if (i10 != 16908322) {
            return zOnTextContextMenuItem;
        }
        throw null;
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

    public void updateDrawableState(boolean z10, boolean z11) {
        if (this.mHasError) {
            this.mCharBackground.setState(new int[]{R.attr.state_active});
            return;
        }
        if (!isFocused()) {
            this.mCharBackground.setState(new int[]{-16842908});
            return;
        }
        this.mCharBackground.setState(new int[]{R.attr.state_focused});
        if (z11) {
            this.mCharBackground.setState(new int[]{R.attr.state_focused, R.attr.state_selected});
        } else if (z10) {
            this.mCharBackground.setState(new int[]{R.attr.state_focused, R.attr.state_checked});
        }
    }

    public Passcode(Context context, AttributeSet attributeSet) {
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
    public void setError(CharSequence charSequence, Drawable drawable) {
    }

    public Passcode(Context context, AttributeSet attributeSet, int i10) {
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

    public void setError(boolean z10) {
        this.mHasError = z10;
    }

    public Passcode(Context context, AttributeSet attributeSet, int i10, int i11) {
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
}
