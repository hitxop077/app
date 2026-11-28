package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.GenericOfferViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class GenericOffersLayoutBinding extends VI3TfJlk {
    public final Gyx10a headerViewStub;
    protected CustomAction mCustomAction;
    protected GenericOfferViewHolder mHandler;
    protected View mView;
    public final ConstraintLayout parentLayout;
    public final RecyclerView recyclerView;
    public final ShimmerFrameLayout shimmerLayout;
    public final SFBaseImageView shimmerView;
    public final TextView viewAll;
    public final TextView viewTitle;

    public GenericOffersLayoutBinding(Object obj, android.view.View view, int i10, Gyx10a gyx10a, ConstraintLayout constraintLayout, RecyclerView recyclerView, ShimmerFrameLayout shimmerFrameLayout, SFBaseImageView sFBaseImageView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.headerViewStub = gyx10a;
        this.parentLayout = constraintLayout;
        this.recyclerView = recyclerView;
        this.shimmerLayout = shimmerFrameLayout;
        this.shimmerView = sFBaseImageView;
        this.viewAll = textView;
        this.viewTitle = textView2;
    }

    public static GenericOffersLayoutBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static GenericOffersLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public GenericOfferViewHolder getHandler() {
        return this.mHandler;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(GenericOfferViewHolder genericOfferViewHolder);

    public abstract void setView(View view);

    @Deprecated
    public static GenericOffersLayoutBinding bind(android.view.View view, Object obj) {
        return (GenericOffersLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.generic_offers_layout);
    }

    @Deprecated
    public static GenericOffersLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (GenericOffersLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.generic_offers_layout, viewGroup, z10, obj);
    }

    public static GenericOffersLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static GenericOffersLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (GenericOffersLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.generic_offers_layout, null, false, obj);
    }
}
