package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemRowBinding extends VI3TfJlk {
    public final SFRobotoTextView SFRobotoTextView;
    public final SFRobotoTextView SFRobotoTextView2;
    public final SFRobotoTextView SFRobotoTextView3;
    public final TextView badgeTV;
    public final SFRobotoTextView caption;
    public final TextView cashbackText;
    public final Guideline guideEnd;
    public final Guideline guideStart;
    public final TextView itemAddTag;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final TextView offerText;
    public final ConstraintLayout parentLayout;
    public final SFBaseImageView rowImage;
    public final SFBaseImageView tickImage;

    public ItemRowBinding(Object obj, View view, int i10, SFRobotoTextView sFRobotoTextView, SFRobotoTextView sFRobotoTextView2, SFRobotoTextView sFRobotoTextView3, TextView textView, SFRobotoTextView sFRobotoTextView4, TextView textView2, Guideline guideline, Guideline guideline2, TextView textView3, TextView textView4, ConstraintLayout constraintLayout, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2) {
        super(obj, view, i10);
        this.SFRobotoTextView = sFRobotoTextView;
        this.SFRobotoTextView2 = sFRobotoTextView2;
        this.SFRobotoTextView3 = sFRobotoTextView3;
        this.badgeTV = textView;
        this.caption = sFRobotoTextView4;
        this.cashbackText = textView2;
        this.guideEnd = guideline;
        this.guideStart = guideline2;
        this.itemAddTag = textView3;
        this.offerText = textView4;
        this.parentLayout = constraintLayout;
        this.rowImage = sFBaseImageView;
        this.tickImage = sFBaseImageView2;
    }

    public static ItemRowBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemRowBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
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

    public abstract void setHandler(SFItemRVViewHolder sFItemRVViewHolder);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    @Deprecated
    public static ItemRowBinding bind(View view, Object obj) {
        return (ItemRowBinding) VI3TfJlk.bind(obj, view, R.layout.item_row);
    }

    @Deprecated
    public static ItemRowBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemRowBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_row, viewGroup, z10, obj);
    }

    public static ItemRowBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemRowBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemRowBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_row, null, false, obj);
    }
}
