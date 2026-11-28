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
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemSmartIconListBinding extends VI3TfJlk {
    public final RelativeLayout accSmartIconLl;
    public final SFBaseImageView imgSmartIcon;
    protected CustomAction mCustomAction;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final TextView textView;
    public final TextView tvLabel;
    public final TextView tvName;

    public ItemSmartIconListBinding(Object obj, View view, int i10, RelativeLayout relativeLayout, SFBaseImageView sFBaseImageView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.accSmartIconLl = relativeLayout;
        this.imgSmartIcon = sFBaseImageView;
        this.textView = textView;
        this.tvLabel = textView2;
        this.tvName = textView3;
    }

    public static ItemSmartIconListBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemSmartIconListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static ItemSmartIconListBinding bind(View view, Object obj) {
        return (ItemSmartIconListBinding) VI3TfJlk.bind(obj, view, R.layout.item_smart_icon_list);
    }

    @Deprecated
    public static ItemSmartIconListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemSmartIconListBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_icon_list, viewGroup, z10, obj);
    }

    public static ItemSmartIconListBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemSmartIconListBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemSmartIconListBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_icon_list, null, false, obj);
    }
}
