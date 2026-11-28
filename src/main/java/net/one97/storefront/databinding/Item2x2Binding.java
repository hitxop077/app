package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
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
public abstract class Item2x2Binding extends VI3TfJlk {
    public final TextView button2XNText;
    public final SFImageView ivImage;
    public final ConstraintLayout layout2X2;
    protected CustomAction mCustomAction;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final TextView textView4;
    public final TextView tvLabel;

    public Item2x2Binding(Object obj, View view, int i10, TextView textView, SFImageView sFImageView, ConstraintLayout constraintLayout, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.button2XNText = textView;
        this.ivImage = sFImageView;
        this.layout2X2 = constraintLayout;
        this.textView4 = textView2;
        this.tvLabel = textView3;
    }

    public static Item2x2Binding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static Item2x2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static Item2x2Binding bind(View view, Object obj) {
        return (Item2x2Binding) VI3TfJlk.bind(obj, view, R.layout.item_2x2);
    }

    @Deprecated
    public static Item2x2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (Item2x2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_2x2, viewGroup, z10, obj);
    }

    public static Item2x2Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static Item2x2Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (Item2x2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_2x2, null, false, obj);
    }
}
