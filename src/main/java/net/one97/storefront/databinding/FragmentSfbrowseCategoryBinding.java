package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class FragmentSfbrowseCategoryBinding extends VI3TfJlk {
    public final View actionBarTransparentOverlay;
    public final ConstraintLayout clRoot;
    public final LottieAnimationView progressLottie;
    public final RecyclerView rvCategory;
    public final RecyclerView rvCategoryItems;
    public final LinearLayout scrollIndicatorContainer;
    public final View topBar;

    public FragmentSfbrowseCategoryBinding(Object obj, View view, int i10, View view2, ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView, RecyclerView recyclerView, RecyclerView recyclerView2, LinearLayout linearLayout, View view3) {
        super(obj, view, i10);
        this.actionBarTransparentOverlay = view2;
        this.clRoot = constraintLayout;
        this.progressLottie = lottieAnimationView;
        this.rvCategory = recyclerView;
        this.rvCategoryItems = recyclerView2;
        this.scrollIndicatorContainer = linearLayout;
        this.topBar = view3;
    }

    public static FragmentSfbrowseCategoryBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentSfbrowseCategoryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentSfbrowseCategoryBinding bind(View view, Object obj) {
        return (FragmentSfbrowseCategoryBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_sfbrowse_category);
    }

    @Deprecated
    public static FragmentSfbrowseCategoryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentSfbrowseCategoryBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_sfbrowse_category, viewGroup, z10, obj);
    }

    public static FragmentSfbrowseCategoryBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentSfbrowseCategoryBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentSfbrowseCategoryBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_sfbrowse_category, null, false, obj);
    }
}
