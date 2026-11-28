package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class LayoutResultNotFoundBinding extends VI3TfJlk {
    public final RoboTextView txvMsg;

    public LayoutResultNotFoundBinding(Object obj, View view, int i10, RoboTextView roboTextView) {
        super(obj, view, i10);
        this.txvMsg = roboTextView;
    }

    public static LayoutResultNotFoundBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutResultNotFoundBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutResultNotFoundBinding bind(View view, Object obj) {
        return (LayoutResultNotFoundBinding) VI3TfJlk.bind(obj, view, R.layout.layout_result_not_found);
    }

    @Deprecated
    public static LayoutResultNotFoundBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutResultNotFoundBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_result_not_found, viewGroup, z10, obj);
    }

    public static LayoutResultNotFoundBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutResultNotFoundBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutResultNotFoundBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_result_not_found, null, false, obj);
    }
}
