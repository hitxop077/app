package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class DialogLytErrorInstrumentBinding extends VI3TfJlk {
    public final LinearLayout btnOkey;
    public final TextView txtDesc;
    public final TextView txtTitle;

    public DialogLytErrorInstrumentBinding(Object obj, View view, int i10, LinearLayout linearLayout, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.btnOkey = linearLayout;
        this.txtDesc = textView;
        this.txtTitle = textView2;
    }

    public static DialogLytErrorInstrumentBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static DialogLytErrorInstrumentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static DialogLytErrorInstrumentBinding bind(View view, Object obj) {
        return (DialogLytErrorInstrumentBinding) VI3TfJlk.bind(obj, view, R.layout.dialog_lyt_error_instrument);
    }

    @Deprecated
    public static DialogLytErrorInstrumentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (DialogLytErrorInstrumentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.dialog_lyt_error_instrument, viewGroup, z10, obj);
    }

    public static DialogLytErrorInstrumentBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static DialogLytErrorInstrumentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (DialogLytErrorInstrumentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.dialog_lyt_error_instrument, null, false, obj);
    }
}
