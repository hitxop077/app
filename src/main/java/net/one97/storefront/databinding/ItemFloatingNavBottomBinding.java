package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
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
public abstract class ItemFloatingNavBottomBinding extends VI3TfJlk {
    public final View activeIndicator;
    public final SFBaseImageView animationView;
    public final SFRobotoTextView categoryTitle;
    public final SFBaseImageView groupImageView;
    public final FrameLayout iconContainer;
    public final LinearLayout itemParent;
    protected FabBaseVH mHandler;
    protected Item mItem;
    protected Integer mPosition;

    public ItemFloatingNavBottomBinding(Object obj, View view, int i10, View view2, SFBaseImageView sFBaseImageView, SFRobotoTextView sFRobotoTextView, SFBaseImageView sFBaseImageView2, FrameLayout frameLayout, LinearLayout linearLayout) {
        super(obj, view, i10);
        this.activeIndicator = view2;
        this.animationView = sFBaseImageView;
        this.categoryTitle = sFRobotoTextView;
        this.groupImageView = sFBaseImageView2;
        this.iconContainer = frameLayout;
        this.itemParent = linearLayout;
    }

    public static ItemFloatingNavBottomBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemFloatingNavBottomBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static ItemFloatingNavBottomBinding bind(View view, Object obj) {
        return (ItemFloatingNavBottomBinding) VI3TfJlk.bind(obj, view, R.layout.item_floating_nav_bottom);
    }

    @Deprecated
    public static ItemFloatingNavBottomBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemFloatingNavBottomBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_floating_nav_bottom, viewGroup, z10, obj);
    }

    public static ItemFloatingNavBottomBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemFloatingNavBottomBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemFloatingNavBottomBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_floating_nav_bottom, null, false, obj);
    }
}
