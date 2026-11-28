package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemDefaultBinding extends VI3TfJlk {
    public final TextView defaultText;
    public final ConstraintLayout linearLayout;
    protected Item mDefaultItemData;

    public ItemDefaultBinding(Object obj, View view, int i10, TextView textView, ConstraintLayout constraintLayout) {
        super(obj, view, i10);
        this.defaultText = textView;
        this.linearLayout = constraintLayout;
    }

    public static ItemDefaultBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemDefaultBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Item getDefaultItemData() {
        return this.mDefaultItemData;
    }

    public abstract void setDefaultItemData(Item item);

    @Deprecated
    public static ItemDefaultBinding bind(View view, Object obj) {
        return (ItemDefaultBinding) VI3TfJlk.bind(obj, view, R.layout.item_default);
    }

    @Deprecated
    public static ItemDefaultBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemDefaultBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_default, viewGroup, z10, obj);
    }

    public static ItemDefaultBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemDefaultBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemDefaultBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_default, null, false, obj);
    }
}
