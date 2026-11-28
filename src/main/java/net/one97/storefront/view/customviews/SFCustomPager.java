package net.one97.storefront.view.customviews;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.utils.LogUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\b\u0010\u0013\u001a\u00020\u0014H\u0014J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000fH\u0014J\u000e\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u000fR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lnet/one97/storefront/view/customviews/SFCustomPager;", "Landroidx/viewpager/widget/ViewPager;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "isAutoScrollingEnabled", "", "()Z", "setAutoScrollingEnabled", "(Z)V", "mCurrentPagePosition", "", "minHeightViewPager", "maxHeightRender", "isReMeasure", "onAttachedToWindow", "", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "reMeasureCurrentPage", "position", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFCustomPager extends ViewPager {
    public static final int $stable = 8;
    private boolean isAutoScrollingEnabled;
    private boolean isReMeasure;
    private int mCurrentPagePosition;
    private int maxHeightRender;
    private final int minHeightViewPager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFCustomPager(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.minHeightViewPager = 1073742540;
    }

    /* JADX INFO: renamed from: isAutoScrollingEnabled, reason: from getter */
    public final boolean getIsAutoScrollingEnabled() {
        return this.isAutoScrollingEnabled;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getCurrentItem() <= 0 || !this.isAutoScrollingEnabled) {
            return;
        }
        setCurrentItem(getCurrentItem() - 1);
        setCurrentItem(getCurrentItem() + 1);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.isReMeasure) {
            try {
                View childAt = getChildAt(this.mCurrentPagePosition);
                if (childAt != null) {
                    childAt.measure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(0, 0));
                    int measuredHeight = childAt.getMeasuredHeight();
                    int i10 = this.maxHeightRender;
                    if (i10 != 0) {
                        heightMeasureSpec = i10;
                    }
                    if (View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824) > this.minHeightViewPager && View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824) > this.maxHeightRender) {
                        heightMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
                        this.maxHeightRender = heightMeasureSpec;
                    }
                } else {
                    int i11 = this.maxHeightRender;
                    if (i11 != 0) {
                        heightMeasureSpec = i11;
                    }
                }
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
            }
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    public final void reMeasureCurrentPage(int position) {
        this.mCurrentPagePosition = position;
        requestLayout();
    }

    public final void setAutoScrollingEnabled(boolean z10) {
        this.isAutoScrollingEnabled = z10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFCustomPager(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.minHeightViewPager = 1073742540;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.SFCustomPager);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.isReMeasure = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SFCustomPager_reMeasure, false);
    }
}
