package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.google.android.material.imageview.ShapeableImageView;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemListBigBinding extends VI3TfJlk {
    public final ConstraintLayout clParent;
    public final TextView itemAddTag;
    public final ShapeableImageView listBigImage;
    protected CustomAction mCustomAction;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final SFRobotoTextView name;
    public final SFRobotoTextView subTitle;
    public final SFRobotoTextView title;

    public ItemListBigBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, TextView textView, ShapeableImageView shapeableImageView, SFRobotoTextView sFRobotoTextView, SFRobotoTextView sFRobotoTextView2, SFRobotoTextView sFRobotoTextView3) {
        super(obj, view, i10);
        this.clParent = constraintLayout;
        this.itemAddTag = textView;
        this.listBigImage = shapeableImageView;
        this.name = sFRobotoTextView;
        this.subTitle = sFRobotoTextView2;
        this.title = sFRobotoTextView3;
    }

    public static ItemListBigBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemListBigBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static ItemListBigBinding bind(View view, Object obj) {
        return (ItemListBigBinding) VI3TfJlk.bind(obj, view, R.layout.item_list_big);
    }

    @Deprecated
    public static ItemListBigBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemListBigBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_list_big, viewGroup, z10, obj);
    }

    public static ItemListBigBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemListBigBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemListBigBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_list_big, null, false, obj);
    }
}
