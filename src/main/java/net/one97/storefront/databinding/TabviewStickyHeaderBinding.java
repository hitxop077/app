package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import net.one97.storefront.R;
import net.one97.storefront.view.viewholder.Tabbed1GridItemViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class TabviewStickyHeaderBinding extends VI3TfJlk {
    public final View Divider;
    public final TabLayout layoutTabs;
    protected Tabbed1GridItemViewHolder mHandler;
    public final RecyclerView rvfilter;
    public final TextView singleTab;
    public final FrameLayout tabContainer;

    public TabviewStickyHeaderBinding(Object obj, View view, int i10, View view2, TabLayout tabLayout, RecyclerView recyclerView, TextView textView, FrameLayout frameLayout) {
        super(obj, view, i10);
        this.Divider = view2;
        this.layoutTabs = tabLayout;
        this.rvfilter = recyclerView;
        this.singleTab = textView;
        this.tabContainer = frameLayout;
    }

    public static TabviewStickyHeaderBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static TabviewStickyHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Tabbed1GridItemViewHolder getHandler() {
        return this.mHandler;
    }

    public abstract void setHandler(Tabbed1GridItemViewHolder tabbed1GridItemViewHolder);

    @Deprecated
    public static TabviewStickyHeaderBinding bind(View view, Object obj) {
        return (TabviewStickyHeaderBinding) VI3TfJlk.bind(obj, view, R.layout.tabview_sticky_header);
    }

    @Deprecated
    public static TabviewStickyHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (TabviewStickyHeaderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.tabview_sticky_header, viewGroup, z10, obj);
    }

    public static TabviewStickyHeaderBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static TabviewStickyHeaderBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (TabviewStickyHeaderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.tabview_sticky_header, null, false, obj);
    }
}
