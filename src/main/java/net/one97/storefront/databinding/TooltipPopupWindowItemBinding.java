package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class TooltipPopupWindowItemBinding extends VI3TfJlk {
    public final TextView title;

    public TooltipPopupWindowItemBinding(Object obj, View view, int i10, TextView textView) {
        super(obj, view, i10);
        this.title = textView;
    }

    public static TooltipPopupWindowItemBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static TooltipPopupWindowItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static TooltipPopupWindowItemBinding bind(View view, Object obj) {
        return (TooltipPopupWindowItemBinding) VI3TfJlk.bind(obj, view, R.layout.tooltip_popup_window_item);
    }

    @Deprecated
    public static TooltipPopupWindowItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (TooltipPopupWindowItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.tooltip_popup_window_item, viewGroup, z10, obj);
    }

    public static TooltipPopupWindowItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static TooltipPopupWindowItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (TooltipPopupWindowItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.tooltip_popup_window_item, null, false, obj);
    }
}
