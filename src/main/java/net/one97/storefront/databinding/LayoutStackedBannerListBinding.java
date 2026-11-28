package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.StackedBannerListVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutStackedBannerListBinding extends VI3TfJlk {
    public final View background;
    public final ConstraintLayout clStackedBanner;
    protected StackedBannerListVH mHandler;
    protected net.one97.storefront.modal.sfcommon.View mView;
    public final RecyclerView rvStackedBannerRV;
    public final ShimmerFrameLayout shimmerLayout;
    public final SFBaseImageView shimmerView;
    public final AppCompatTextView tvStackedBannerWidgetTitle;

    public LayoutStackedBannerListBinding(Object obj, View view, int i10, View view2, ConstraintLayout constraintLayout, RecyclerView recyclerView, ShimmerFrameLayout shimmerFrameLayout, SFBaseImageView sFBaseImageView, AppCompatTextView appCompatTextView) {
        super(obj, view, i10);
        this.background = view2;
        this.clStackedBanner = constraintLayout;
        this.rvStackedBannerRV = recyclerView;
        this.shimmerLayout = shimmerFrameLayout;
        this.shimmerView = sFBaseImageView;
        this.tvStackedBannerWidgetTitle = appCompatTextView;
    }

    public static LayoutStackedBannerListBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutStackedBannerListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public StackedBannerListVH getHandler() {
        return this.mHandler;
    }

    public net.one97.storefront.modal.sfcommon.View getView() {
        return this.mView;
    }

    public abstract void setHandler(StackedBannerListVH stackedBannerListVH);

    public abstract void setView(net.one97.storefront.modal.sfcommon.View view);

    @Deprecated
    public static LayoutStackedBannerListBinding bind(View view, Object obj) {
        return (LayoutStackedBannerListBinding) VI3TfJlk.bind(obj, view, R.layout.layout_stacked_banner_list);
    }

    @Deprecated
    public static LayoutStackedBannerListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutStackedBannerListBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_stacked_banner_list, viewGroup, z10, obj);
    }

    public static LayoutStackedBannerListBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutStackedBannerListBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutStackedBannerListBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_stacked_banner_list, null, false, obj);
    }
}
