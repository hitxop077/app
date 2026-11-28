package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytRootActionWidgetBinding extends VI3TfJlk {
    public final LinearLayout llRoot;

    public LytRootActionWidgetBinding(Object obj, View view, int i10, LinearLayout linearLayout) {
        super(obj, view, i10);
        this.llRoot = linearLayout;
    }

    public static LytRootActionWidgetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytRootActionWidgetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LytRootActionWidgetBinding bind(View view, Object obj) {
        return (LytRootActionWidgetBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_root_action_widget);
    }

    @Deprecated
    public static LytRootActionWidgetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytRootActionWidgetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_root_action_widget, viewGroup, z10, obj);
    }

    public static LytRootActionWidgetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytRootActionWidgetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytRootActionWidgetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_root_action_widget, null, false, obj);
    }
}
