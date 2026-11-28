package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.common.widgets.CircularImageView;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class CbItemClaimOffersBinding extends VI3TfJlk {
    public final CircularImageView ivClaimOffer;
    public final SFBaseImageView ivRccViewAll;
    protected CustomAction mCustomAction;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final TextView tvClaimOffer;
    public final TextView tvRccViewAll;

    public CbItemClaimOffersBinding(Object obj, View view, int i10, CircularImageView circularImageView, SFBaseImageView sFBaseImageView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.ivClaimOffer = circularImageView;
        this.ivRccViewAll = sFBaseImageView;
        this.tvClaimOffer = textView;
        this.tvRccViewAll = textView2;
    }

    public static CbItemClaimOffersBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static CbItemClaimOffersBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public SFItemRVViewHolder getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(SFItemRVViewHolder sFItemRVViewHolder);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    @Deprecated
    public static CbItemClaimOffersBinding bind(View view, Object obj) {
        return (CbItemClaimOffersBinding) VI3TfJlk.bind(obj, view, R.layout.cb_item_claim_offers);
    }

    @Deprecated
    public static CbItemClaimOffersBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (CbItemClaimOffersBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.cb_item_claim_offers, viewGroup, z10, obj);
    }

    public static CbItemClaimOffersBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static CbItemClaimOffersBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (CbItemClaimOffersBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.cb_item_claim_offers, null, false, obj);
    }
}
