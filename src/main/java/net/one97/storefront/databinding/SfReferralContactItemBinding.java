package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class SfReferralContactItemBinding extends VI3TfJlk {
    public final SFRobotoTextView ctaTv;
    public final SFBaseImageView ivImage;
    public final SFBaseImageView ivReferred;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    protected View mView;
    public final SFRobotoTextView tvName;
    public final AppCompatTextView tvUserInital;

    public SfReferralContactItemBinding(Object obj, android.view.View view, int i10, SFRobotoTextView sFRobotoTextView, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, SFRobotoTextView sFRobotoTextView2, AppCompatTextView appCompatTextView) {
        super(obj, view, i10);
        this.ctaTv = sFRobotoTextView;
        this.ivImage = sFBaseImageView;
        this.ivReferred = sFBaseImageView2;
        this.tvName = sFRobotoTextView2;
        this.tvUserInital = appCompatTextView;
    }

    public static SfReferralContactItemBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SfReferralContactItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public ClickableRVChildViewHolder getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    public abstract void setView(View view);

    @Deprecated
    public static SfReferralContactItemBinding bind(android.view.View view, Object obj) {
        return (SfReferralContactItemBinding) VI3TfJlk.bind(obj, view, R.layout.sf_referral_contact_item);
    }

    @Deprecated
    public static SfReferralContactItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SfReferralContactItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_referral_contact_item, viewGroup, z10, obj);
    }

    public static SfReferralContactItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SfReferralContactItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SfReferralContactItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_referral_contact_item, null, false, obj);
    }
}
