package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutCategoryListItemBinding extends VI3TfJlk {
    public final SFBaseImageView categoryIcon;
    public final SFRobotoTextView categoryTitle;
    public final LinearLayout firstItemImageContainer;
    public final Group gridContainer1;
    public final SFBaseImageView icRaises;
    protected String mImageUrl;
    protected String mLabel;
    protected String mName;
    public final TextView tvLabel;

    public LayoutCategoryListItemBinding(Object obj, View view, int i10, SFBaseImageView sFBaseImageView, SFRobotoTextView sFRobotoTextView, LinearLayout linearLayout, Group group, SFBaseImageView sFBaseImageView2, TextView textView) {
        super(obj, view, i10);
        this.categoryIcon = sFBaseImageView;
        this.categoryTitle = sFRobotoTextView;
        this.firstItemImageContainer = linearLayout;
        this.gridContainer1 = group;
        this.icRaises = sFBaseImageView2;
        this.tvLabel = textView;
    }

    public static LayoutCategoryListItemBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutCategoryListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public String getImageUrl() {
        return this.mImageUrl;
    }

    public String getLabel() {
        return this.mLabel;
    }

    public String getName() {
        return this.mName;
    }

    public abstract void setImageUrl(String str);

    public abstract void setLabel(String str);

    public abstract void setName(String str);

    @Deprecated
    public static LayoutCategoryListItemBinding bind(View view, Object obj) {
        return (LayoutCategoryListItemBinding) VI3TfJlk.bind(obj, view, R.layout.layout_category_list_item);
    }

    @Deprecated
    public static LayoutCategoryListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutCategoryListItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_category_list_item, viewGroup, z10, obj);
    }

    public static LayoutCategoryListItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutCategoryListItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutCategoryListItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_category_list_item, null, false, obj);
    }
}
