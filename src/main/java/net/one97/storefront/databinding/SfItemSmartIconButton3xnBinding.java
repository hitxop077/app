package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class SfItemSmartIconButton3xnBinding extends VI3TfJlk {
    public final LinearLayout accCashbackView;
    public final LinearLayout accSmartRl;
    public final SFBaseImageView buttonIcon;
    protected CustomAction mCustomAction;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final SFRobotoTextView tvName;

    public SfItemSmartIconButton3xnBinding(Object obj, View view, int i10, LinearLayout linearLayout, LinearLayout linearLayout2, SFBaseImageView sFBaseImageView, SFRobotoTextView sFRobotoTextView) {
        super(obj, view, i10);
        this.accCashbackView = linearLayout;
        this.accSmartRl = linearLayout2;
        this.buttonIcon = sFBaseImageView;
        this.tvName = sFRobotoTextView;
    }

    public static SfItemSmartIconButton3xnBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SfItemSmartIconButton3xnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static SfItemSmartIconButton3xnBinding bind(View view, Object obj) {
        return (SfItemSmartIconButton3xnBinding) VI3TfJlk.bind(obj, view, R.layout.sf_item_smart_icon_button_3xn);
    }

    @Deprecated
    public static SfItemSmartIconButton3xnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SfItemSmartIconButton3xnBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_item_smart_icon_button_3xn, viewGroup, z10, obj);
    }

    public static SfItemSmartIconButton3xnBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SfItemSmartIconButton3xnBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SfItemSmartIconButton3xnBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_item_smart_icon_button_3xn, null, false, obj);
    }
}
