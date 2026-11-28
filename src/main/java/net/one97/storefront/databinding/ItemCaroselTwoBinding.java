package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemCaroselTwoBinding extends VI3TfJlk {
    public final SFBaseImageView avatar;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final LinearLayout parentView;
    public final View separator;

    public ItemCaroselTwoBinding(Object obj, View view, int i10, SFBaseImageView sFBaseImageView, LinearLayout linearLayout, View view2) {
        super(obj, view, i10);
        this.avatar = sFBaseImageView;
        this.parentView = linearLayout;
        this.separator = view2;
    }

    public static ItemCaroselTwoBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemCaroselTwoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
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

    public abstract void setHandler(SFItemRVViewHolder sFItemRVViewHolder);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    @Deprecated
    public static ItemCaroselTwoBinding bind(View view, Object obj) {
        return (ItemCaroselTwoBinding) VI3TfJlk.bind(obj, view, R.layout.item_carosel_two);
    }

    @Deprecated
    public static ItemCaroselTwoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemCaroselTwoBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_carosel_two, viewGroup, z10, obj);
    }

    public static ItemCaroselTwoBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemCaroselTwoBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemCaroselTwoBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_carosel_two, null, false, obj);
    }
}
