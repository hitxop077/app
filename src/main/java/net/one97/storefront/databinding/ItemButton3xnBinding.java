package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemButton3xnBinding extends VI3TfJlk {
    public final ConstraintLayout layout3XN;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final TextView text;

    public ItemButton3xnBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, TextView textView) {
        super(obj, view, i10);
        this.layout3XN = constraintLayout;
        this.text = textView;
    }

    public static ItemButton3xnBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemButton3xnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static ItemButton3xnBinding bind(View view, Object obj) {
        return (ItemButton3xnBinding) VI3TfJlk.bind(obj, view, R.layout.item_button_3xn);
    }

    @Deprecated
    public static ItemButton3xnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemButton3xnBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_button_3xn, viewGroup, z10, obj);
    }

    public static ItemButton3xnBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemButton3xnBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemButton3xnBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_button_3xn, null, false, obj);
    }
}
