package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutEditCartBinding extends VI3TfJlk {
    public final Button addItemBtn;
    public final SFRobotoTextView itemCountTV;
    public final Button removeItemBtn;

    public LayoutEditCartBinding(Object obj, View view, int i10, Button button, SFRobotoTextView sFRobotoTextView, Button button2) {
        super(obj, view, i10);
        this.addItemBtn = button;
        this.itemCountTV = sFRobotoTextView;
        this.removeItemBtn = button2;
    }

    public static LayoutEditCartBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutEditCartBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutEditCartBinding bind(View view, Object obj) {
        return (LayoutEditCartBinding) VI3TfJlk.bind(obj, view, R.layout.layout_edit_cart);
    }

    @Deprecated
    public static LayoutEditCartBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutEditCartBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_edit_cart, viewGroup, z10, obj);
    }

    public static LayoutEditCartBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutEditCartBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutEditCartBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_edit_cart, null, false, obj);
    }
}
