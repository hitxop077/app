package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.client.menusheet.model.SFActionModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutSfMenuItemBinding extends VI3TfJlk {
    public final View actionBarTransparentOverlay;
    public final View bottomBarTransparentOverlay;
    public final ConstraintLayout clMenuRoot;
    protected SFActionModel mActionModel;
    public final RecyclerView rvMenu;

    public LayoutSfMenuItemBinding(Object obj, View view, int i10, View view2, View view3, ConstraintLayout constraintLayout, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.actionBarTransparentOverlay = view2;
        this.bottomBarTransparentOverlay = view3;
        this.clMenuRoot = constraintLayout;
        this.rvMenu = recyclerView;
    }

    public static LayoutSfMenuItemBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutSfMenuItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SFActionModel getActionModel() {
        return this.mActionModel;
    }

    public abstract void setActionModel(SFActionModel sFActionModel);

    @Deprecated
    public static LayoutSfMenuItemBinding bind(View view, Object obj) {
        return (LayoutSfMenuItemBinding) VI3TfJlk.bind(obj, view, R.layout.layout_sf_menu_item_);
    }

    @Deprecated
    public static LayoutSfMenuItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutSfMenuItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_sf_menu_item_, viewGroup, z10, obj);
    }

    public static LayoutSfMenuItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutSfMenuItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutSfMenuItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_sf_menu_item_, null, false, obj);
    }
}
