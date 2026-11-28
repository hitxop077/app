package net.one97.paytm.landingpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.searchv2.customview.HomeSearchHeaderComposeView;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class FragmentSearchV2Binding extends VI3TfJlk {
    public final View actionBarTransparentOverlay;
    protected Boolean mIsFromBottomTab;
    public final View noNetworkLayout;
    public final ConstraintLayout rootView;
    public final HomeSearchHeaderComposeView searchHeader;
    public final RecyclerView searchPillsRv;
    public final RecyclerView searchRv;
    public final View somethingWrongLayout;
    public final FrameLayout upiLayout;

    public FragmentSearchV2Binding(Object obj, View view, int i10, View view2, View view3, ConstraintLayout constraintLayout, HomeSearchHeaderComposeView homeSearchHeaderComposeView, RecyclerView recyclerView, RecyclerView recyclerView2, View view4, FrameLayout frameLayout) {
        super(obj, view, i10);
        this.actionBarTransparentOverlay = view2;
        this.noNetworkLayout = view3;
        this.rootView = constraintLayout;
        this.searchHeader = homeSearchHeaderComposeView;
        this.searchPillsRv = recyclerView;
        this.searchRv = recyclerView2;
        this.somethingWrongLayout = view4;
        this.upiLayout = frameLayout;
    }

    public static FragmentSearchV2Binding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentSearchV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Boolean getIsFromBottomTab() {
        return this.mIsFromBottomTab;
    }

    public abstract void setIsFromBottomTab(Boolean bool);

    @Deprecated
    public static FragmentSearchV2Binding bind(View view, Object obj) {
        return (FragmentSearchV2Binding) VI3TfJlk.bind(obj, view, GU39Hcg.fragment_search_v2);
    }

    @Deprecated
    public static FragmentSearchV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentSearchV2Binding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.fragment_search_v2, viewGroup, z10, obj);
    }

    public static FragmentSearchV2Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentSearchV2Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentSearchV2Binding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.fragment_search_v2, null, false, obj);
    }
}
