package net.one97.storefront.customviews;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.ItX6BnZf;
import androidx.core.view.Q5YIo;
import androidx.viewpager.widget.ViewPager;
import net.one97.storefront.R;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.view.adapter.SliderViewPagerAdapter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class CirclePageIndicator extends View implements PageIndicator {
    private static final int INVALID_POINTER = -1;
    private int mActivePointerId;
    private boolean mCentered;
    private int mCurrentPage;
    private boolean mIsDragging;
    private float mLastMotionX;
    private ViewPager.HicDZW mListener;
    private int mOrientation;
    private float mPageOffset;
    private final Paint mPaintFill;
    private final Paint mPaintPageFill;
    private final Paint mPaintStroke;
    private float mRadius;
    private int mScrollState;
    private boolean mSnap;
    private int mSnapPage;
    private int mTouchSlop;
    private ViewPager mViewPager;

    /* JADX INFO: compiled from: Obfuscated */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: net.one97.storefront.customviews.CirclePageIndicator.SavedState.1
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        };
        int currentPage;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.currentPage);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.currentPage = parcel.readInt();
        }
    }

    public CirclePageIndicator(Context context) {
        this(context, null);
    }

    private int getActualPosition(int i10) {
        int actualCount;
        return (!(this.mViewPager.getAdapter() instanceof SliderViewPagerAdapter) || (actualCount = ((SliderViewPagerAdapter) this.mViewPager.getAdapter()).getActualCount()) == 0) ? i10 : i10 % actualCount;
    }

    private int getItemActualCount() {
        return this.mViewPager.getAdapter() instanceof SliderViewPagerAdapter ? ((SliderViewPagerAdapter) this.mViewPager.getAdapter()).getActualCount() : this.mViewPager.getAdapter().getCount();
    }

    private int measureLong(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == 1073741824 || this.mViewPager == null) {
            return size;
        }
        int itemActualCount = getItemActualCount();
        float paddingLeft = getPaddingLeft() + getPaddingRight();
        float f10 = this.mRadius;
        int i11 = (int) (paddingLeft + (itemActualCount * 2 * f10) + ((itemActualCount - 1) * f10) + 1.0f);
        return mode == Integer.MIN_VALUE ? Math.min(i11, size) : i11;
    }

    private int measureShort(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == 1073741824) {
            return size;
        }
        int paddingTop = (int) ((this.mRadius * 2.0f) + getPaddingTop() + getPaddingBottom() + 1.0f);
        return mode == Integer.MIN_VALUE ? Math.min(paddingTop, size) : paddingTop;
    }

    private void onActionMove(MotionEvent motionEvent) {
        float fIvfTYNl = ItX6BnZf.ivfTYNl(motionEvent, ItX6BnZf.eszJ2B0a(motionEvent, this.mActivePointerId));
        float f10 = fIvfTYNl - this.mLastMotionX;
        if (!this.mIsDragging && Math.abs(f10) > this.mTouchSlop) {
            this.mIsDragging = true;
        }
        if (this.mIsDragging) {
            this.mLastMotionX = fIvfTYNl;
            if (this.mViewPager.isFakeDragging() || this.mViewPager.beginFakeDrag()) {
                this.mViewPager.fakeDragBy(f10);
            }
        }
    }

    private void onActionPointerUp(MotionEvent motionEvent) {
        int iAXYSYCVY = ItX6BnZf.aXYSYCVY(motionEvent);
        if (ItX6BnZf.zDWsfFRp(motionEvent, iAXYSYCVY) == this.mActivePointerId) {
            this.mActivePointerId = ItX6BnZf.zDWsfFRp(motionEvent, iAXYSYCVY == 0 ? 1 : 0);
        }
        this.mLastMotionX = ItX6BnZf.ivfTYNl(motionEvent, ItX6BnZf.eszJ2B0a(motionEvent, this.mActivePointerId));
    }

    private void onActionPoointerDown(MotionEvent motionEvent) {
        int iAXYSYCVY = ItX6BnZf.aXYSYCVY(motionEvent);
        this.mLastMotionX = ItX6BnZf.ivfTYNl(motionEvent, iAXYSYCVY);
        this.mActivePointerId = ItX6BnZf.zDWsfFRp(motionEvent, iAXYSYCVY);
    }

    private boolean onActionUp(MotionEvent motionEvent, int i10) {
        if (!this.mIsDragging) {
            int itemActualCount = getItemActualCount();
            float width = getWidth();
            float f10 = width / 2.0f;
            float f11 = width / 6.0f;
            if (this.mCurrentPage > 0 && motionEvent.getX() < f10 - f11) {
                if (i10 != 3) {
                    this.mViewPager.setCurrentItem(this.mCurrentPage - 1);
                }
                return true;
            }
            if (this.mCurrentPage < itemActualCount - 1 && motionEvent.getX() > f10 + f11) {
                if (i10 != 3) {
                    this.mViewPager.setCurrentItem(this.mCurrentPage + 1);
                }
                return true;
            }
        }
        this.mIsDragging = false;
        this.mActivePointerId = -1;
        if (this.mViewPager.isFakeDragging()) {
            this.mViewPager.endFakeDrag();
        }
        return false;
    }

    public int getFillColor() {
        return this.mPaintFill.getColor();
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public int getPageColor() {
        return this.mPaintPageFill.getColor();
    }

    public float getRadius() {
        return this.mRadius;
    }

    public int getStrokeColor() {
        return this.mPaintStroke.getColor();
    }

    public float getStrokeWidth() {
        return this.mPaintStroke.getStrokeWidth();
    }

    public boolean isCentered() {
        return this.mCentered;
    }

    public boolean isSnap() {
        return this.mSnap;
    }

    @Override // net.one97.storefront.customviews.PageIndicator
    public void notifyDataSetChanged() {
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int itemActualCount;
        int height;
        int paddingTop;
        int paddingBottom;
        int paddingLeft;
        float f10;
        float f11;
        super.onDraw(canvas);
        if (this.mViewPager == null || (itemActualCount = getItemActualCount()) == 0) {
            return;
        }
        if (this.mCurrentPage >= itemActualCount) {
            setCurrentItem(itemActualCount - 1);
            return;
        }
        if (this.mOrientation == 0) {
            height = getWidth();
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
            paddingLeft = getPaddingTop();
        } else {
            height = getHeight();
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
            paddingLeft = getPaddingLeft();
        }
        float strokeWidth = this.mRadius;
        float f12 = 3.0f * strokeWidth;
        float f13 = paddingLeft + strokeWidth;
        float f14 = paddingTop + strokeWidth;
        if (this.mCentered) {
            f14 += (((height - paddingTop) - paddingBottom) / 2.0f) - ((itemActualCount * f12) / 2.0f);
        }
        if (this.mPaintStroke.getStrokeWidth() > 0.0f) {
            strokeWidth -= this.mPaintStroke.getStrokeWidth() / 2.0f;
        }
        for (int i10 = 0; i10 < itemActualCount; i10++) {
            float f15 = (i10 * f12) + f14;
            if (this.mOrientation == 0) {
                f11 = f13;
            } else {
                f11 = f15;
                f15 = f13;
            }
            if (this.mPaintPageFill.getAlpha() > 0) {
                canvas.drawCircle(f15, f11, strokeWidth, this.mPaintPageFill);
            }
            float f16 = this.mRadius;
            if (strokeWidth != f16) {
                canvas.drawCircle(f15, f11, f16, this.mPaintStroke);
            }
        }
        boolean z10 = this.mSnap;
        float f17 = (z10 ? this.mSnapPage : this.mCurrentPage) * f12;
        if (!z10) {
            f17 += this.mPageOffset * f12;
        }
        if (this.mOrientation == 0) {
            float f18 = f14 + f17;
            f10 = f13;
            f13 = f18;
        } else {
            f10 = f14 + f17;
        }
        canvas.drawCircle(f13, f10, this.mRadius, this.mPaintFill);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.mOrientation == 0) {
            setMeasuredDimension(measureLong(i10), measureShort(i11));
        } else {
            setMeasuredDimension(measureShort(i10), measureLong(i11));
        }
    }

    @Override // net.one97.storefront.customviews.PageIndicator, androidx.viewpager.widget.ViewPager.HicDZW
    public void onPageScrollStateChanged(int i10) {
        this.mScrollState = i10;
        ViewPager.HicDZW hicDZW = this.mListener;
        if (hicDZW != null) {
            hicDZW.onPageScrollStateChanged(i10);
        }
    }

    @Override // net.one97.storefront.customviews.PageIndicator, androidx.viewpager.widget.ViewPager.HicDZW
    public void onPageScrolled(int i10, float f10, int i11) {
        this.mCurrentPage = getActualPosition(i10);
        this.mPageOffset = f10;
        invalidate();
        ViewPager.HicDZW hicDZW = this.mListener;
        if (hicDZW != null) {
            hicDZW.onPageScrolled(i10, f10, i11);
        }
    }

    @Override // net.one97.storefront.customviews.PageIndicator, androidx.viewpager.widget.ViewPager.HicDZW
    public void onPageSelected(int i10) {
        if (this.mSnap || this.mScrollState == 0) {
            this.mCurrentPage = getActualPosition(i10);
            this.mSnapPage = getActualPosition(i10);
            invalidate();
        }
        ViewPager.HicDZW hicDZW = this.mListener;
        if (hicDZW != null) {
            hicDZW.onPageSelected(i10);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i10 = savedState.currentPage;
        this.mCurrentPage = i10;
        this.mSnapPage = i10;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.currentPage = this.mCurrentPage;
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (super.onTouchEvent(motionEvent)) {
            return true;
        }
        if (this.mViewPager == null || getItemActualCount() == 0) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    onActionMove(motionEvent);
                } else if (action != 3) {
                    if (action == 5) {
                        onActionPoointerDown(motionEvent);
                    } else if (action == 6) {
                        onActionPointerUp(motionEvent);
                    }
                }
            }
            onActionUp(motionEvent, action);
            return true;
        }
        this.mActivePointerId = ItX6BnZf.zDWsfFRp(motionEvent, 0);
        this.mLastMotionX = motionEvent.getX();
        return true;
    }

    public void setCentered(boolean z10) {
        this.mCentered = z10;
        invalidate();
    }

    @Override // net.one97.storefront.customviews.PageIndicator
    public void setCurrentItem(int i10) {
        ViewPager viewPager = this.mViewPager;
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager has not been bound.");
        }
        viewPager.setCurrentItem(i10);
        this.mCurrentPage = getActualPosition(i10);
        invalidate();
    }

    public void setFillColor(int i10) {
        this.mPaintFill.setColor(i10);
        invalidate();
    }

    @Override // net.one97.storefront.customviews.PageIndicator
    public void setOnPageChangeListener(ViewPager.HicDZW hicDZW) {
        this.mListener = hicDZW;
    }

    public void setOrientation(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("Orientation must be either HORIZONTAL or VERTICAL.");
        }
        this.mOrientation = i10;
        requestLayout();
    }

    public void setPageColor(int i10) {
        this.mPaintPageFill.setColor(i10);
        invalidate();
    }

    public void setRadius(float f10) {
        this.mRadius = f10;
        invalidate();
    }

    public void setSnap(boolean z10) {
        this.mSnap = z10;
        invalidate();
    }

    public void setStrokeColor(int i10) {
        this.mPaintStroke.setColor(i10);
        invalidate();
    }

    public void setStrokeWidth(float f10) {
        this.mPaintStroke.setStrokeWidth(f10);
        invalidate();
    }

    @Override // net.one97.storefront.customviews.PageIndicator
    public void setViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.mViewPager;
        if (viewPager2 == viewPager) {
            return;
        }
        if (viewPager2 != null) {
            viewPager2.setOnPageChangeListener(null);
        }
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.mViewPager = viewPager;
        viewPager.setOnPageChangeListener(this);
        invalidate();
    }

    public CirclePageIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.vpiCirclePageIndicatorStyle);
    }

    public CirclePageIndicator(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Paint paint = new Paint(1);
        this.mPaintPageFill = paint;
        Paint paint2 = new Paint(1);
        this.mPaintStroke = paint2;
        Paint paint3 = new Paint(1);
        this.mPaintFill = paint3;
        this.mLastMotionX = -1.0f;
        this.mActivePointerId = -1;
        if (isInEditMode()) {
            return;
        }
        Resources resources = getResources();
        int color = resources.getColor(R.color.default_circle_indicator_page_color);
        int color2 = resources.getColor(R.color.page_indicator);
        int integer = resources.getInteger(R.integer.default_circle_indicator_orientation);
        int color3 = resources.getColor(R.color.default_circle_indicator_stroke_color);
        float dimension = resources.getDimension(R.dimen.default_circle_indicator_stroke_width);
        float fConvertDpToPixel = ViewUtils.convertDpToPixel(3.0f, context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CirclePageIndicator, i10, 0);
        this.mCentered = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CirclePageIndicator_centered, true);
        this.mOrientation = typedArrayObtainStyledAttributes.getInt(R.styleable.CirclePageIndicator_android_orientation, integer);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.CirclePageIndicator_pageColor, color));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.CirclePageIndicator_strokeColor, color3));
        paint2.setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.CirclePageIndicator_strokeWidth, dimension));
        paint3.setStyle(style);
        paint3.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.CirclePageIndicator_fillColor, color2));
        this.mRadius = typedArrayObtainStyledAttributes.getDimension(R.styleable.CirclePageIndicator_radius, fConvertDpToPixel);
        this.mSnap = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CirclePageIndicator_snap, false);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.CirclePageIndicator_android_background);
        if (drawable != null) {
            setBackgroundDrawable(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.mTouchSlop = Q5YIo.zPJpxWz(ViewConfiguration.get(context));
    }

    @Override // net.one97.storefront.customviews.PageIndicator
    public void setViewPager(ViewPager viewPager, int i10) {
        setViewPager(viewPager);
        setCurrentItem(i10);
    }
}
