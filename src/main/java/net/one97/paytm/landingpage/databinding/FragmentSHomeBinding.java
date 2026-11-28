package net.one97.paytm.landingpage.databinding;

import Ld.AAnYcst;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.tabs.TabLayout;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.home_refresh.HomeSwipeRefreshLayout;
import net.one97.paytm.homepage.customviews.HomeRecyclerView;
import net.one97.paytm.homepage.viewmodel.SFHomeVM;
import net.one97.paytm.widget.PBPullToRefreshAnimationView;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class FragmentSHomeBinding extends VI3TfJlk {
    public final SfToolBarLytBinding accCommonToolbar;
    public final LinearLayout accFloatingNavContainer;
    public final HomeRecyclerView accHomeRv;
    public final ConstraintLayout accParentLayout;
    public final LinearLayout accScanBtn;
    public final TabLayout accTabLayout;
    public final ImageView ivShimmer;
    public final LottieAnimationView loaderBottom;
    protected AAnYcst mHandler;
    protected SFHomeVM mViewModel;
    public final FrameLayout popupContainer;
    public final ShimmerFrameLayout progressLoader;
    public final PBPullToRefreshAnimationView ptrContainer;
    public final HomeSwipeRefreshLayout pullToRefreshView;
    public final TextView scanAnyText;
    public final AppCompatImageView scanIcon;
    public final View screenoverlay;
    public final LinearLayout scrollIndicatorContainer;
    public final Gyx10a vsNoNetwork;

    public FragmentSHomeBinding(Object obj, View view, int i10, SfToolBarLytBinding sfToolBarLytBinding, LinearLayout linearLayout, HomeRecyclerView homeRecyclerView, ConstraintLayout constraintLayout, LinearLayout linearLayout2, TabLayout tabLayout, ImageView imageView, LottieAnimationView lottieAnimationView, FrameLayout frameLayout, ShimmerFrameLayout shimmerFrameLayout, PBPullToRefreshAnimationView pBPullToRefreshAnimationView, HomeSwipeRefreshLayout homeSwipeRefreshLayout, TextView textView, AppCompatImageView appCompatImageView, View view2, LinearLayout linearLayout3, Gyx10a gyx10a) {
        super(obj, view, i10);
        this.accCommonToolbar = sfToolBarLytBinding;
        this.accFloatingNavContainer = linearLayout;
        this.accHomeRv = homeRecyclerView;
        this.accParentLayout = constraintLayout;
        this.accScanBtn = linearLayout2;
        this.accTabLayout = tabLayout;
        this.ivShimmer = imageView;
        this.loaderBottom = lottieAnimationView;
        this.popupContainer = frameLayout;
        this.progressLoader = shimmerFrameLayout;
        this.ptrContainer = pBPullToRefreshAnimationView;
        this.pullToRefreshView = homeSwipeRefreshLayout;
        this.scanAnyText = textView;
        this.scanIcon = appCompatImageView;
        this.screenoverlay = view2;
        this.scrollIndicatorContainer = linearLayout3;
        this.vsNoNetwork = gyx10a;
    }

    public static FragmentSHomeBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentSHomeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static FragmentSHomeBinding bind(View view, Object obj) {
        return (FragmentSHomeBinding) VI3TfJlk.bind(obj, view, GU39Hcg.fragment_s_home);
    }

    @Deprecated
    public static FragmentSHomeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentSHomeBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.fragment_s_home, viewGroup, z10, obj);
    }

    public static FragmentSHomeBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentSHomeBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentSHomeBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.fragment_s_home, null, false, obj);
    }
}
