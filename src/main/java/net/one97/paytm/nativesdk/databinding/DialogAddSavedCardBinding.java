package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class DialogAddSavedCardBinding extends VI3TfJlk {
    public final ImageView imgCancel;
    public final TextView tvAddCardCancel;
    public final TextView tvAddCardMsg;
    public final TextView tvAddCardProceed;
    public final TextView tvAddCardTitle;

    public DialogAddSavedCardBinding(Object obj, View view, int i10, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.imgCancel = imageView;
        this.tvAddCardCancel = textView;
        this.tvAddCardMsg = textView2;
        this.tvAddCardProceed = textView3;
        this.tvAddCardTitle = textView4;
    }

    public static DialogAddSavedCardBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static DialogAddSavedCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static DialogAddSavedCardBinding bind(View view, Object obj) {
        return (DialogAddSavedCardBinding) VI3TfJlk.bind(obj, view, R.layout.dialog_add_saved_card);
    }

    @Deprecated
    public static DialogAddSavedCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (DialogAddSavedCardBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.dialog_add_saved_card, viewGroup, z10, obj);
    }

    public static DialogAddSavedCardBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static DialogAddSavedCardBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (DialogAddSavedCardBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.dialog_add_saved_card, null, false, obj);
    }
}
