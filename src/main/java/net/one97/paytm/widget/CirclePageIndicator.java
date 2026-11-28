package net.one97.paytm.widget;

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
import androidx.core.view.Q5YIo;
import androidx.viewpager.widget.ViewPager;
import net.one97.paytm.NkLCk;
import net.one97.paytm.R;
import net.one97.storefront.view.adapter.SliderViewPagerAdapter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class CirclePageIndicator extends View implements ViewPager.HicDZW {
    public boolean bBHqyf;
    public float cOkM2;
    public boolean ca3iT;
    public float dNE3s;
    public ViewPager.HicDZW fdmP9GD;
    public final Paint gmzPK;
    public int i2VlO;
    public float njNibPNp;
    public int pz7TsV;
    public int sRtu3PUY;
    public final Paint vo5p9AUA;
    public int vskcqLTQ;
    public ViewPager xINpNt2d;
    public int xnFvJEz;
    public boolean ytgMq;
    public final Paint zYD7SXW6;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public int njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.njNibPNp);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.njNibPNp = parcel.readInt();
        }
    }

    public CirclePageIndicator(Context context) {
        this(context, null);
    }

    private int aXYSYCVY(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == 1073741824 || this.xINpNt2d == null) {
            return size;
        }
        int itemActualCount = getItemActualCount();
        float paddingLeft = getPaddingLeft() + getPaddingRight();
        float f10 = this.njNibPNp;
        int i11 = (int) (paddingLeft + (itemActualCount * 2 * f10) + ((itemActualCount - 1) * f10) + 1.0f);
        return mode == Integer.MIN_VALUE ? Math.min(i11, size) : i11;
    }

    private int eLbhX59K(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == 1073741824) {
            return size;
        }
        int paddingTop = (int) ((this.njNibPNp * 2.0f) + getPaddingTop() + getPaddingBottom() + 1.0f);
        return mode == Integer.MIN_VALUE ? Math.min(paddingTop, size) : paddingTop;
    }

    private int eszJ2B0a(int i10) {
        return this.xINpNt2d.getAdapter() instanceof SliderViewPagerAdapter ? i10 % ((SliderViewPagerAdapter) this.xINpNt2d.getAdapter()).getActualCount() : i10;
    }

    private int getItemActualCount() {
        return this.xINpNt2d.getAdapter() instanceof SliderViewPagerAdapter ? ((SliderViewPagerAdapter) this.xINpNt2d.getAdapter()).getActualCount() : this.xINpNt2d.getAdapter().getCount();
    }

    public int getFillColor() {
        return this.zYD7SXW6.getColor();
    }

    public int getOrientation() {
        return this.zigsCJW;
    }

    public int getPageColor() {
        return this.vo5p9AUA.getColor();
    }

    public float getRadius() {
        return this.njNibPNp;
    }

    public int getStrokeColor() {
        return this.gmzPK.getColor();
    }

    public float getStrokeWidth() {
        return this.gmzPK.getStrokeWidth();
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
        if (this.xINpNt2d == null || (itemActualCount = getItemActualCount()) == 0) {
            return;
        }
        if (this.vskcqLTQ >= itemActualCount) {
            setCurrentItem(itemActualCount - 1);
            return;
        }
        if (this.zigsCJW == 0) {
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
        float strokeWidth = this.njNibPNp;
        float f12 = 3.0f * strokeWidth;
        float f13 = paddingLeft + strokeWidth;
        float f14 = paddingTop + strokeWidth;
        if (this.ca3iT) {
            f14 += (((height - paddingTop) - paddingBottom) / 2.0f) - ((itemActualCount * f12) / 2.0f);
        }
        if (this.gmzPK.getStrokeWidth() > 0.0f) {
            strokeWidth -= this.gmzPK.getStrokeWidth() / 2.0f;
        }
        for (int i10 = 0; i10 < itemActualCount; i10++) {
            float f15 = (i10 * f12) + f14;
            if (this.zigsCJW == 0) {
                f11 = f13;
            } else {
                f11 = f15;
                f15 = f13;
            }
            if (this.vo5p9AUA.getAlpha() > 0) {
                canvas.drawCircle(f15, f11, strokeWidth, this.vo5p9AUA);
            }
            float f16 = this.njNibPNp;
            if (strokeWidth != f16) {
                canvas.drawCircle(f15, f11, f16, this.gmzPK);
            }
        }
        boolean z10 = this.bBHqyf;
        float f17 = (z10 ? this.pz7TsV : this.vskcqLTQ) * f12;
        if (!z10) {
            f17 += this.dNE3s * f12;
        }
        if (this.zigsCJW == 0) {
            float f18 = f14 + f17;
            f10 = f13;
            f13 = f18;
        } else {
            f10 = f14 + f17;
        }
        canvas.drawCircle(f13, f10, this.njNibPNp, this.zYD7SXW6);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.zigsCJW == 0) {
            setMeasuredDimension(aXYSYCVY(i10), eLbhX59K(i11));
        } else {
            setMeasuredDimension(eLbhX59K(i10), aXYSYCVY(i11));
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.HicDZW
    public void onPageScrollStateChanged(int i10) {
        this.i2VlO = i10;
        ViewPager.HicDZW hicDZW = this.fdmP9GD;
        if (hicDZW != null) {
            hicDZW.onPageScrollStateChanged(i10);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.HicDZW
    public void onPageScrolled(int i10, float f10, int i11) {
        this.vskcqLTQ = eszJ2B0a(i10);
        this.dNE3s = f10;
        invalidate();
        ViewPager.HicDZW hicDZW = this.fdmP9GD;
        if (hicDZW != null) {
            hicDZW.onPageScrolled(i10, f10, i11);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.HicDZW
    public void onPageSelected(int i10) {
        if (this.bBHqyf || this.i2VlO == 0) {
            this.vskcqLTQ = eszJ2B0a(i10);
            this.pz7TsV = eszJ2B0a(i10);
            invalidate();
        }
        ViewPager.HicDZW hicDZW = this.fdmP9GD;
        if (hicDZW != null) {
            hicDZW.onPageSelected(i10);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i10 = savedState.njNibPNp;
        this.vskcqLTQ = i10;
        this.pz7TsV = i10;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.njNibPNp = this.vskcqLTQ;
        return savedState;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x009d  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00da  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f0  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int itemActualCount;
        if (super.onTouchEvent(motionEvent)) {
            return true;
        }
        if (this.xINpNt2d == null || getItemActualCount() == 0) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.sRtu3PUY = androidx.core.view.ItX6BnZf.zDWsfFRp(motionEvent, 0);
            this.cOkM2 = motionEvent.getX();
        } else if (action == 1) {
            if (!this.ytgMq) {
                itemActualCount = getItemActualCount();
                float width = getWidth();
                float f10 = width / 2.0f;
                float f11 = width / 6.0f;
                if (this.vskcqLTQ <= 0 && motionEvent.getX() < f10 - f11) {
                    if (action != 3) {
                        this.xINpNt2d.setCurrentItem(this.vskcqLTQ - 1);
                    }
                    return true;
                }
                if (this.vskcqLTQ < itemActualCount - 1 && motionEvent.getX() > f10 + f11) {
                    if (action != 3) {
                        this.xINpNt2d.setCurrentItem(this.vskcqLTQ + 1);
                    }
                    return true;
                }
            }
            this.ytgMq = false;
            this.sRtu3PUY = -1;
            if (this.xINpNt2d.isFakeDragging()) {
                this.xINpNt2d.endFakeDrag();
            }
        } else if (action == 2) {
            float fIvfTYNl = androidx.core.view.ItX6BnZf.ivfTYNl(motionEvent, androidx.core.view.ItX6BnZf.eszJ2B0a(motionEvent, this.sRtu3PUY));
            float f12 = fIvfTYNl - this.cOkM2;
            if (!this.ytgMq && Math.abs(f12) > this.xnFvJEz) {
                this.ytgMq = true;
            }
            if (this.ytgMq) {
                this.cOkM2 = fIvfTYNl;
                if (this.xINpNt2d.isFakeDragging() || this.xINpNt2d.beginFakeDrag()) {
                    this.xINpNt2d.fakeDragBy(f12);
                }
            }
        } else if (action == 3) {
            if (!this.ytgMq) {
                itemActualCount = getItemActualCount();
                float width2 = getWidth();
                float f13 = width2 / 2.0f;
                float f14 = width2 / 6.0f;
                if (this.vskcqLTQ <= 0) {
                }
                if (this.vskcqLTQ < itemActualCount - 1) {
                    if (action != 3) {
                        this.xINpNt2d.setCurrentItem(this.vskcqLTQ + 1);
                    }
                    return true;
                }
            }
            this.ytgMq = false;
            this.sRtu3PUY = -1;
            if (this.xINpNt2d.isFakeDragging()) {
                this.xINpNt2d.endFakeDrag();
            }
        } else if (action == 5) {
            int iAXYSYCVY = androidx.core.view.ItX6BnZf.aXYSYCVY(motionEvent);
            this.cOkM2 = androidx.core.view.ItX6BnZf.ivfTYNl(motionEvent, iAXYSYCVY);
            this.sRtu3PUY = androidx.core.view.ItX6BnZf.zDWsfFRp(motionEvent, iAXYSYCVY);
        } else if (action == 6) {
            int iAXYSYCVY2 = androidx.core.view.ItX6BnZf.aXYSYCVY(motionEvent);
            if (androidx.core.view.ItX6BnZf.zDWsfFRp(motionEvent, iAXYSYCVY2) == this.sRtu3PUY) {
                this.sRtu3PUY = androidx.core.view.ItX6BnZf.zDWsfFRp(motionEvent, iAXYSYCVY2 == 0 ? 1 : 0);
            }
            this.cOkM2 = androidx.core.view.ItX6BnZf.ivfTYNl(motionEvent, androidx.core.view.ItX6BnZf.eszJ2B0a(motionEvent, this.sRtu3PUY));
        }
        return true;
    }

    public void setCentered(boolean z10) {
        this.ca3iT = z10;
        invalidate();
    }

    public void setCurrentItem(int i10) {
        ViewPager viewPager = this.xINpNt2d;
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager has not been bound.");
        }
        viewPager.setCurrentItem(i10);
        this.vskcqLTQ = eszJ2B0a(i10);
        invalidate();
    }

    public void setFillColor(int i10) {
        this.zYD7SXW6.setColor(i10);
        invalidate();
    }

    public void setOnPageChangeListener(ViewPager.HicDZW hicDZW) {
        this.fdmP9GD = hicDZW;
    }

    public void setOrientation(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("Orientation must be either HORIZONTAL or VERTICAL.");
        }
        this.zigsCJW = i10;
        requestLayout();
    }

    public void setPageColor(int i10) {
        this.vo5p9AUA.setColor(i10);
        invalidate();
    }

    public void setRadius(float f10) {
        this.njNibPNp = f10;
        invalidate();
    }

    public void setSnap(boolean z10) {
        this.bBHqyf = z10;
        invalidate();
    }

    public void setStrokeColor(int i10) {
        this.gmzPK.setColor(i10);
        invalidate();
    }

    public void setStrokeWidth(float f10) {
        this.gmzPK.setStrokeWidth(f10);
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.xINpNt2d;
        if (viewPager2 == viewPager) {
            return;
        }
        if (viewPager2 != null) {
            viewPager2.setOnPageChangeListener(null);
        }
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.xINpNt2d = viewPager;
        viewPager.setOnPageChangeListener(this);
        invalidate();
    }

    public CirclePageIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.vpiCirclePageIndicatorStyle);
    }

    public CirclePageIndicator(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Paint paint = new Paint(1);
        this.vo5p9AUA = paint;
        Paint paint2 = new Paint(1);
        this.gmzPK = paint2;
        Paint paint3 = new Paint(1);
        this.zYD7SXW6 = paint3;
        this.cOkM2 = -1.0f;
        this.sRtu3PUY = -1;
        if (isInEditMode()) {
            return;
        }
        Resources resources = getResources();
        int color = resources.getColor(R.color.default_circle_indicator_page_color);
        int color2 = resources.getColor(R.color.paytm_blue);
        int integer = resources.getInteger(R.integer.default_circle_indicator_orientation);
        int color3 = resources.getColor(R.color.default_circle_indicator_stroke_color);
        float dimension = resources.getDimension(R.dimen.default_circle_indicator_stroke_width);
        float dimension2 = resources.getDimension(R.dimen.default_circle_indicator_radius);
        boolean z10 = resources.getBoolean(R.bool.default_circle_indicator_centered);
        boolean z11 = resources.getBoolean(R.bool.default_circle_indicator_snap);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, NkLCk.CirclePageIndicator, i10, 0);
        this.ca3iT = typedArrayObtainStyledAttributes.getBoolean(2, z10);
        this.zigsCJW = typedArrayObtainStyledAttributes.getInt(0, integer);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(typedArrayObtainStyledAttributes.getColor(4, color));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(typedArrayObtainStyledAttributes.getColor(7, color3));
        paint2.setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(8, dimension));
        paint3.setStyle(style);
        paint3.setColor(typedArrayObtainStyledAttributes.getColor(3, color2));
        this.njNibPNp = typedArrayObtainStyledAttributes.getDimension(5, dimension2);
        this.bBHqyf = typedArrayObtainStyledAttributes.getBoolean(6, z11);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        if (drawable != null) {
            setBackgroundDrawable(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.xnFvJEz = Q5YIo.zPJpxWz(ViewConfiguration.get(context));
    }

    public void setViewPager(ViewPager viewPager, int i10) {
        setViewPager(viewPager);
        setCurrentItem(i10);
    }
}
