package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.instruments.netbanking.view.IndexFastScrollRecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class PromoNbOnlyBottomsheetBinding extends VI3TfJlk {
    public final View bottomSeparator1;
    public final View bottomSeparator2;
    public final FrameLayout disableClickView;
    public final ImageView imgEdtCross;
    public final ImageView imgSearch;
    public final ImageView ivClose;
    public final LayoutResultNotFoundBinding listEmptyLayoutContainer;
    public final LinearLayout llApplyOffer;
    public final LinearLayout llApplyOfferFooter;
    public final LottieAnimationView ltvLoading;
    public final ScrollView nbLoadingView;
    public final ProgressBar pbProgress;
    public final IndexFastScrollRecyclerView rvBankList;
    public final RelativeLayout searchBar;
    public final EditText searchView;
    public final TextView tvApplyOffer;
    public final TextView tvTitle;

    public PromoNbOnlyBottomsheetBinding(Object obj, View view, int i10, View view2, View view3, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, LayoutResultNotFoundBinding layoutResultNotFoundBinding, LinearLayout linearLayout, LinearLayout linearLayout2, LottieAnimationView lottieAnimationView, ScrollView scrollView, ProgressBar progressBar, IndexFastScrollRecyclerView indexFastScrollRecyclerView, RelativeLayout relativeLayout, EditText editText, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.bottomSeparator1 = view2;
        this.bottomSeparator2 = view3;
        this.disableClickView = frameLayout;
        this.imgEdtCross = imageView;
        this.imgSearch = imageView2;
        this.ivClose = imageView3;
        this.listEmptyLayoutContainer = layoutResultNotFoundBinding;
        this.llApplyOffer = linearLayout;
        this.llApplyOfferFooter = linearLayout2;
        this.ltvLoading = lottieAnimationView;
        this.nbLoadingView = scrollView;
        this.pbProgress = progressBar;
        this.rvBankList = indexFastScrollRecyclerView;
        this.searchBar = relativeLayout;
        this.searchView = editText;
        this.tvApplyOffer = textView;
        this.tvTitle = textView2;
    }

    public static PromoNbOnlyBottomsheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PromoNbOnlyBottomsheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PromoNbOnlyBottomsheetBinding bind(View view, Object obj) {
        return (PromoNbOnlyBottomsheetBinding) VI3TfJlk.bind(obj, view, R.layout.promo_nb_only_bottomsheet);
    }

    @Deprecated
    public static PromoNbOnlyBottomsheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PromoNbOnlyBottomsheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.promo_nb_only_bottomsheet, viewGroup, z10, obj);
    }

    public static PromoNbOnlyBottomsheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PromoNbOnlyBottomsheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PromoNbOnlyBottomsheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.promo_nb_only_bottomsheet, null, false, obj);
    }
}
