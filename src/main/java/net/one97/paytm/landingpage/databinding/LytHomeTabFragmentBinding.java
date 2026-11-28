package net.one97.paytm.landingpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.homepage.adapter.HomeTabViewPager;
import net.one97.paytm.widget.CustomBottomNavigation;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class LytHomeTabFragmentBinding extends VI3TfJlk {
    public final CustomBottomNavigation bottomTabs;
    public final HomeTabViewPager tabPager;

    public LytHomeTabFragmentBinding(Object obj, View view, int i10, CustomBottomNavigation customBottomNavigation, HomeTabViewPager homeTabViewPager) {
        super(obj, view, i10);
        this.bottomTabs = customBottomNavigation;
        this.tabPager = homeTabViewPager;
    }

    public static LytHomeTabFragmentBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytHomeTabFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LytHomeTabFragmentBinding bind(View view, Object obj) {
        return (LytHomeTabFragmentBinding) VI3TfJlk.bind(obj, view, GU39Hcg.lyt_home_tab_fragment);
    }

    @Deprecated
    public static LytHomeTabFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytHomeTabFragmentBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.lyt_home_tab_fragment, viewGroup, z10, obj);
    }

    public static LytHomeTabFragmentBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytHomeTabFragmentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytHomeTabFragmentBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.lyt_home_tab_fragment, null, false, obj);
    }
}
