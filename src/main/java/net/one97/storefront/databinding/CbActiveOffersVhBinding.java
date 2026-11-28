package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.ActiveOfferVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class CbActiveOffersVhBinding extends VI3TfJlk {
    public final RecyclerView cbRvActiveOffers;
    public final ConstraintLayout headerContainer;
    public final Gyx10a headerViewStub;
    protected CustomAction mCustomAction;
    protected ActiveOfferVH mHandler;
    protected View mView;
    public final LinearLayout parentCbActiveOffersVh;
    public final ShimmerFrameLayout shimmerLayout;
    public final android.view.View shimmerView;
    public final TextView viewAll;
    public final SFRobotoTextView viewName;

    public CbActiveOffersVhBinding(Object obj, android.view.View view, int i10, RecyclerView recyclerView, ConstraintLayout constraintLayout, Gyx10a gyx10a, LinearLayout linearLayout, ShimmerFrameLayout shimmerFrameLayout, android.view.View view2, TextView textView, SFRobotoTextView sFRobotoTextView) {
        super(obj, view, i10);
        this.cbRvActiveOffers = recyclerView;
        this.headerContainer = constraintLayout;
        this.headerViewStub = gyx10a;
        this.parentCbActiveOffersVh = linearLayout;
        this.shimmerLayout = shimmerFrameLayout;
        this.shimmerView = view2;
        this.viewAll = textView;
        this.viewName = sFRobotoTextView;
    }

    public static CbActiveOffersVhBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static CbActiveOffersVhBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public ActiveOfferVH getHandler() {
        return this.mHandler;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ActiveOfferVH activeOfferVH);

    public abstract void setView(View view);

    @Deprecated
    public static CbActiveOffersVhBinding bind(android.view.View view, Object obj) {
        return (CbActiveOffersVhBinding) VI3TfJlk.bind(obj, view, R.layout.cb_active_offers_vh);
    }

    @Deprecated
    public static CbActiveOffersVhBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (CbActiveOffersVhBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.cb_active_offers_vh, viewGroup, z10, obj);
    }

    public static CbActiveOffersVhBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static CbActiveOffersVhBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (CbActiveOffersVhBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.cb_active_offers_vh, null, false, obj);
    }
}
