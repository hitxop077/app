package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class FragmentPromoPayoptionsBinding extends VI3TfJlk {
    public final View bottomSeparator1;
    public final View bottomSeparator2;
    public final FrameLayout disableClickView;
    public final ImageView imgCancel;
    public final LinearLayout llApplyOffer;
    public final LinearLayout llApplyOfferContainer;
    public final LottieAnimationView ltvLoading;
    public final LottieAnimationView ltvLoadingConfig;
    public final TextView noPaymodeAvailable;
    public final NestedScrollView promoScrollView;
    public final RelativeLayout rootContainer;
    public final RecyclerView rvPromoPayOptions;
    public final TextView tvApplyOffer;
    public final TextView tvBsTitle;
    public final TextView tvOfferText;

    public FragmentPromoPayoptionsBinding(Object obj, View view, int i10, View view2, View view3, FrameLayout frameLayout, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, LottieAnimationView lottieAnimationView, LottieAnimationView lottieAnimationView2, TextView textView, NestedScrollView nestedScrollView, RelativeLayout relativeLayout, RecyclerView recyclerView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.bottomSeparator1 = view2;
        this.bottomSeparator2 = view3;
        this.disableClickView = frameLayout;
        this.imgCancel = imageView;
        this.llApplyOffer = linearLayout;
        this.llApplyOfferContainer = linearLayout2;
        this.ltvLoading = lottieAnimationView;
        this.ltvLoadingConfig = lottieAnimationView2;
        this.noPaymodeAvailable = textView;
        this.promoScrollView = nestedScrollView;
        this.rootContainer = relativeLayout;
        this.rvPromoPayOptions = recyclerView;
        this.tvApplyOffer = textView2;
        this.tvBsTitle = textView3;
        this.tvOfferText = textView4;
    }

    public static FragmentPromoPayoptionsBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentPromoPayoptionsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentPromoPayoptionsBinding bind(View view, Object obj) {
        return (FragmentPromoPayoptionsBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_promo_payoptions);
    }

    @Deprecated
    public static FragmentPromoPayoptionsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentPromoPayoptionsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_promo_payoptions, viewGroup, z10, obj);
    }

    public static FragmentPromoPayoptionsBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentPromoPayoptionsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentPromoPayoptionsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_promo_payoptions, null, false, obj);
    }
}
