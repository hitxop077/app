package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class DialogDeleteSavedCardBinding extends VI3TfJlk {
    public final Group grpDeleteConfirmation;
    public final LottieAnimationView ltvLoading;
    public final TextView tvDeleteCardCancel;
    public final TextView tvDeleteCardMsg;
    public final TextView tvDeleteCardProceed;
    public final TextView tvDeleteCardTitle;

    public DialogDeleteSavedCardBinding(Object obj, View view, int i10, Group group, LottieAnimationView lottieAnimationView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.grpDeleteConfirmation = group;
        this.ltvLoading = lottieAnimationView;
        this.tvDeleteCardCancel = textView;
        this.tvDeleteCardMsg = textView2;
        this.tvDeleteCardProceed = textView3;
        this.tvDeleteCardTitle = textView4;
    }

    public static DialogDeleteSavedCardBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static DialogDeleteSavedCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static DialogDeleteSavedCardBinding bind(View view, Object obj) {
        return (DialogDeleteSavedCardBinding) VI3TfJlk.bind(obj, view, R.layout.dialog_delete_saved_card);
    }

    @Deprecated
    public static DialogDeleteSavedCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (DialogDeleteSavedCardBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.dialog_delete_saved_card, viewGroup, z10, obj);
    }

    public static DialogDeleteSavedCardBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static DialogDeleteSavedCardBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (DialogDeleteSavedCardBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.dialog_delete_saved_card, null, false, obj);
    }
}
