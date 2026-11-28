package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class Item1x3Binding extends VI3TfJlk {
    public final SFBaseImageView iconIv;
    public final RelativeLayout layout1X3;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final TextView nameTv;
    public final TextView subtitleTv;
    public final TextView titleTv;

    public Item1x3Binding(Object obj, View view, int i10, SFBaseImageView sFBaseImageView, RelativeLayout relativeLayout, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.iconIv = sFBaseImageView;
        this.layout1X3 = relativeLayout;
        this.nameTv = textView;
        this.subtitleTv = textView2;
        this.titleTv = textView3;
    }

    public static Item1x3Binding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static Item1x3Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static Item1x3Binding bind(View view, Object obj) {
        return (Item1x3Binding) VI3TfJlk.bind(obj, view, R.layout.item_1x3);
    }

    @Deprecated
    public static Item1x3Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (Item1x3Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_1x3, viewGroup, z10, obj);
    }

    public static Item1x3Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static Item1x3Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (Item1x3Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_1x3, null, false, obj);
    }
}
