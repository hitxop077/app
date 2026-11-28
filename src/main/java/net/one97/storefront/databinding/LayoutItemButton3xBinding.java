package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.OnButton3XClickListener;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutItemButton3xBinding extends VI3TfJlk {
    public final View bottomStrip;
    public final View cashbackOverlay;
    public final ConstraintLayout clParent;
    public final SFBaseImageView iconRefresh;
    protected CustomAction mCustomAction;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected OnButton3XClickListener mListener;
    protected Integer mPosition;
    public final AppCompatTextView name;
    public final AppCompatTextView stripLabel;
    public final AppCompatTextView textRefresh;
    public final AppCompatTextView title;

    public LayoutItemButton3xBinding(Object obj, View view, int i10, View view2, View view3, ConstraintLayout constraintLayout, SFBaseImageView sFBaseImageView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4) {
        super(obj, view, i10);
        this.bottomStrip = view2;
        this.cashbackOverlay = view3;
        this.clParent = constraintLayout;
        this.iconRefresh = sFBaseImageView;
        this.name = appCompatTextView;
        this.stripLabel = appCompatTextView2;
        this.textRefresh = appCompatTextView3;
        this.title = appCompatTextView4;
    }

    public static LayoutItemButton3xBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutItemButton3xBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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

    public OnButton3XClickListener getListener() {
        return this.mListener;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(SFItemRVViewHolder sFItemRVViewHolder);

    public abstract void setItem(Item item);

    public abstract void setListener(OnButton3XClickListener onButton3XClickListener);

    public abstract void setPosition(Integer num);

    @Deprecated
    public static LayoutItemButton3xBinding bind(View view, Object obj) {
        return (LayoutItemButton3xBinding) VI3TfJlk.bind(obj, view, R.layout.layout_item_button_3x);
    }

    @Deprecated
    public static LayoutItemButton3xBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutItemButton3xBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_item_button_3x, viewGroup, z10, obj);
    }

    public static LayoutItemButton3xBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutItemButton3xBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutItemButton3xBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_item_button_3x, null, false, obj);
    }
}
