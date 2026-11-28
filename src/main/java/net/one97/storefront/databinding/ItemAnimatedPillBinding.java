package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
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
public abstract class ItemAnimatedPillBinding extends VI3TfJlk {
    public final LinearLayout accItemPill;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    protected View mView;
    public final SFBaseImageView thumbnail;
    public final ViewFlipper viewFlipper;

    public ItemAnimatedPillBinding(Object obj, android.view.View view, int i10, LinearLayout linearLayout, SFBaseImageView sFBaseImageView, ViewFlipper viewFlipper) {
        super(obj, view, i10);
        this.accItemPill = linearLayout;
        this.thumbnail = sFBaseImageView;
        this.viewFlipper = viewFlipper;
    }

    public static ItemAnimatedPillBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemAnimatedPillBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    public abstract void setView(View view);

    @Deprecated
    public static ItemAnimatedPillBinding bind(android.view.View view, Object obj) {
        return (ItemAnimatedPillBinding) VI3TfJlk.bind(obj, view, R.layout.item_animated_pill);
    }

    @Deprecated
    public static ItemAnimatedPillBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemAnimatedPillBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_animated_pill, viewGroup, z10, obj);
    }

    public static ItemAnimatedPillBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemAnimatedPillBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemAnimatedPillBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_animated_pill, null, false, obj);
    }
}
