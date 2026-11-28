package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemPortrait3xnBinding extends VI3TfJlk {
    public final ConstraintLayout accPortrait3xnContainer;
    protected CustomAction mCustomAction;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final SFImageView one;
    public final TextView tvLabel;
    public final AppCompatTextView tvName;

    public ItemPortrait3xnBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, SFImageView sFImageView, TextView textView, AppCompatTextView appCompatTextView) {
        super(obj, view, i10);
        this.accPortrait3xnContainer = constraintLayout;
        this.one = sFImageView;
        this.tvLabel = textView;
        this.tvName = appCompatTextView;
    }

    public static ItemPortrait3xnBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemPortrait3xnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static ItemPortrait3xnBinding bind(View view, Object obj) {
        return (ItemPortrait3xnBinding) VI3TfJlk.bind(obj, view, R.layout.item_portrait_3xn);
    }

    @Deprecated
    public static ItemPortrait3xnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemPortrait3xnBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_portrait_3xn, viewGroup, z10, obj);
    }

    public static ItemPortrait3xnBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemPortrait3xnBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemPortrait3xnBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_portrait_3xn, null, false, obj);
    }
}
