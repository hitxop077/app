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
import net.one97.storefront.widgets.component.viewholder.FabBaseVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemFloatingNavMultiBinding extends VI3TfJlk {
    public final SFBaseImageView animationView;
    public final SFRobotoTextView categoryTitle;
    public final View dot;
    public final SFBaseImageView groupImageView;
    public final ConstraintLayout itemParent;
    protected FabBaseVH mHandler;
    protected Item mItem;
    protected Integer mPosition;

    public ItemFloatingNavMultiBinding(Object obj, View view, int i10, SFBaseImageView sFBaseImageView, SFRobotoTextView sFRobotoTextView, View view2, SFBaseImageView sFBaseImageView2, ConstraintLayout constraintLayout) {
        super(obj, view, i10);
        this.animationView = sFBaseImageView;
        this.categoryTitle = sFRobotoTextView;
        this.dot = view2;
        this.groupImageView = sFBaseImageView2;
        this.itemParent = constraintLayout;
    }

    public static ItemFloatingNavMultiBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemFloatingNavMultiBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static ItemFloatingNavMultiBinding bind(View view, Object obj) {
        return (ItemFloatingNavMultiBinding) VI3TfJlk.bind(obj, view, R.layout.item_floating_nav_multi);
    }

    @Deprecated
    public static ItemFloatingNavMultiBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemFloatingNavMultiBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_floating_nav_multi, viewGroup, z10, obj);
    }

    public static ItemFloatingNavMultiBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemFloatingNavMultiBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemFloatingNavMultiBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_floating_nav_multi, null, false, obj);
    }
}
