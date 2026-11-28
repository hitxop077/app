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
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemSmartIconButton2xnBinding extends VI3TfJlk {
    public final TextView button2XNText;
    public final SFBaseImageView buttonIcon;
    public final ConstraintLayout cashbackView2XN;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;

    public ItemSmartIconButton2xnBinding(Object obj, View view, int i10, TextView textView, SFBaseImageView sFBaseImageView, ConstraintLayout constraintLayout) {
        super(obj, view, i10);
        this.button2XNText = textView;
        this.buttonIcon = sFBaseImageView;
        this.cashbackView2XN = constraintLayout;
    }

    public static ItemSmartIconButton2xnBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemSmartIconButton2xnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static ItemSmartIconButton2xnBinding bind(View view, Object obj) {
        return (ItemSmartIconButton2xnBinding) VI3TfJlk.bind(obj, view, R.layout.item_smart_icon_button_2xn);
    }

    @Deprecated
    public static ItemSmartIconButton2xnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemSmartIconButton2xnBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_icon_button_2xn, viewGroup, z10, obj);
    }

    public static ItemSmartIconButton2xnBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemSmartIconButton2xnBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemSmartIconButton2xnBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_icon_button_2xn, null, false, obj);
    }
}
