package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class LayoutAddNewCardBinding extends VI3TfJlk {
    public final TextView cardNumber;
    public final AppCompatImageView ivAdd;

    public LayoutAddNewCardBinding(Object obj, View view, int i10, TextView textView, AppCompatImageView appCompatImageView) {
        super(obj, view, i10);
        this.cardNumber = textView;
        this.ivAdd = appCompatImageView;
    }

    public static LayoutAddNewCardBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutAddNewCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutAddNewCardBinding bind(View view, Object obj) {
        return (LayoutAddNewCardBinding) VI3TfJlk.bind(obj, view, R.layout.layout_add_new_card);
    }

    @Deprecated
    public static LayoutAddNewCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutAddNewCardBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_add_new_card, viewGroup, z10, obj);
    }

    public static LayoutAddNewCardBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutAddNewCardBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutAddNewCardBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_add_new_card, null, false, obj);
    }
}
