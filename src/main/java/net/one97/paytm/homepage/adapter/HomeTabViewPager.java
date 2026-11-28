package net.one97.paytm.homepage.adapter;

import Jd.XbU7b;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.MY3jR;
import androidx.viewpager.widget.ViewPager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.home.ITabFragment;
import net.one97.paytm.homepage.adapter.HomeTabViewPager;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\tH\u0016J\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/homepage/adapter/HomeTabViewPager;", "Landroidx/viewpager/widget/ViewPager;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "onInterceptTouchEvent", "", GAUtil.EVENT, "Landroid/view/MotionEvent;", "onTouchEvent", "canScrollHorizontally", "direction", "", "setCurrentItem", "", TooltipItemAddressModel.TYPE_ITEM, "smoothScroll", "deeplink", "", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class HomeTabViewPager extends ViewPager {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeTabViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void sMxPLer(HomeTabViewPager homeTabViewPager, int i10, String str) {
        MY3jR adapter = homeTabViewPager.getAdapter();
        if (adapter == null || !(adapter instanceof XbU7b)) {
            return;
        }
        ITabFragment iTabFragmentDUI84 = ((XbU7b) adapter).dUI84(i10);
        iTabFragmentDUI84.onTabSelected();
        if (StringUtils.isEmpty(str)) {
            return;
        }
        iTabFragmentDUI84.onDeeplink(str);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean canScrollHorizontally(int direction) {
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int item, boolean smoothScroll) {
        setCurrentItem(item, smoothScroll, "");
    }

    public final void setCurrentItem(final int item, boolean smoothScroll, final String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        super.setCurrentItem(item, smoothScroll);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: Jd.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                HomeTabViewPager.sMxPLer(this.njNibPNp, item, deeplink);
            }
        }, 200L);
    }
}
