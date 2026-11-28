package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
public abstract class SfsItemCarouselToiBinding extends VI3TfJlk {
    public final SFBaseImageView bgImage;
    public final SFBaseImageView iconImage;
    protected CustomAction mCustomAction;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final ConstraintLayout one;
    public final SFRobotoTextView title;
    public final SFRobotoTextView titletxt;

    public SfsItemCarouselToiBinding(Object obj, View view, int i10, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, ConstraintLayout constraintLayout, SFRobotoTextView sFRobotoTextView, SFRobotoTextView sFRobotoTextView2) {
        super(obj, view, i10);
        this.bgImage = sFBaseImageView;
        this.iconImage = sFBaseImageView2;
        this.one = constraintLayout;
        this.title = sFRobotoTextView;
        this.titletxt = sFRobotoTextView2;
    }

    public static SfsItemCarouselToiBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SfsItemCarouselToiBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static SfsItemCarouselToiBinding bind(View view, Object obj) {
        return (SfsItemCarouselToiBinding) VI3TfJlk.bind(obj, view, R.layout.sfs_item_carousel_toi);
    }

    @Deprecated
    public static SfsItemCarouselToiBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SfsItemCarouselToiBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sfs_item_carousel_toi, viewGroup, z10, obj);
    }

    public static SfsItemCarouselToiBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SfsItemCarouselToiBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SfsItemCarouselToiBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sfs_item_carousel_toi, null, false, obj);
    }
}
