package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutSfH5WidgetBinding extends VI3TfJlk {
    public final ComposeView h5ComposeView;

    public LayoutSfH5WidgetBinding(Object obj, View view, int i10, ComposeView composeView) {
        super(obj, view, i10);
        this.h5ComposeView = composeView;
    }

    public static LayoutSfH5WidgetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutSfH5WidgetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutSfH5WidgetBinding bind(View view, Object obj) {
        return (LayoutSfH5WidgetBinding) VI3TfJlk.bind(obj, view, R.layout.layout_sf_h5_widget);
    }

    @Deprecated
    public static LayoutSfH5WidgetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutSfH5WidgetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_sf_h5_widget, viewGroup, z10, obj);
    }

    public static LayoutSfH5WidgetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutSfH5WidgetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutSfH5WidgetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_sf_h5_widget, null, false, obj);
    }
}
