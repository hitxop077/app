package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.view.actions.ICategoryClickListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytCategorySelectedBinding extends VI3TfJlk {
    public final ConstraintLayout clParent;
    public final View divider;
    protected String mCategory;
    protected ICategoryClickListener mHandler;
    protected Boolean mIsSelected;
    protected Integer mPosition;
    public final View selectedView;
    public final TextView txvCategory;

    public LytCategorySelectedBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, View view2, View view3, TextView textView) {
        super(obj, view, i10);
        this.clParent = constraintLayout;
        this.divider = view2;
        this.selectedView = view3;
        this.txvCategory = textView;
    }

    public static LytCategorySelectedBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytCategorySelectedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public String getCategory() {
        return this.mCategory;
    }

    public ICategoryClickListener getHandler() {
        return this.mHandler;
    }

    public Boolean getIsSelected() {
        return this.mIsSelected;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public abstract void setCategory(String str);

    public abstract void setHandler(ICategoryClickListener iCategoryClickListener);

    public abstract void setIsSelected(Boolean bool);

    public abstract void setPosition(Integer num);

    @Deprecated
    public static LytCategorySelectedBinding bind(View view, Object obj) {
        return (LytCategorySelectedBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_category_selected);
    }

    @Deprecated
    public static LytCategorySelectedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytCategorySelectedBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_category_selected, viewGroup, z10, obj);
    }

    public static LytCategorySelectedBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytCategorySelectedBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytCategorySelectedBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_category_selected, null, false, obj);
    }
}
