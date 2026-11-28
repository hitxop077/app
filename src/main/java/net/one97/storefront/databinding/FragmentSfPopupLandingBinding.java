package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.customviews.SFCustomPager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class FragmentSfPopupLandingBinding extends VI3TfJlk {
    public final ConstraintLayout clCardLayout;
    public final SFBaseImageView closeButton;
    public final CardView cvFolderView;
    protected View mData;
    public final ConstraintLayout parentCardview;
    public final LinearLayout scrollIndicator;
    public final ShimmerFrameLayout sfLoadingItem;
    public final android.view.View sfNoNetwork;
    public final android.view.View shimmerLl;
    public final TextView title;
    public final android.view.View view;
    public final android.view.View view1;
    public final SFCustomPager viewPager;

    public FragmentSfPopupLandingBinding(Object obj, android.view.View view, int i10, ConstraintLayout constraintLayout, SFBaseImageView sFBaseImageView, CardView cardView, ConstraintLayout constraintLayout2, LinearLayout linearLayout, ShimmerFrameLayout shimmerFrameLayout, android.view.View view2, android.view.View view3, TextView textView, android.view.View view4, android.view.View view5, SFCustomPager sFCustomPager) {
        super(obj, view, i10);
        this.clCardLayout = constraintLayout;
        this.closeButton = sFBaseImageView;
        this.cvFolderView = cardView;
        this.parentCardview = constraintLayout2;
        this.scrollIndicator = linearLayout;
        this.sfLoadingItem = shimmerFrameLayout;
        this.sfNoNetwork = view2;
        this.shimmerLl = view3;
        this.title = textView;
        this.view = view4;
        this.view1 = view5;
        this.viewPager = sFCustomPager;
    }

    public static FragmentSfPopupLandingBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentSfPopupLandingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public View getData() {
        return this.mData;
    }

    public abstract void setData(View view);

    @Deprecated
    public static FragmentSfPopupLandingBinding bind(android.view.View view, Object obj) {
        return (FragmentSfPopupLandingBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_sf_popup_landing);
    }

    @Deprecated
    public static FragmentSfPopupLandingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentSfPopupLandingBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_sf_popup_landing, viewGroup, z10, obj);
    }

    public static FragmentSfPopupLandingBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentSfPopupLandingBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentSfPopupLandingBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_sf_popup_landing, null, false, obj);
    }
}
