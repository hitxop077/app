package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.SingleLineTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.core.widget.Lx1jI;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@ViewPager.N1vNRFSd
public class PagerTitleStrip extends ViewGroup {
    public static final int[] cOkM2 = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};
    public static final int[] sRtu3PUY = {R.attr.textAllCaps};
    public int bBHqyf;
    public WeakReference ca3iT;
    public boolean dNE3s;
    public float fdmP9GD;
    public TextView gmzPK;
    public boolean i2VlO;
    public ViewPager njNibPNp;
    public int pz7TsV;
    public TextView vo5p9AUA;
    public int vskcqLTQ;
    public int xINpNt2d;
    public int xnFvJEz;
    public TextView zYD7SXW6;
    public final MY3jR zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends SingleLineTransformationMethod {
        public Locale njNibPNp;

        public AAnYcst(Context context) {
            this.njNibPNp = context.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.njNibPNp);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends DataSetObserver implements ViewPager.HicDZW, ViewPager.GU39Hcg {
        public int njNibPNp;

        public MY3jR() {
        }

        @Override // androidx.viewpager.widget.ViewPager.GU39Hcg
        public void eszJ2B0a(ViewPager viewPager, androidx.viewpager.widget.MY3jR mY3jR, androidx.viewpager.widget.MY3jR mY3jR2) {
            PagerTitleStrip.this.eszJ2B0a(mY3jR, mY3jR2);
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
            pagerTitleStrip.aXYSYCVY(pagerTitleStrip.njNibPNp.getCurrentItem(), PagerTitleStrip.this.njNibPNp.getAdapter());
            PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
            float f10 = pagerTitleStrip2.fdmP9GD;
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            pagerTitleStrip2.eLbhX59K(pagerTitleStrip2.njNibPNp.getCurrentItem(), f10, true);
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageScrollStateChanged(int i10) {
            this.njNibPNp = i10;
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageScrolled(int i10, float f10, int i11) {
            if (f10 > 0.5f) {
                i10++;
            }
            PagerTitleStrip.this.eLbhX59K(i10, f10, false);
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageSelected(int i10) {
            if (this.njNibPNp == 0) {
                PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
                pagerTitleStrip.aXYSYCVY(pagerTitleStrip.njNibPNp.getCurrentItem(), PagerTitleStrip.this.njNibPNp.getAdapter());
                PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
                float f10 = pagerTitleStrip2.fdmP9GD;
                if (f10 < 0.0f) {
                    f10 = 0.0f;
                }
                pagerTitleStrip2.eLbhX59K(pagerTitleStrip2.njNibPNp.getCurrentItem(), f10, true);
            }
        }
    }

    public PagerTitleStrip(Context context) {
        this(context, null);
    }

    private static void setSingleLineAllCaps(TextView textView) {
        textView.setTransformationMethod(new AAnYcst(textView.getContext()));
    }

    public void aXYSYCVY(int i10, androidx.viewpager.widget.MY3jR mY3jR) {
        int count = mY3jR != null ? mY3jR.getCount() : 0;
        this.dNE3s = true;
        CharSequence pageTitle = null;
        this.vo5p9AUA.setText((i10 < 1 || mY3jR == null) ? null : mY3jR.getPageTitle(i10 - 1));
        this.gmzPK.setText((mY3jR == null || i10 >= count) ? null : mY3jR.getPageTitle(i10));
        int i11 = i10 + 1;
        if (i11 < count && mY3jR != null) {
            pageTitle = mY3jR.getPageTitle(i11);
        }
        this.zYD7SXW6.setText(pageTitle);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        this.vo5p9AUA.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.gmzPK.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.zYD7SXW6.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.xINpNt2d = i10;
        if (!this.i2VlO) {
            eLbhX59K(i10, this.fdmP9GD, false);
        }
        this.dNE3s = false;
    }

    public void eLbhX59K(int i10, float f10, boolean z10) {
        int i11;
        int i12;
        int i13;
        int i14;
        if (i10 != this.xINpNt2d) {
            aXYSYCVY(i10, this.njNibPNp.getAdapter());
        } else if (!z10 && f10 == this.fdmP9GD) {
            return;
        }
        this.i2VlO = true;
        int measuredWidth = this.vo5p9AUA.getMeasuredWidth();
        int measuredWidth2 = this.gmzPK.getMeasuredWidth();
        int measuredWidth3 = this.zYD7SXW6.getMeasuredWidth();
        int i15 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i16 = paddingRight + i15;
        int i17 = (width - (paddingLeft + i15)) - i16;
        float f11 = 0.5f + f10;
        if (f11 > 1.0f) {
            f11 -= 1.0f;
        }
        int i18 = ((width - i16) - ((int) (i17 * f11))) - i15;
        int i19 = measuredWidth2 + i18;
        int baseline = this.vo5p9AUA.getBaseline();
        int baseline2 = this.gmzPK.getBaseline();
        int baseline3 = this.zYD7SXW6.getBaseline();
        int iMax = Math.max(Math.max(baseline, baseline2), baseline3);
        int i20 = iMax - baseline;
        int i21 = iMax - baseline2;
        int i22 = iMax - baseline3;
        int iMax2 = Math.max(Math.max(this.vo5p9AUA.getMeasuredHeight() + i20, this.gmzPK.getMeasuredHeight() + i21), this.zYD7SXW6.getMeasuredHeight() + i22);
        int i23 = this.pz7TsV & 112;
        if (i23 != 16) {
            if (i23 != 80) {
                i12 = i20 + paddingTop;
                i13 = i21 + paddingTop;
                i14 = paddingTop + i22;
            } else {
                i11 = (height - paddingBottom) - iMax2;
            }
            TextView textView = this.gmzPK;
            textView.layout(i18, i13, i19, textView.getMeasuredHeight() + i13);
            int iMin = Math.min(paddingLeft, (i18 - this.vskcqLTQ) - measuredWidth);
            TextView textView2 = this.vo5p9AUA;
            textView2.layout(iMin, i12, iMin + measuredWidth, textView2.getMeasuredHeight() + i12);
            int iMax3 = Math.max((width - paddingRight) - measuredWidth3, i19 + this.vskcqLTQ);
            TextView textView3 = this.zYD7SXW6;
            textView3.layout(iMax3, i14, iMax3 + measuredWidth3, textView3.getMeasuredHeight() + i14);
            this.fdmP9GD = f10;
            this.i2VlO = false;
        }
        i11 = (((height - paddingTop) - paddingBottom) - iMax2) / 2;
        i12 = i20 + i11;
        i13 = i21 + i11;
        i14 = i11 + i22;
        TextView textView4 = this.gmzPK;
        textView4.layout(i18, i13, i19, textView4.getMeasuredHeight() + i13);
        int iMin2 = Math.min(paddingLeft, (i18 - this.vskcqLTQ) - measuredWidth);
        TextView textView5 = this.vo5p9AUA;
        textView5.layout(iMin2, i12, iMin2 + measuredWidth, textView5.getMeasuredHeight() + i12);
        int iMax4 = Math.max((width - paddingRight) - measuredWidth3, i19 + this.vskcqLTQ);
        TextView textView6 = this.zYD7SXW6;
        textView6.layout(iMax4, i14, iMax4 + measuredWidth3, textView6.getMeasuredHeight() + i14);
        this.fdmP9GD = f10;
        this.i2VlO = false;
    }

    public void eszJ2B0a(androidx.viewpager.widget.MY3jR mY3jR, androidx.viewpager.widget.MY3jR mY3jR2) {
        if (mY3jR != null) {
            mY3jR.unregisterDataSetObserver(this.zigsCJW);
            this.ca3iT = null;
        }
        if (mY3jR2 != null) {
            mY3jR2.registerDataSetObserver(this.zigsCJW);
            this.ca3iT = new WeakReference(mY3jR2);
        }
        ViewPager viewPager = this.njNibPNp;
        if (viewPager != null) {
            this.xINpNt2d = -1;
            this.fdmP9GD = -1.0f;
            aXYSYCVY(viewPager.getCurrentItem(), mY3jR2);
            requestLayout();
        }
    }

    public int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.vskcqLTQ;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewPager)) {
            throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
        }
        ViewPager viewPager = (ViewPager) parent;
        androidx.viewpager.widget.MY3jR adapter = viewPager.getAdapter();
        viewPager.setInternalPageChangeListener(this.zigsCJW);
        viewPager.addOnAdapterChangeListener(this.zigsCJW);
        this.njNibPNp = viewPager;
        WeakReference weakReference = this.ca3iT;
        eszJ2B0a(weakReference != null ? (androidx.viewpager.widget.MY3jR) weakReference.get() : null, adapter);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.njNibPNp;
        if (viewPager != null) {
            eszJ2B0a(viewPager.getAdapter(), null);
            this.njNibPNp.setInternalPageChangeListener(null);
            this.njNibPNp.removeOnAdapterChangeListener(this.zigsCJW);
            this.njNibPNp = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (this.njNibPNp != null) {
            float f10 = this.fdmP9GD;
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            eLbhX59K(this.xINpNt2d, f10, true);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int iMax;
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            throw new IllegalStateException("Must measure with an exact width");
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, paddingTop, -2);
        int size = View.MeasureSpec.getSize(i10);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i10, (int) (size * 0.2f), -2);
        this.vo5p9AUA.measure(childMeasureSpec2, childMeasureSpec);
        this.gmzPK.measure(childMeasureSpec2, childMeasureSpec);
        this.zYD7SXW6.measure(childMeasureSpec2, childMeasureSpec);
        if (View.MeasureSpec.getMode(i11) == 1073741824) {
            iMax = View.MeasureSpec.getSize(i11);
        } else {
            iMax = Math.max(getMinHeight(), this.gmzPK.getMeasuredHeight() + paddingTop);
        }
        setMeasuredDimension(size, View.resolveSizeAndState(iMax, i11, this.gmzPK.getMeasuredState() << 16));
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.dNE3s) {
            return;
        }
        super.requestLayout();
    }

    public void setGravity(int i10) {
        this.pz7TsV = i10;
        requestLayout();
    }

    public void setNonPrimaryAlpha(float f10) {
        int i10 = ((int) (f10 * 255.0f)) & 255;
        this.bBHqyf = i10;
        int i11 = (i10 << 24) | (this.xnFvJEz & 16777215);
        this.vo5p9AUA.setTextColor(i11);
        this.zYD7SXW6.setTextColor(i11);
    }

    public void setTextColor(int i10) {
        this.xnFvJEz = i10;
        this.gmzPK.setTextColor(i10);
        int i11 = (this.bBHqyf << 24) | (this.xnFvJEz & 16777215);
        this.vo5p9AUA.setTextColor(i11);
        this.zYD7SXW6.setTextColor(i11);
    }

    public void setTextSize(int i10, float f10) {
        this.vo5p9AUA.setTextSize(i10, f10);
        this.gmzPK.setTextSize(i10, f10);
        this.zYD7SXW6.setTextSize(i10, f10);
    }

    public void setTextSpacing(int i10) {
        this.vskcqLTQ = i10;
        requestLayout();
    }

    public PagerTitleStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.xINpNt2d = -1;
        this.fdmP9GD = -1.0f;
        this.zigsCJW = new MY3jR();
        TextView textView = new TextView(context);
        this.vo5p9AUA = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.gmzPK = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.zYD7SXW6 = textView3;
        addView(textView3);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, cOkM2);
        boolean z10 = false;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Lx1jI.mTWLV(this.vo5p9AUA, resourceId);
            Lx1jI.mTWLV(this.gmzPK, resourceId);
            Lx1jI.mTWLV(this.zYD7SXW6, resourceId);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            setTextSize(0, dimensionPixelSize);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            int color = typedArrayObtainStyledAttributes.getColor(2, 0);
            this.vo5p9AUA.setTextColor(color);
            this.gmzPK.setTextColor(color);
            this.zYD7SXW6.setTextColor(color);
        }
        this.pz7TsV = typedArrayObtainStyledAttributes.getInteger(3, 80);
        typedArrayObtainStyledAttributes.recycle();
        this.xnFvJEz = this.gmzPK.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        TextView textView4 = this.vo5p9AUA;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView4.setEllipsize(truncateAt);
        this.gmzPK.setEllipsize(truncateAt);
        this.zYD7SXW6.setEllipsize(truncateAt);
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, sRtu3PUY);
            z10 = typedArrayObtainStyledAttributes2.getBoolean(0, false);
            typedArrayObtainStyledAttributes2.recycle();
        }
        if (z10) {
            setSingleLineAllCaps(this.vo5p9AUA);
            setSingleLineAllCaps(this.gmzPK);
            setSingleLineAllCaps(this.zYD7SXW6);
        } else {
            this.vo5p9AUA.setSingleLine();
            this.gmzPK.setSingleLine();
            this.zYD7SXW6.setSingleLine();
        }
        this.vskcqLTQ = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }
}
