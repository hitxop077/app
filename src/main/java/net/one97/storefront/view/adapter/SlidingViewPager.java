package net.one97.storefront.view.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0013J\u0015\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0016H\u0016¢\u0006\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010$\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010&\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010%R\u0016\u0010'\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\u0014\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010(R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010#¨\u0006)"}, d2 = {"Lnet/one97/storefront/view/adapter/SlidingViewPager;", "Landroidx/viewpager/widget/ViewPager;", "Landroidx/viewpager/widget/ViewPager$JQAVH;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/content/res/Resources;", "resource", "", "dp", "dp2px", "(Landroid/content/res/Resources;I)I", "", "enable", "", "setAnimationEnabled", "(Z)V", "fadeEnabled", "setFadeEnabled", "", "fadeFactor", "setFadeFactor", "(F)V", "marginPixels", "setPageMargin", "(I)V", "Landroid/view/View;", Ac.RFQ3AA8.GTM_KEY_PAGE, "position", "transformPage", "(Landroid/view/View;F)V", "MAX_SCALE", "F", "mPageMargin", "I", "mHorizontalPageMargin", "animationEnabled", "Z", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SlidingViewPager extends ViewPager implements ViewPager.JQAVH {
    public static final int $stable = 8;
    private float MAX_SCALE;
    private boolean animationEnabled;
    private boolean fadeEnabled;
    private float fadeFactor;
    private int mHorizontalPageMargin;
    private int mPageMargin;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SlidingViewPager(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int dp2px(Resources resource, int dp2) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        return (int) TypedValue.applyDimension(1, dp2, resource.getDisplayMetrics());
    }

    public final void setAnimationEnabled(boolean enable) {
        this.animationEnabled = enable;
    }

    public final void setFadeEnabled(boolean fadeEnabled) {
        this.fadeEnabled = fadeEnabled;
    }

    public final void setFadeFactor(float fadeFactor) {
        this.fadeFactor = fadeFactor;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setPageMargin(int marginPixels) {
        this.mPageMargin = marginPixels;
        int i10 = this.mHorizontalPageMargin;
        setPadding(i10, marginPixels, i10, marginPixels);
    }

    @Override // androidx.viewpager.widget.ViewPager.JQAVH
    public void transformPage(View page, float position) {
        Intrinsics.checkNotNullParameter(page, "page");
        if (getAdapter() != null) {
            androidx.viewpager.widget.MY3jR adapter = getAdapter();
            Intrinsics.checkNotNull(adapter);
            if (adapter.getCount() == 1) {
                return;
            }
        }
        int i10 = this.mPageMargin;
        if (i10 <= 0 || !this.animationEnabled) {
            return;
        }
        int i11 = this.mHorizontalPageMargin;
        page.setPadding(i11 / 2, i10 / 2, i11 / 2, i10 / 2);
        if (this.MAX_SCALE == 0.0f && position > 0.0f && position < 1.0f) {
            this.MAX_SCALE = position;
        }
        float f10 = position - this.MAX_SCALE;
        float fAbs = Math.abs(f10);
        if (f10 <= -1.0f || f10 >= 1.0f) {
            if (this.fadeEnabled) {
                page.setAlpha(this.fadeFactor);
            }
        } else {
            if (f10 == 0.0f) {
                page.setScaleX((this.MAX_SCALE * 1.5f) + 1.0f);
                page.setScaleY((this.MAX_SCALE * 1.5f) + 1.0f);
                page.setAlpha(1.0f);
                return;
            }
            float f11 = 1;
            float f12 = f11 - fAbs;
            page.setScaleX((this.MAX_SCALE * 1.5f * f12) + f11);
            page.setScaleY(f11 + (this.MAX_SCALE * 1.5f * f12));
            if (this.fadeEnabled) {
                page.setAlpha(Math.max(this.fadeFactor, f12));
            }
        }
    }

    public /* synthetic */ SlidingViewPager(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidingViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.animationEnabled = true;
        this.fadeFactor = 0.5f;
        setClipChildren(false);
        setClipToPadding(false);
        setOverScrollMode(2);
        setPageTransformer(false, this);
        setOffscreenPageLimit(1);
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.mPageMargin = dp2px(resources, 20);
        Resources resources2 = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        int iDp2px = dp2px(resources2, 32);
        this.mHorizontalPageMargin = iDp2px;
        setPadding(iDp2px, 0, iDp2px, 0);
    }
}
