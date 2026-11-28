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
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class SfItemTiBinding extends VI3TfJlk {
    public final ConstraintLayout accRootLayout;
    public final SFBaseImageView altIcon;
    public final SFBaseImageView backArrow;
    public final View dividerView;
    public final SFBaseImageView icon;
    protected CustomAction mCustomAction;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final TextView name;
    public final TextView subTitle;
    public final TextView title;
    public final TextView tvLabel;

    public SfItemTiBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, View view2, SFBaseImageView sFBaseImageView3, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.accRootLayout = constraintLayout;
        this.altIcon = sFBaseImageView;
        this.backArrow = sFBaseImageView2;
        this.dividerView = view2;
        this.icon = sFBaseImageView3;
        this.name = textView;
        this.subTitle = textView2;
        this.title = textView3;
        this.tvLabel = textView4;
    }

    public static SfItemTiBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SfItemTiBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static SfItemTiBinding bind(View view, Object obj) {
        return (SfItemTiBinding) VI3TfJlk.bind(obj, view, R.layout.sf_item_ti);
    }

    @Deprecated
    public static SfItemTiBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SfItemTiBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_item_ti, viewGroup, z10, obj);
    }

    public static SfItemTiBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SfItemTiBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SfItemTiBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_item_ti, null, false, obj);
    }
}
