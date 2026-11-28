package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytTravelWidgetBinding extends VI3TfJlk {
    public final ConstraintLayout accLlParent;
    public final Gyx10a headerViewStub;
    public final LinearLayout llTabLayout;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected View mView;
    public final ShimmerFrameLayout shimmerLayout;
    public final LinearLayout shimmerLl;
    public final TabLayout tabLayout;
    public final TextView viewName;
    public final ViewPager2 viewPager;

    public LytTravelWidgetBinding(Object obj, android.view.View view, int i10, ConstraintLayout constraintLayout, Gyx10a gyx10a, LinearLayout linearLayout, ShimmerFrameLayout shimmerFrameLayout, LinearLayout linearLayout2, TabLayout tabLayout, TextView textView, ViewPager2 viewPager2) {
        super(obj, view, i10);
        this.accLlParent = constraintLayout;
        this.headerViewStub = gyx10a;
        this.llTabLayout = linearLayout;
        this.shimmerLayout = shimmerFrameLayout;
        this.shimmerLl = linearLayout2;
        this.tabLayout = tabLayout;
        this.viewName = textView;
        this.viewPager = viewPager2;
    }

    public static LytTravelWidgetBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytTravelWidgetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public ClickableRVChildViewHolder getHandler() {
        return this.mHandler;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setView(View view);

    @Deprecated
    public static LytTravelWidgetBinding bind(android.view.View view, Object obj) {
        return (LytTravelWidgetBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_travel_widget);
    }

    @Deprecated
    public static LytTravelWidgetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytTravelWidgetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_travel_widget, viewGroup, z10, obj);
    }

    public static LytTravelWidgetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytTravelWidgetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytTravelWidgetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_travel_widget, null, false, obj);
    }
}
