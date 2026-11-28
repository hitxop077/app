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
public abstract class ItemSmartIconHeaderBinding extends VI3TfJlk {
    public final ConstraintLayout accClItemParent;
    public final SFBaseImageView gridImage1;
    public final SFBaseImageView gridImage2;
    public final SFBaseImageView gridImage3;
    public final SFRobotoTextView gridText1;
    public final SFRobotoTextView gridText2;
    public final SFRobotoTextView gridText3;
    public final Guideline guideline33;
    public final Guideline guideline66;
    public final SFBaseImageView icRaises1;
    public final SFBaseImageView icRaises2;
    public final SFBaseImageView icRaises3;
    public final View imageContainer1;
    public final View imageContainer2;
    public final View imageContainer3;
    protected SFItemRVViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final TextView tvLabel1;
    public final TextView tvLabel2;
    public final TextView tvLabel3;

    public ItemSmartIconHeaderBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, SFBaseImageView sFBaseImageView3, SFRobotoTextView sFRobotoTextView, SFRobotoTextView sFRobotoTextView2, SFRobotoTextView sFRobotoTextView3, Guideline guideline, Guideline guideline2, SFBaseImageView sFBaseImageView4, SFBaseImageView sFBaseImageView5, SFBaseImageView sFBaseImageView6, View view2, View view3, View view4, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.accClItemParent = constraintLayout;
        this.gridImage1 = sFBaseImageView;
        this.gridImage2 = sFBaseImageView2;
        this.gridImage3 = sFBaseImageView3;
        this.gridText1 = sFRobotoTextView;
        this.gridText2 = sFRobotoTextView2;
        this.gridText3 = sFRobotoTextView3;
        this.guideline33 = guideline;
        this.guideline66 = guideline2;
        this.icRaises1 = sFBaseImageView4;
        this.icRaises2 = sFBaseImageView5;
        this.icRaises3 = sFBaseImageView6;
        this.imageContainer1 = view2;
        this.imageContainer2 = view3;
        this.imageContainer3 = view4;
        this.tvLabel1 = textView;
        this.tvLabel2 = textView2;
        this.tvLabel3 = textView3;
    }

    public static ItemSmartIconHeaderBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemSmartIconHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static ItemSmartIconHeaderBinding bind(View view, Object obj) {
        return (ItemSmartIconHeaderBinding) VI3TfJlk.bind(obj, view, R.layout.item_smart_icon_header);
    }

    @Deprecated
    public static ItemSmartIconHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemSmartIconHeaderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_icon_header, viewGroup, z10, obj);
    }

    public static ItemSmartIconHeaderBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemSmartIconHeaderBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemSmartIconHeaderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_icon_header, null, false, obj);
    }
}
