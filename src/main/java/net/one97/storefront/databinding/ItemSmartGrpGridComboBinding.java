package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.customviews.SmartTextView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemSmartGrpGridComboBinding extends VI3TfJlk {
    public final LinearLayout accClParent;
    public final SFRobotoTextView categoryTitle;
    public final SFBaseImageView groupImageView;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final SmartTextView textView;

    public ItemSmartGrpGridComboBinding(Object obj, View view, int i10, LinearLayout linearLayout, SFRobotoTextView sFRobotoTextView, SFBaseImageView sFBaseImageView, SmartTextView smartTextView) {
        super(obj, view, i10);
        this.accClParent = linearLayout;
        this.categoryTitle = sFRobotoTextView;
        this.groupImageView = sFBaseImageView;
        this.textView = smartTextView;
    }

    public static ItemSmartGrpGridComboBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemSmartGrpGridComboBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static ItemSmartGrpGridComboBinding bind(View view, Object obj) {
        return (ItemSmartGrpGridComboBinding) VI3TfJlk.bind(obj, view, R.layout.item_smart_grp_grid_combo);
    }

    @Deprecated
    public static ItemSmartGrpGridComboBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemSmartGrpGridComboBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_grp_grid_combo, viewGroup, z10, obj);
    }

    public static ItemSmartGrpGridComboBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemSmartGrpGridComboBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemSmartGrpGridComboBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_grp_grid_combo, null, false, obj);
    }
}
