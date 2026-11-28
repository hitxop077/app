package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class FragmentInterstitialBottomSheetBinding extends VI3TfJlk {
    public final Barrier barrierImg;
    public final ConstraintLayout clInterstitialBs;
    public final View ctaBackground;
    public final SFBaseImageView ivClose;
    public final SFBaseImageView ivCtaShimmer;
    public final SFBaseImageView ivHeroImage;
    public final SFBaseImageView ivLeftArrow;
    public final SFBaseImageView ivRightArrow;
    protected Item mItem;
    public final ComposeView timerComposeView;
    public final TextView tvCtaLabel;
    public final TextView tvExpiresIn;
    public final TextView tvName;
    public final TextView tvSubtitle;

    public FragmentInterstitialBottomSheetBinding(Object obj, View view, int i10, Barrier barrier, ConstraintLayout constraintLayout, View view2, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, SFBaseImageView sFBaseImageView3, SFBaseImageView sFBaseImageView4, SFBaseImageView sFBaseImageView5, ComposeView composeView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.barrierImg = barrier;
        this.clInterstitialBs = constraintLayout;
        this.ctaBackground = view2;
        this.ivClose = sFBaseImageView;
        this.ivCtaShimmer = sFBaseImageView2;
        this.ivHeroImage = sFBaseImageView3;
        this.ivLeftArrow = sFBaseImageView4;
        this.ivRightArrow = sFBaseImageView5;
        this.timerComposeView = composeView;
        this.tvCtaLabel = textView;
        this.tvExpiresIn = textView2;
        this.tvName = textView3;
        this.tvSubtitle = textView4;
    }

    public static FragmentInterstitialBottomSheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentInterstitialBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Item getItem() {
        return this.mItem;
    }

    public abstract void setItem(Item item);

    @Deprecated
    public static FragmentInterstitialBottomSheetBinding bind(View view, Object obj) {
        return (FragmentInterstitialBottomSheetBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_interstitial_bottom_sheet);
    }

    @Deprecated
    public static FragmentInterstitialBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentInterstitialBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_interstitial_bottom_sheet, viewGroup, z10, obj);
    }

    public static FragmentInterstitialBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentInterstitialBottomSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentInterstitialBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_interstitial_bottom_sheet, null, false, obj);
    }
}
