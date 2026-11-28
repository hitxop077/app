package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.design.element.PaytmBrandBandView;
import net.one97.storefront.R;
import net.one97.storefront.customviews.InfiniteGridCustomRecyclerview;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class SfLytTabbed1FragmentBinding extends VI3TfJlk {
    public final PaytmBrandBandView accBlueStrip;
    public final RecyclerView filterContainer;
    public final InfiniteGridCustomRecyclerview gridTabsContainer;
    public final FrameLayout gridTabsContainerFrame;
    public final SFBaseImageView ivNoData;
    public final SFBaseImageView ivNoInternet;
    protected CustomAction mCustomAction;
    public final ProgressBar mainProgressBar;
    public final LinearLayout noNetworkLL;
    public final TextView noNwText;
    public final LinearLayout noResultAvailableLL;
    public final LottieAnimationView progressLoader;
    public final LinearLayout retryButton;
    public final SFBaseImageView retryIcon;
    public final TextView retryText;
    public final LinearLayout tab1Cta;
    public final TextView tab1CtaTv;
    public final TextView tv;
    public final TextView viewName;

    public SfLytTabbed1FragmentBinding(Object obj, View view, int i10, PaytmBrandBandView paytmBrandBandView, RecyclerView recyclerView, InfiniteGridCustomRecyclerview infiniteGridCustomRecyclerview, FrameLayout frameLayout, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, ProgressBar progressBar, LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, LottieAnimationView lottieAnimationView, LinearLayout linearLayout3, SFBaseImageView sFBaseImageView3, TextView textView2, LinearLayout linearLayout4, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i10);
        this.accBlueStrip = paytmBrandBandView;
        this.filterContainer = recyclerView;
        this.gridTabsContainer = infiniteGridCustomRecyclerview;
        this.gridTabsContainerFrame = frameLayout;
        this.ivNoData = sFBaseImageView;
        this.ivNoInternet = sFBaseImageView2;
        this.mainProgressBar = progressBar;
        this.noNetworkLL = linearLayout;
        this.noNwText = textView;
        this.noResultAvailableLL = linearLayout2;
        this.progressLoader = lottieAnimationView;
        this.retryButton = linearLayout3;
        this.retryIcon = sFBaseImageView3;
        this.retryText = textView2;
        this.tab1Cta = linearLayout4;
        this.tab1CtaTv = textView3;
        this.tv = textView4;
        this.viewName = textView5;
    }

    public static SfLytTabbed1FragmentBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SfLytTabbed1FragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public abstract void setCustomAction(CustomAction customAction);

    @Deprecated
    public static SfLytTabbed1FragmentBinding bind(View view, Object obj) {
        return (SfLytTabbed1FragmentBinding) VI3TfJlk.bind(obj, view, R.layout.sf_lyt_tabbed1_fragment);
    }

    @Deprecated
    public static SfLytTabbed1FragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SfLytTabbed1FragmentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_lyt_tabbed1_fragment, viewGroup, z10, obj);
    }

    public static SfLytTabbed1FragmentBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SfLytTabbed1FragmentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SfLytTabbed1FragmentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_lyt_tabbed1_fragment, null, false, obj);
    }
}
