package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.customviews.SmartTextView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ItemSmartGrpGridBinding extends VI3TfJlk {
    public final LinearLayout accClParent;
    public final SFRobotoTextView categoryTitle;
    public final SFImageView groupImageView;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final SmartTextView textView;
    public final TextView tvLabel;

    public ItemSmartGrpGridBinding(Object obj, View view, int i10, LinearLayout linearLayout, SFRobotoTextView sFRobotoTextView, SFImageView sFImageView, SmartTextView smartTextView, TextView textView) {
        super(obj, view, i10);
        this.accClParent = linearLayout;
        this.categoryTitle = sFRobotoTextView;
        this.groupImageView = sFImageView;
        this.textView = smartTextView;
        this.tvLabel = textView;
    }

    public static ItemSmartGrpGridBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemSmartGrpGridBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public ClickableRVChildViewHolder getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    @Deprecated
    public static ItemSmartGrpGridBinding bind(View view, Object obj) {
        return (ItemSmartGrpGridBinding) VI3TfJlk.bind(obj, view, R.layout.item_smart_grp_grid);
    }

    @Deprecated
    public static ItemSmartGrpGridBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemSmartGrpGridBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_grp_grid, viewGroup, z10, obj);
    }

    public static ItemSmartGrpGridBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemSmartGrpGridBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemSmartGrpGridBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_grp_grid, null, false, obj);
    }
}
