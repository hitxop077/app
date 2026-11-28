package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class CbItemActiveOfferBinding extends VI3TfJlk {
    public final ConstraintLayout containerNewActiveOffers;
    public final AppCompatTextView detailsTextActiveOffers;
    public final SFBaseImageView imageActiveOffers;
    protected CustomAction mCustomAction;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final SFBaseImageView rightArrowActiveOffers;
    public final ConstraintLayout rootNewActiveOffers;
    public final ProgressBar seekActiveOffers;
    public final AppCompatTextView titleTextActiveOffers;

    public CbItemActiveOfferBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, ConstraintLayout constraintLayout2, ProgressBar progressBar, AppCompatTextView appCompatTextView2) {
        super(obj, view, i10);
        this.containerNewActiveOffers = constraintLayout;
        this.detailsTextActiveOffers = appCompatTextView;
        this.imageActiveOffers = sFBaseImageView;
        this.rightArrowActiveOffers = sFBaseImageView2;
        this.rootNewActiveOffers = constraintLayout2;
        this.seekActiveOffers = progressBar;
        this.titleTextActiveOffers = appCompatTextView2;
    }

    public static CbItemActiveOfferBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static CbItemActiveOfferBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static CbItemActiveOfferBinding bind(View view, Object obj) {
        return (CbItemActiveOfferBinding) VI3TfJlk.bind(obj, view, R.layout.cb_item_active_offer);
    }

    @Deprecated
    public static CbItemActiveOfferBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (CbItemActiveOfferBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.cb_item_active_offer, viewGroup, z10, obj);
    }

    public static CbItemActiveOfferBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static CbItemActiveOfferBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (CbItemActiveOfferBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.cb_item_active_offer, null, false, obj);
    }
}
