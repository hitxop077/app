package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewholder.SmartCard2XNV3VH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ItemCard2xnT2V3Binding extends VI3TfJlk {
    public final ConstraintLayout accLlChild;
    public final AppCompatImageView groupImageView;
    public final AppCompatImageView ivDot;
    public final AppCompatImageView ivImg;
    protected CustomAction mCustomAction;
    protected SmartCard2XNV3VH mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final TextView tvLabel;
    public final AppCompatTextView tvSubTitle;
    public final AppCompatTextView tvTitle;

    public ItemCard2xnT2V3Binding(Object obj, View view, int i10, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, TextView textView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        super(obj, view, i10);
        this.accLlChild = constraintLayout;
        this.groupImageView = appCompatImageView;
        this.ivDot = appCompatImageView2;
        this.ivImg = appCompatImageView3;
        this.tvLabel = textView;
        this.tvSubTitle = appCompatTextView;
        this.tvTitle = appCompatTextView2;
    }

    public static ItemCard2xnT2V3Binding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemCard2xnT2V3Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public SmartCard2XNV3VH getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(SmartCard2XNV3VH smartCard2XNV3VH);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    @Deprecated
    public static ItemCard2xnT2V3Binding bind(View view, Object obj) {
        return (ItemCard2xnT2V3Binding) VI3TfJlk.bind(obj, view, R.layout.item_card_2xn_t2_v3);
    }

    @Deprecated
    public static ItemCard2xnT2V3Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemCard2xnT2V3Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_card_2xn_t2_v3, viewGroup, z10, obj);
    }

    public static ItemCard2xnT2V3Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemCard2xnT2V3Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemCard2xnT2V3Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_card_2xn_t2_v3, null, false, obj);
    }
}
