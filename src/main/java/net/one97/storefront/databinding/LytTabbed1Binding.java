package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.google.android.material.tabs.TabLayout;
import net.one97.storefront.R;
import net.one97.storefront.customviews.Tabbed1ViewPager;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytTabbed1Binding extends VI3TfJlk {
    public final View Divider;
    public final Gyx10a headerViewStub;
    public final Tabbed1ViewPager infiniteGrid;
    public final TabLayout layoutTabs;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected net.one97.storefront.modal.sfcommon.View mView;
    public final FrameLayout tabContainer;
    public final TextView tabbed1V1Title;
    public final LinearLayout tabbedRootContainer;

    public LytTabbed1Binding(Object obj, View view, int i10, View view2, Gyx10a gyx10a, Tabbed1ViewPager tabbed1ViewPager, TabLayout tabLayout, FrameLayout frameLayout, TextView textView, LinearLayout linearLayout) {
        super(obj, view, i10);
        this.Divider = view2;
        this.headerViewStub = gyx10a;
        this.infiniteGrid = tabbed1ViewPager;
        this.layoutTabs = tabLayout;
        this.tabContainer = frameLayout;
        this.tabbed1V1Title = textView;
        this.tabbedRootContainer = linearLayout;
    }

    public static LytTabbed1Binding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytTabbed1Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public ClickableRVChildViewHolder getHandler() {
        return this.mHandler;
    }

    public net.one97.storefront.modal.sfcommon.View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setView(net.one97.storefront.modal.sfcommon.View view);

    @Deprecated
    public static LytTabbed1Binding bind(View view, Object obj) {
        return (LytTabbed1Binding) VI3TfJlk.bind(obj, view, R.layout.lyt_tabbed1);
    }

    @Deprecated
    public static LytTabbed1Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytTabbed1Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_tabbed1, viewGroup, z10, obj);
    }

    public static LytTabbed1Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytTabbed1Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytTabbed1Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_tabbed1, null, false, obj);
    }
}
