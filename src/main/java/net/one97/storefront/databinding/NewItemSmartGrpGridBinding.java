package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class NewItemSmartGrpGridBinding extends VI3TfJlk {
    public final ConstraintLayout accClParent;
    public final SFRobotoTextView categoryTitle;
    public final SFBaseImageView groupImageView;
    public final SFBaseImageView groupImageViewSmall;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final TextView tvLabel;

    public NewItemSmartGrpGridBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, SFRobotoTextView sFRobotoTextView, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, TextView textView) {
        super(obj, view, i10);
        this.accClParent = constraintLayout;
        this.categoryTitle = sFRobotoTextView;
        this.groupImageView = sFBaseImageView;
        this.groupImageViewSmall = sFBaseImageView2;
        this.tvLabel = textView;
    }

    public static NewItemSmartGrpGridBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static NewItemSmartGrpGridBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static NewItemSmartGrpGridBinding bind(View view, Object obj) {
        return (NewItemSmartGrpGridBinding) VI3TfJlk.bind(obj, view, R.layout.new_item_smart_grp_grid);
    }

    @Deprecated
    public static NewItemSmartGrpGridBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (NewItemSmartGrpGridBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.new_item_smart_grp_grid, viewGroup, z10, obj);
    }

    public static NewItemSmartGrpGridBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static NewItemSmartGrpGridBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (NewItemSmartGrpGridBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.new_item_smart_grp_grid, null, false, obj);
    }
}
