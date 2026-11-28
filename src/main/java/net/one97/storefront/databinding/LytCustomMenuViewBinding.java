package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.client.menusheet.model.SFMenuModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytCustomMenuViewBinding extends VI3TfJlk {
    public final TextView dismissCancel;
    protected SFMenuModel mMenuModel;
    public final RecyclerView rvMenu;

    public LytCustomMenuViewBinding(Object obj, View view, int i10, TextView textView, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.dismissCancel = textView;
        this.rvMenu = recyclerView;
    }

    public static LytCustomMenuViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytCustomMenuViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SFMenuModel getMenuModel() {
        return this.mMenuModel;
    }

    public abstract void setMenuModel(SFMenuModel sFMenuModel);

    @Deprecated
    public static LytCustomMenuViewBinding bind(View view, Object obj) {
        return (LytCustomMenuViewBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_custom_menu_view);
    }

    @Deprecated
    public static LytCustomMenuViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytCustomMenuViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_custom_menu_view, viewGroup, z10, obj);
    }

    public static LytCustomMenuViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytCustomMenuViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytCustomMenuViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_custom_menu_view, null, false, obj);
    }
}
