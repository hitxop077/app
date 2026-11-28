package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutWidgetWithSeparatorBinding extends VI3TfJlk {
    public final LinearLayout accLlParent;
    public final RecyclerView accRv;
    public final View separatorBottom;
    public final View separatorTop;

    public LayoutWidgetWithSeparatorBinding(Object obj, View view, int i10, LinearLayout linearLayout, RecyclerView recyclerView, View view2, View view3) {
        super(obj, view, i10);
        this.accLlParent = linearLayout;
        this.accRv = recyclerView;
        this.separatorBottom = view2;
        this.separatorTop = view3;
    }

    public static LayoutWidgetWithSeparatorBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutWidgetWithSeparatorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutWidgetWithSeparatorBinding bind(View view, Object obj) {
        return (LayoutWidgetWithSeparatorBinding) VI3TfJlk.bind(obj, view, R.layout.layout_widget_with_separator);
    }

    @Deprecated
    public static LayoutWidgetWithSeparatorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutWidgetWithSeparatorBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_widget_with_separator, viewGroup, z10, obj);
    }

    public static LayoutWidgetWithSeparatorBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutWidgetWithSeparatorBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutWidgetWithSeparatorBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_widget_with_separator, null, false, obj);
    }
}
