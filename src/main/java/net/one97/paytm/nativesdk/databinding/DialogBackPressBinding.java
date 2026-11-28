package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class DialogBackPressBinding extends VI3TfJlk {
    public final CardView cvBackPress;
    public final ProgressBar progressBar;
    public final TextView tvBackPressMsg;
    public final RoboTextView tvBackPressTitle;
    public final TextView tvNo;
    public final TextView tvYes;

    public DialogBackPressBinding(Object obj, View view, int i10, CardView cardView, ProgressBar progressBar, TextView textView, RoboTextView roboTextView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.cvBackPress = cardView;
        this.progressBar = progressBar;
        this.tvBackPressMsg = textView;
        this.tvBackPressTitle = roboTextView;
        this.tvNo = textView2;
        this.tvYes = textView3;
    }

    public static DialogBackPressBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static DialogBackPressBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static DialogBackPressBinding bind(View view, Object obj) {
        return (DialogBackPressBinding) VI3TfJlk.bind(obj, view, R.layout.dialog_back_press);
    }

    @Deprecated
    public static DialogBackPressBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (DialogBackPressBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.dialog_back_press, viewGroup, z10, obj);
    }

    public static DialogBackPressBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static DialogBackPressBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (DialogBackPressBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.dialog_back_press, null, false, obj);
    }
}
