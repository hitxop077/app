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
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SmartStatus4xnItemsVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemSmartStatus4xnBinding extends VI3TfJlk {
    public final SFBaseImageView activeItemImage;
    public final Guideline guideline;
    public final SFBaseImageView inactiveItemImage;
    public final SFBaseImageView itemStepCompleted;
    public final TextView itemStepRemaining;
    public final Guideline leftGuidelineProgress;
    public final View leftProgress;
    protected SmartStatus4xnItemsVH mHandler;
    protected Boolean mIsCompleted;
    protected Item mItem;
    public final Guideline rightGuidelineProgress;
    public final View rightProgress;
    public final ConstraintLayout ssItemContainer;

    public ItemSmartStatus4xnBinding(Object obj, View view, int i10, SFBaseImageView sFBaseImageView, Guideline guideline, SFBaseImageView sFBaseImageView2, SFBaseImageView sFBaseImageView3, TextView textView, Guideline guideline2, View view2, Guideline guideline3, View view3, ConstraintLayout constraintLayout) {
        super(obj, view, i10);
        this.activeItemImage = sFBaseImageView;
        this.guideline = guideline;
        this.inactiveItemImage = sFBaseImageView2;
        this.itemStepCompleted = sFBaseImageView3;
        this.itemStepRemaining = textView;
        this.leftGuidelineProgress = guideline2;
        this.leftProgress = view2;
        this.rightGuidelineProgress = guideline3;
        this.rightProgress = view3;
        this.ssItemContainer = constraintLayout;
    }

    public static ItemSmartStatus4xnBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemSmartStatus4xnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SmartStatus4xnItemsVH getHandler() {
        return this.mHandler;
    }

    public Boolean getIsCompleted() {
        return this.mIsCompleted;
    }

    public Item getItem() {
        return this.mItem;
    }

    public abstract void setHandler(SmartStatus4xnItemsVH smartStatus4xnItemsVH);

    public abstract void setIsCompleted(Boolean bool);

    public abstract void setItem(Item item);

    @Deprecated
    public static ItemSmartStatus4xnBinding bind(View view, Object obj) {
        return (ItemSmartStatus4xnBinding) VI3TfJlk.bind(obj, view, R.layout.item_smart_status_4xn);
    }

    @Deprecated
    public static ItemSmartStatus4xnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemSmartStatus4xnBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_status_4xn, viewGroup, z10, obj);
    }

    public static ItemSmartStatus4xnBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemSmartStatus4xnBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemSmartStatus4xnBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_status_4xn, null, false, obj);
    }
}
