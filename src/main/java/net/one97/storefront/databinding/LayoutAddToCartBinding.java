package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutAddToCartBinding extends VI3TfJlk {
    public LayoutAddToCartBinding(Object obj, View view, int i10) {
        super(obj, view, i10);
    }

    public static LayoutAddToCartBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutAddToCartBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutAddToCartBinding bind(View view, Object obj) {
        return (LayoutAddToCartBinding) VI3TfJlk.bind(obj, view, R.layout.layout_add_to_cart);
    }

    @Deprecated
    public static LayoutAddToCartBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutAddToCartBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_add_to_cart, viewGroup, z10, obj);
    }

    public static LayoutAddToCartBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutAddToCartBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutAddToCartBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_add_to_cart, null, false, obj);
    }
}
