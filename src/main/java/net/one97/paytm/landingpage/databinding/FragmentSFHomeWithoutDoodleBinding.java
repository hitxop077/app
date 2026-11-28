package net.one97.paytm.landingpage.databinding;

import Ld.AAnYcst;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import net.one97.paytm.homepage.customviews.HomeRecyclerView;
import net.one97.paytm.homepage.viewmodel.SFHomeVM;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class FragmentSFHomeWithoutDoodleBinding extends VI3TfJlk {
    public final SfToolBarLytBinding accCommonToolbar;
    public final ConstraintLayout accContainer;
    public final LinearLayout accFloatingNavContainer;
    public final HomeRecyclerView accHomeRv;
    public final CoordinatorLayout accParentLayout;
    public final LinearLayout accScanBtn;
    public final View actionBarTransparentOverlay;
    public final View bottomTransparentOverlay;
    public final AppBarLayout homeAppBar;
    public final CollapsingToolbarLayout homeCollapsingToolbar;
    public final ConstraintLayout homeHeaderDecor;
    public final LottieAnimationView homelottie;
    public final FrameLayout launchTimeView;
    protected AAnYcst mHandler;
    protected SFHomeVM mViewModel;
    public final LottieAnimationView progressLoader;
    public final LottieAnimationView progressLoaderDark;
    public final TextView scanAnyText;
    public final AppCompatImageView scanIcon;
    public final View screenoverlay;
    public final LinearLayout scrollIndicatorContainer;
    public final View topTransparentOverlay;
    public final Gyx10a vsNoNetwork;

    public FragmentSFHomeWithoutDoodleBinding(Object obj, View view, int i10, SfToolBarLytBinding sfToolBarLytBinding, ConstraintLayout constraintLayout, LinearLayout linearLayout, HomeRecyclerView homeRecyclerView, CoordinatorLayout coordinatorLayout, LinearLayout linearLayout2, View view2, View view3, AppBarLayout appBarLayout, CollapsingToolbarLayout collapsingToolbarLayout, ConstraintLayout constraintLayout2, LottieAnimationView lottieAnimationView, FrameLayout frameLayout, LottieAnimationView lottieAnimationView2, LottieAnimationView lottieAnimationView3, TextView textView, AppCompatImageView appCompatImageView, View view4, LinearLayout linearLayout3, View view5, Gyx10a gyx10a) {
        super(obj, view, i10);
        this.accCommonToolbar = sfToolBarLytBinding;
        this.accContainer = constraintLayout;
        this.accFloatingNavContainer = linearLayout;
        this.accHomeRv = homeRecyclerView;
        this.accParentLayout = coordinatorLayout;
        this.accScanBtn = linearLayout2;
        this.actionBarTransparentOverlay = view2;
        this.bottomTransparentOverlay = view3;
        this.homeAppBar = appBarLayout;
        this.homeCollapsingToolbar = collapsingToolbarLayout;
        this.homeHeaderDecor = constraintLayout2;
        this.homelottie = lottieAnimationView;
        this.launchTimeView = frameLayout;
        this.progressLoader = lottieAnimationView2;
        this.progressLoaderDark = lottieAnimationView3;
        this.scanAnyText = textView;
        this.scanIcon = appCompatImageView;
        this.screenoverlay = view4;
        this.scrollIndicatorContainer = linearLayout3;
        this.topTransparentOverlay = view5;
        this.vsNoNetwork = gyx10a;
    }

    public static FragmentSFHomeWithoutDoodleBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentSFHomeWithoutDoodleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static FragmentSFHomeWithoutDoodleBinding bind(View view, Object obj) {
        return (FragmentSFHomeWithoutDoodleBinding) VI3TfJlk.bind(obj, view, GU39Hcg.fragment_s_f_home_without_doodle);
    }

    @Deprecated
    public static FragmentSFHomeWithoutDoodleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentSFHomeWithoutDoodleBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.fragment_s_f_home_without_doodle, viewGroup, z10, obj);
    }

    public static FragmentSFHomeWithoutDoodleBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentSFHomeWithoutDoodleBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentSFHomeWithoutDoodleBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.fragment_s_f_home_without_doodle, null, false, obj);
    }
}
