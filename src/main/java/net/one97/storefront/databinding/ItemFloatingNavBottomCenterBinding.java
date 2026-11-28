package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.widgets.component.viewholder.FabBaseVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemFloatingNavBottomCenterBinding extends VI3TfJlk {
    public final SFRobotoTextView categoryTitle;
    public final LinearLayout centerItemParent;
    public final SFBaseImageView groupImageView;
    protected FabBaseVH mHandler;
    protected Item mItem;
    protected Integer mPosition;

    public ItemFloatingNavBottomCenterBinding(Object obj, View view, int i10, SFRobotoTextView sFRobotoTextView, LinearLayout linearLayout, SFBaseImageView sFBaseImageView) {
        super(obj, view, i10);
        this.categoryTitle = sFRobotoTextView;
        this.centerItemParent = linearLayout;
        this.groupImageView = sFBaseImageView;
    }

    public static ItemFloatingNavBottomCenterBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemFloatingNavBottomCenterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public FabBaseVH getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public abstract void setHandler(FabBaseVH fabBaseVH);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    @Deprecated
    public static ItemFloatingNavBottomCenterBinding bind(View view, Object obj) {
        return (ItemFloatingNavBottomCenterBinding) VI3TfJlk.bind(obj, view, R.layout.item_floating_nav_bottom_center);
    }

    @Deprecated
    public static ItemFloatingNavBottomCenterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemFloatingNavBottomCenterBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_floating_nav_bottom_center, viewGroup, z10, obj);
    }

    public static ItemFloatingNavBottomCenterBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemFloatingNavBottomCenterBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemFloatingNavBottomCenterBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_floating_nav_bottom_center, null, false, obj);
    }
}
