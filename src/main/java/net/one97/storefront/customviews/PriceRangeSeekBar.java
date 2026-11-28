package net.one97.storefront.customviews;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.widget.AppCompatImageView;
import easypay.manager.Constants;
import java.lang.Number;
import java.math.BigDecimal;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class PriceRangeSeekBar<T extends Number> extends AppCompatImageView {
    public static final int ACTION_POINTER_INDEX_MASK = 65280;
    public static final int ACTION_POINTER_INDEX_SHIFT = 8;
    public static final int ACTION_POINTER_UP = 6;
    private static final int DEFAULT_TEXT_DISTANCE_TO_BUTTON_IN_DP = 8;
    private static final int DEFAULT_TEXT_DISTANCE_TO_TOP_IN_DP = 8;
    private static final int DEFAULT_TEXT_SIZE_IN_DP = 14;
    public static final int HEIGHT_IN_DP = 24;
    private static final int INITIAL_PADDING_IN_DP = 5;
    public static final int INVALID_POINTER_ID = 255;
    private static final int LINE_HEIGHT_IN_DP = 4;
    private T absoluteMaxValue;
    private double absoluteMaxValuePrim;
    private T absoluteMinValue;
    private double absoluteMinValuePrim;
    private int activeRangeColor;
    private float initialPadding;
    private OnRangeSeekBarChangeListener<T> listener;
    private int mActivePointerId;
    private float mDownMotionX;
    private boolean mIsDragging;
    private RectF mRect;
    private int mScaledTouchSlop;
    private boolean mSingleThumb;
    private int mTextOffset;
    private int mTextSize;
    private double normalizedMaxValue;
    private double normalizedMinValue;
    private boolean notifyWhileDragging;
    private NumberType numberType;
    private float padding;
    private final Paint paint;
    private Thumb pressedThumb;
    private int thumbCenterColor;
    private Bitmap thumbDisabledImage;
    private final float thumbHalfHeight;
    private final float thumbHalfWidth;
    private Bitmap thumbImage;
    private Bitmap thumbPressedImage;
    private final float thumbWidth;
    public static final Integer DEFAULT_MINIMUM = 0;
    public static final Integer DEFAULT_MAXIMUM = 100;
    public static final int DEFAULT_COLOR = Color.argb(255, 51, 181, 229);
    static boolean isDarkMode = false;

    /* JADX INFO: renamed from: net.one97.storefront.customviews.PriceRangeSeekBar$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$net$one97$storefront$customviews$PriceRangeSeekBar$NumberType;

        static {
            int[] iArr = new int[NumberType.values().length];
            $SwitchMap$net$one97$storefront$customviews$PriceRangeSeekBar$NumberType = iArr;
            try {
                iArr[NumberType.LONG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$net$one97$storefront$customviews$PriceRangeSeekBar$NumberType[NumberType.DOUBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$net$one97$storefront$customviews$PriceRangeSeekBar$NumberType[NumberType.INTEGER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$net$one97$storefront$customviews$PriceRangeSeekBar$NumberType[NumberType.FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$net$one97$storefront$customviews$PriceRangeSeekBar$NumberType[NumberType.SHORT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$net$one97$storefront$customviews$PriceRangeSeekBar$NumberType[NumberType.BYTE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$net$one97$storefront$customviews$PriceRangeSeekBar$NumberType[NumberType.BIG_DECIMAL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum NumberType {
        LONG,
        DOUBLE,
        INTEGER,
        FLOAT,
        SHORT,
        BYTE,
        BIG_DECIMAL;

        public static <E extends Number> NumberType fromNumber(E e10) {
            if (e10 instanceof Long) {
                return LONG;
            }
            if (e10 instanceof Double) {
                return DOUBLE;
            }
            if (e10 instanceof Integer) {
                return INTEGER;
            }
            if (e10 instanceof Float) {
                return FLOAT;
            }
            if (e10 instanceof Short) {
                return SHORT;
            }
            if (e10 instanceof Byte) {
                return BYTE;
            }
            if (e10 instanceof BigDecimal) {
                return BIG_DECIMAL;
            }
            throw new IllegalArgumentException("Number class '" + e10.getClass().getName() + "' is not supported");
        }

        public Number toNumber(double d10) {
            switch (AnonymousClass1.$SwitchMap$net$one97$storefront$customviews$PriceRangeSeekBar$NumberType[ordinal()]) {
                case 1:
                    return Long.valueOf((long) d10);
                case 2:
                    return Double.valueOf(d10);
                case 3:
                    return Integer.valueOf((int) d10);
                case 4:
                    return Float.valueOf((float) d10);
                case 5:
                    return Short.valueOf((short) d10);
                case 6:
                    return Byte.valueOf((byte) d10);
                case 7:
                    return BigDecimal.valueOf(d10);
                default:
                    throw new InstantiationError("can't convert " + this + " to a Number object");
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface OnRangeSeekBarChangeListener<T> {
        void onRangeSeekBarValuesChanged(PriceRangeSeekBar<?> priceRangeSeekBar, T t10, T t11);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum Thumb {
        MIN,
        MAX
    }

    public PriceRangeSeekBar(Context context) {
        super(context);
        this.paint = new Paint(1);
        Resources resources = getResources();
        int i10 = R.drawable.sf_price_range_new;
        this.thumbImage = BitmapFactory.decodeResource(resources, i10);
        this.thumbPressedImage = BitmapFactory.decodeResource(getResources(), i10);
        this.thumbDisabledImage = BitmapFactory.decodeResource(getResources(), i10);
        float width = this.thumbImage.getWidth();
        this.thumbWidth = width;
        this.thumbHalfWidth = width * 0.5f;
        this.thumbHalfHeight = this.thumbImage.getHeight() * 0.5f;
        this.normalizedMinValue = 0.0d;
        this.normalizedMaxValue = 1.0d;
        this.pressedThumb = null;
        this.notifyWhileDragging = false;
        this.mActivePointerId = 255;
        this.activeRangeColor = 0;
        this.thumbCenterColor = 0;
    }

    private void attemptClaimDrag() {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
    }

    public static int dpToPx(Context context, int i10) {
        return Math.round(i10 * getPixelScaleFactor(context));
    }

    private void drawThumb(float f10, boolean z10, Canvas canvas, boolean z11) {
        float f11 = this.mTextOffset + this.thumbHalfHeight;
        int color = this.paint.getColor();
        Paint paint = this.paint;
        int color2 = this.activeRangeColor;
        if (color2 == 0) {
            color2 = SFArtifact.getInstance().getContext().getResources().getColor(R.color.color_004299);
        }
        paint.setColor(color2);
        canvas.drawCircle(f10, f11, this.thumbHalfWidth, this.paint);
        Paint paint2 = this.paint;
        int color3 = this.thumbCenterColor;
        if (color3 == 0) {
            color3 = SFArtifact.getInstance().getContext().getResources().getColor(R.color.sf_white);
        }
        paint2.setColor(color3);
        canvas.drawCircle(f10, f11, this.thumbHalfWidth * 0.47f, this.paint);
        this.paint.setColor(color);
    }

    private Thumb evalPressedThumb(float f10) {
        boolean zIsInThumbRange = isInThumbRange(f10, this.normalizedMinValue);
        boolean zIsInThumbRange2 = isInThumbRange(f10, this.normalizedMaxValue);
        if (zIsInThumbRange && zIsInThumbRange2) {
            return f10 / ((float) getWidth()) > 0.5f ? Thumb.MIN : Thumb.MAX;
        }
        if (zIsInThumbRange) {
            return Thumb.MIN;
        }
        if (zIsInThumbRange2) {
            return Thumb.MAX;
        }
        return null;
    }

    private T extractNumericValueFromAttributes(TypedArray typedArray, int i10, int i11) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i10);
        if (typedValuePeekValue == null) {
            return Integer.valueOf(i11);
        }
        return typedValuePeekValue.type == 4 ? Float.valueOf(typedArray.getFloat(i10, i11)) : Integer.valueOf(typedArray.getInteger(i10, i11));
    }

    public static void filterCustomAction(PriceRangeSeekBar priceRangeSeekBar, CustomAction customAction) {
        isDarkMode = CustomActionHelper.INSTANCE.isDarkModeEnabled(customAction);
        priceRangeSeekBar.activeRangeColor = SFPaletteUtility.resolveColor(priceRangeSeekBar.getContext(), SFPaletteUtility.createSfBgColor(SFPalette.BG.CTA_PRIMARY_STRONG, R.color.color_004299, null, customAction));
        priceRangeSeekBar.thumbCenterColor = SFPaletteUtility.resolveColor(priceRangeSeekBar.getContext(), SFPaletteUtility.createSfBgColor(SFPalette.BG.VIEW_BG_COLOR, R.color.sf_white, null, customAction));
        priceRangeSeekBar.invalidate();
    }

    private static float getPixelScaleFactor(Context context) {
        return context.getResources().getDisplayMetrics().xdpi / 160.0f;
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            setRangeToDefaultValues();
        } else {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.PriceSeekBar, 0, 0);
            setRangeValues(extractNumericValueFromAttributes(typedArrayObtainStyledAttributes, R.styleable.PriceSeekBar_absoluteMinValue, DEFAULT_MINIMUM.intValue()), extractNumericValueFromAttributes(typedArrayObtainStyledAttributes, R.styleable.PriceSeekBar_absoluteMaxValue, DEFAULT_MAXIMUM.intValue()));
            this.mSingleThumb = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PriceSeekBar_singleThumb, false);
            typedArrayObtainStyledAttributes.recycle();
        }
        setValuePrimAndNumberType();
        this.initialPadding = dpToPx(context, 5);
        this.mTextSize = dpToPx(context, 14);
        this.mTextOffset = this.mTextSize + dpToPx(context, 8) + dpToPx(context, 8);
        float fDpToPx = dpToPx(context, 4) / 2.0f;
        this.mRect = new RectF(this.padding, (this.mTextOffset + this.thumbHalfHeight) - fDpToPx, getWidth() - this.padding, this.mTextOffset + this.thumbHalfHeight + fDpToPx);
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.mScaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    private boolean isInThumbRange(float f10, double d10) {
        return Math.abs(f10 - normalizedToScreen(d10)) <= this.thumbHalfWidth;
    }

    private float normalizedToScreen(double d10) {
        return (float) (((double) this.padding) + (d10 * ((double) (getWidth() - (this.padding * 2.0f)))));
    }

    private T normalizedToValue(double d10) {
        double d11 = this.absoluteMinValuePrim;
        return (T) this.numberType.toNumber(Math.round((d11 + (d10 * (this.absoluteMaxValuePrim - d11))) * 100.0d) / 100.0d);
    }

    private boolean onActionDown(MotionEvent motionEvent) {
        int pointerId = motionEvent.getPointerId(motionEvent.getPointerCount() - 1);
        this.mActivePointerId = pointerId;
        float x10 = motionEvent.getX(motionEvent.findPointerIndex(pointerId));
        this.mDownMotionX = x10;
        Thumb thumbEvalPressedThumb = evalPressedThumb(x10);
        this.pressedThumb = thumbEvalPressedThumb;
        if (thumbEvalPressedThumb == null) {
            return true;
        }
        setPressed(true);
        invalidate();
        onStartTrackingTouch();
        trackTouchEvent(motionEvent);
        attemptClaimDrag();
        return false;
    }

    private void onActionMove(MotionEvent motionEvent) {
        OnRangeSeekBarChangeListener<T> onRangeSeekBarChangeListener;
        if (this.pressedThumb != null) {
            if (this.mIsDragging) {
                trackTouchEvent(motionEvent);
            } else if (Math.abs(motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId)) - this.mDownMotionX) > this.mScaledTouchSlop) {
                setPressed(true);
                invalidate();
                onStartTrackingTouch();
                trackTouchEvent(motionEvent);
                attemptClaimDrag();
            }
            if (!this.notifyWhileDragging || (onRangeSeekBarChangeListener = this.listener) == null) {
                return;
            }
            onRangeSeekBarChangeListener.onRangeSeekBarValuesChanged((PriceRangeSeekBar<?>) this, (T) getSelectedMinValue(), (T) getSelectedMaxValue());
        }
    }

    private void onActionPointerDown(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount() - 1;
        this.mDownMotionX = motionEvent.getX(pointerCount);
        this.mActivePointerId = motionEvent.getPointerId(pointerCount);
        invalidate();
    }

    private void onActionUp(MotionEvent motionEvent) {
        if (this.mIsDragging) {
            trackTouchEvent(motionEvent);
            onStopTrackingTouch();
            setPressed(false);
        } else {
            onStartTrackingTouch();
            trackTouchEvent(motionEvent);
            onStopTrackingTouch();
        }
        this.pressedThumb = null;
        invalidate();
        OnRangeSeekBarChangeListener<T> onRangeSeekBarChangeListener = this.listener;
        if (onRangeSeekBarChangeListener != null) {
            onRangeSeekBarChangeListener.onRangeSeekBarValuesChanged((PriceRangeSeekBar<?>) this, (T) getSelectedMinValue(), (T) getSelectedMaxValue());
        }
    }

    private final void onSecondaryPointerUp(MotionEvent motionEvent) {
        int action = (motionEvent.getAction() & ACTION_POINTER_INDEX_MASK) >> 8;
        if (motionEvent.getPointerId(action) == this.mActivePointerId) {
            int i10 = action == 0 ? 1 : 0;
            this.mDownMotionX = motionEvent.getX(i10);
            this.mActivePointerId = motionEvent.getPointerId(i10);
        }
    }

    public static int pxToDp(Context context, int i10) {
        return Math.round(i10 / getPixelScaleFactor(context));
    }

    private double screenToNormalized(float f10) {
        float width = getWidth();
        float f11 = this.padding;
        if (width <= f11 * 2.0f) {
            return 0.0d;
        }
        return Math.min(1.0d, Math.max(0.0d, (f10 - f11) / (width - (f11 * 2.0f))));
    }

    private void setNormalizedMaxValue(double d10) {
        this.normalizedMaxValue = Math.max(0.0d, Math.min(1.0d, Math.max(d10, this.normalizedMinValue)));
        invalidate();
    }

    private void setNormalizedMinValue(double d10) {
        this.normalizedMinValue = Math.max(0.0d, Math.min(1.0d, Math.min(d10, this.normalizedMaxValue)));
        invalidate();
    }

    private void setRangeToDefaultValues() {
        this.absoluteMinValue = DEFAULT_MINIMUM;
        this.absoluteMaxValue = DEFAULT_MAXIMUM;
        setValuePrimAndNumberType();
    }

    private void setThumb() {
        if (isDarkMode) {
            Resources resources = getResources();
            int i10 = R.drawable.sf_price_range_dark;
            this.thumbImage = BitmapFactory.decodeResource(resources, i10);
            this.thumbPressedImage = BitmapFactory.decodeResource(getResources(), i10);
            this.thumbDisabledImage = BitmapFactory.decodeResource(getResources(), i10);
            return;
        }
        Resources resources2 = getResources();
        int i11 = R.drawable.sf_price_range_new;
        this.thumbImage = BitmapFactory.decodeResource(resources2, i11);
        this.thumbPressedImage = BitmapFactory.decodeResource(getResources(), i11);
        this.thumbDisabledImage = BitmapFactory.decodeResource(getResources(), i11);
    }

    private void setValuePrimAndNumberType() {
        this.absoluteMinValuePrim = this.absoluteMinValue.doubleValue();
        this.absoluteMaxValuePrim = this.absoluteMaxValue.doubleValue();
        this.numberType = NumberType.fromNumber(this.absoluteMinValue);
    }

    private final void trackTouchEvent(MotionEvent motionEvent) {
        float x10 = motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId));
        if (Thumb.MIN.equals(this.pressedThumb) && !this.mSingleThumb) {
            setNormalizedMinValue(screenToNormalized(x10));
        } else if (Thumb.MAX.equals(this.pressedThumb)) {
            setNormalizedMaxValue(screenToNormalized(x10));
        }
    }

    private double valueToNormalized(T t10) {
        if (0.0d == this.absoluteMaxValuePrim - this.absoluteMinValuePrim) {
            return 0.0d;
        }
        double dDoubleValue = t10.doubleValue();
        double d10 = this.absoluteMinValuePrim;
        return (dDoubleValue - d10) / (this.absoluteMaxValuePrim - d10);
    }

    public T getAbsoluteMaxValue() {
        return this.absoluteMaxValue;
    }

    public T getAbsoluteMinValue() {
        return this.absoluteMinValue;
    }

    public T getSelectedMaxValue() {
        return (T) normalizedToValue(this.normalizedMaxValue);
    }

    public T getSelectedMinValue() {
        return (T) normalizedToValue(this.normalizedMinValue);
    }

    public boolean isNotifyWhileDragging() {
        return this.notifyWhileDragging;
    }

    @Override // android.widget.ImageView, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
            this.paint.setTextSize(this.mTextSize);
            this.paint.setStyle(Paint.Style.FILL);
            if (isDarkMode) {
                this.paint.setColor(SFArtifact.getInstance().getContext().getResources().getColor(R.color.hint_color));
            } else {
                this.paint.setColor(SFArtifact.getInstance().getContext().getResources().getColor(R.color.gray_filer_list));
            }
            boolean z10 = true;
            this.paint.setAntiAlias(true);
            setThumb();
            float fMax = Math.max(this.paint.measureText(""), this.paint.measureText(""));
            float f10 = this.mTextOffset + this.thumbHalfHeight + (this.mTextSize / 3.0f);
            canvas.drawText("", 0.0f, f10, this.paint);
            canvas.drawText("", getWidth() - fMax, f10, this.paint);
            float f11 = this.initialPadding + fMax + this.thumbHalfWidth;
            this.padding = f11;
            RectF rectF = this.mRect;
            rectF.left = f11;
            rectF.right = getWidth() - this.padding;
            canvas.drawRect(this.mRect, this.paint);
            if (!getSelectedMinValue().equals(getAbsoluteMinValue()) || !getSelectedMaxValue().equals(getAbsoluteMaxValue())) {
                z10 = false;
            }
            int color = this.activeRangeColor;
            if (color == 0) {
                color = SFArtifact.getInstance().getContext().getResources().getColor(R.color.color_004299);
            }
            this.mRect.left = normalizedToScreen(this.normalizedMinValue);
            this.mRect.right = normalizedToScreen(this.normalizedMaxValue);
            this.paint.setColor(color);
            canvas.drawRect(this.mRect, this.paint);
            if (!this.mSingleThumb) {
                drawThumb(normalizedToScreen(this.normalizedMinValue), Thumb.MIN.equals(this.pressedThumb), canvas, z10);
            }
            drawThumb(normalizedToScreen(this.normalizedMaxValue), Thumb.MAX.equals(this.pressedThumb), canvas, z10);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public synchronized void onMeasure(int i10, int i11) {
        try {
            int size = View.MeasureSpec.getMode(i10) != 0 ? View.MeasureSpec.getSize(i10) : 200;
            int iDpToPx = dpToPx(getContext(), 24) + Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN;
            if (View.MeasureSpec.getMode(i11) != 0) {
                iDpToPx = Math.min(iDpToPx, View.MeasureSpec.getSize(i11));
            }
            setMeasuredDimension(size, iDpToPx);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("SUPER"));
        this.normalizedMinValue = bundle.getDouble("MIN");
        this.normalizedMaxValue = bundle.getDouble("MAX");
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("SUPER", super.onSaveInstanceState());
        bundle.putDouble("MIN", this.normalizedMinValue);
        bundle.putDouble("MAX", this.normalizedMaxValue);
        return bundle;
    }

    public void onStartTrackingTouch() {
        this.mIsDragging = true;
    }

    public void onStopTrackingTouch() {
        this.mIsDragging = false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action == 1) {
                onActionUp(motionEvent);
            } else if (action == 2) {
                onActionMove(motionEvent);
            } else if (action == 3) {
                if (this.mIsDragging) {
                    onStopTrackingTouch();
                    setPressed(false);
                }
                invalidate();
            } else if (action == 5) {
                onActionPointerDown(motionEvent);
            } else if (action == 6) {
                onSecondaryPointerUp(motionEvent);
                invalidate();
            }
        } else if (onActionDown(motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void resetSelectedValues() {
        setSelectedMinValue(this.absoluteMinValue);
        setSelectedMaxValue(this.absoluteMaxValue);
    }

    public void setNotifyWhileDragging(boolean z10) {
        this.notifyWhileDragging = z10;
    }

    public void setOnRangeSeekBarChangeListener(OnRangeSeekBarChangeListener<T> onRangeSeekBarChangeListener) {
        this.listener = onRangeSeekBarChangeListener;
    }

    public void setRangeValues(T t10, T t11) {
        this.absoluteMinValue = t10;
        this.absoluteMaxValue = t11;
        setValuePrimAndNumberType();
    }

    public void setSelectedMaxValue(T t10) {
        if (0.0d == this.absoluteMaxValuePrim - this.absoluteMinValuePrim) {
            setNormalizedMaxValue(1.0d);
        } else {
            setNormalizedMaxValue(valueToNormalized(t10));
        }
    }

    public void setSelectedMinValue(T t10) {
        if (0.0d == this.absoluteMaxValuePrim - this.absoluteMinValuePrim) {
            setNormalizedMinValue(t10.doubleValue());
        } else {
            setNormalizedMinValue(valueToNormalized(t10));
        }
    }

    public PriceRangeSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.paint = new Paint(1);
        Resources resources = getResources();
        int i10 = R.drawable.sf_price_range_new;
        this.thumbImage = BitmapFactory.decodeResource(resources, i10);
        this.thumbPressedImage = BitmapFactory.decodeResource(getResources(), i10);
        this.thumbDisabledImage = BitmapFactory.decodeResource(getResources(), i10);
        float width = this.thumbImage.getWidth();
        this.thumbWidth = width;
        this.thumbHalfWidth = width * 0.5f;
        this.thumbHalfHeight = this.thumbImage.getHeight() * 0.5f;
        this.normalizedMinValue = 0.0d;
        this.normalizedMaxValue = 1.0d;
        this.pressedThumb = null;
        this.notifyWhileDragging = false;
        this.mActivePointerId = 255;
        this.activeRangeColor = 0;
        this.thumbCenterColor = 0;
        init(context, attributeSet);
    }

    public PriceRangeSeekBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.paint = new Paint(1);
        Resources resources = getResources();
        int i11 = R.drawable.sf_price_range_new;
        this.thumbImage = BitmapFactory.decodeResource(resources, i11);
        this.thumbPressedImage = BitmapFactory.decodeResource(getResources(), i11);
        this.thumbDisabledImage = BitmapFactory.decodeResource(getResources(), i11);
        float width = this.thumbImage.getWidth();
        this.thumbWidth = width;
        this.thumbHalfWidth = width * 0.5f;
        this.thumbHalfHeight = this.thumbImage.getHeight() * 0.5f;
        this.normalizedMinValue = 0.0d;
        this.normalizedMaxValue = 1.0d;
        this.pressedThumb = null;
        this.notifyWhileDragging = false;
        this.mActivePointerId = 255;
        this.activeRangeColor = 0;
        this.thumbCenterColor = 0;
        init(context, attributeSet);
    }
}
