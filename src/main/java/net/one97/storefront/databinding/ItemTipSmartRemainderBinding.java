package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemTipSmartRemainderBinding extends VI3TfJlk {
    public final ConstraintLayout clRecco;
    public final SFBaseImageView ivRecco;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected Item mItem;
    protected View mView;
    public final AppCompatTextView tvReccoName;

    public ItemTipSmartRemainderBinding(Object obj, android.view.View view, int i10, ConstraintLayout constraintLayout, SFBaseImageView sFBaseImageView, AppCompatTextView appCompatTextView) {
        super(obj, view, i10);
        this.clRecco = constraintLayout;
        this.ivRecco = sFBaseImageView;
        this.tvReccoName = appCompatTextView;
    }

    public static ItemTipSmartRemainderBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemTipSmartRemainderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setItem(Item item);

    public abstract void setView(View view);

    @Deprecated
    public static ItemTipSmartRemainderBinding bind(android.view.View view, Object obj) {
        return (ItemTipSmartRemainderBinding) VI3TfJlk.bind(obj, view, R.layout.item_tip_smart_remainder);
    }

    @Deprecated
    public static ItemTipSmartRemainderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemTipSmartRemainderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_tip_smart_remainder, viewGroup, z10, obj);
    }

    public static ItemTipSmartRemainderBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemTipSmartRemainderBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemTipSmartRemainderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_tip_smart_remainder, null, false, obj);
    }
}
