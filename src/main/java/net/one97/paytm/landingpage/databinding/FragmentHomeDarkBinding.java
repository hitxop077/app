package net.one97.paytm.landingpage.databinding;

import Ld.AAnYcst;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.homepage.viewmodel.SFHomeVM;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class FragmentHomeDarkBinding extends VI3TfJlk {
    public final SfToolBarLytBinding accCommonToolbar;
    public final ShimmerFrameLayout accDarkHomeShimmer;
    public final LinearLayout accFloatingNavContainer;
    public final RelativeLayout accParentLayout;
    public final AppBarLayout appBar;
    public final CoordinatorLayout clParent;
    public final View emptyPixelPaytmLogo;
    public final View emptyPixelScanPay;
    public final FrameLayout frameContainer;
    public final ImageView ivShimmer;
    public final FrameLayout launchTimeView;
    protected AAnYcst mHandler;
    protected SFHomeVM mViewModel;
    public final RecyclerView scannerRV;
    public final LinearLayout scrollIndicatorContainer;
    public final Toolbar toolbar;
    public final CollapsingToolbarLayout toolbarLayout;
    public final Gyx10a vsNoNetwork;

    public FragmentHomeDarkBinding(Object obj, View view, int i10, SfToolBarLytBinding sfToolBarLytBinding, ShimmerFrameLayout shimmerFrameLayout, LinearLayout linearLayout, RelativeLayout relativeLayout, AppBarLayout appBarLayout, CoordinatorLayout coordinatorLayout, View view2, View view3, FrameLayout frameLayout, ImageView imageView, FrameLayout frameLayout2, RecyclerView recyclerView, LinearLayout linearLayout2, Toolbar toolbar, CollapsingToolbarLayout collapsingToolbarLayout, Gyx10a gyx10a) {
        super(obj, view, i10);
        this.accCommonToolbar = sfToolBarLytBinding;
        this.accDarkHomeShimmer = shimmerFrameLayout;
        this.accFloatingNavContainer = linearLayout;
        this.accParentLayout = relativeLayout;
        this.appBar = appBarLayout;
        this.clParent = coordinatorLayout;
        this.emptyPixelPaytmLogo = view2;
        this.emptyPixelScanPay = view3;
        this.frameContainer = frameLayout;
        this.ivShimmer = imageView;
        this.launchTimeView = frameLayout2;
        this.scannerRV = recyclerView;
        this.scrollIndicatorContainer = linearLayout2;
        this.toolbar = toolbar;
        this.toolbarLayout = collapsingToolbarLayout;
        this.vsNoNetwork = gyx10a;
    }

    public static FragmentHomeDarkBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentHomeDarkBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public AAnYcst getHandler() {
        return this.mHandler;
    }

    public SFHomeVM getViewModel() {
        return this.mViewModel;
    }

    public abstract void setHandler(AAnYcst aAnYcst);

    public abstract void setViewModel(SFHomeVM sFHomeVM);

    @Deprecated
    public static FragmentHomeDarkBinding bind(View view, Object obj) {
        return (FragmentHomeDarkBinding) VI3TfJlk.bind(obj, view, GU39Hcg.fragment_home_dark);
    }

    @Deprecated
    public static FragmentHomeDarkBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentHomeDarkBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.fragment_home_dark, viewGroup, z10, obj);
    }

    public static FragmentHomeDarkBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentHomeDarkBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentHomeDarkBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.fragment_home_dark, null, false, obj);
    }
}
