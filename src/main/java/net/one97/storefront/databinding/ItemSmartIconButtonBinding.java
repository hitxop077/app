package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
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
public abstract class ItemSmartIconButtonBinding extends VI3TfJlk {
    public final ConstraintLayout accCashbackView;
    public final LinearLayout accSmartRl;
    public final SFBaseImageView buttonIcon;
    protected CustomAction mCustomAction;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final TextView tvLabel;
    public final SFRobotoTextView tvName;
    public final TextView tvTitle;

    public ItemSmartIconButtonBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, LinearLayout linearLayout, SFBaseImageView sFBaseImageView, TextView textView, SFRobotoTextView sFRobotoTextView, TextView textView2) {
        super(obj, view, i10);
        this.accCashbackView = constraintLayout;
        this.accSmartRl = linearLayout;
        this.buttonIcon = sFBaseImageView;
        this.tvLabel = textView;
        this.tvName = sFRobotoTextView;
        this.tvTitle = textView2;
    }

    public static ItemSmartIconButtonBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemSmartIconButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static ItemSmartIconButtonBinding bind(View view, Object obj) {
        return (ItemSmartIconButtonBinding) VI3TfJlk.bind(obj, view, R.layout.item_smart_icon_button);
    }

    @Deprecated
    public static ItemSmartIconButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemSmartIconButtonBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_icon_button, viewGroup, z10, obj);
    }

    public static ItemSmartIconButtonBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemSmartIconButtonBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemSmartIconButtonBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_icon_button, null, false, obj);
    }
}
