package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.transcation.viewmodel.TranscationStatusViewmodel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class LytPaymentStatusSheetBinding extends VI3TfJlk {
    public final LottieAnimationView dotProgressBar;
    public final ImageView iconTranscationStatus;
    public final LinearLayout lytBottomLines;
    protected TranscationStatusViewmodel mTranscationViewModel;
    public final TextView txtAmount;
    public final TextView txtDecimalAmt;
    public final TextView txtTranscationStatus;

    public LytPaymentStatusSheetBinding(Object obj, View view, int i10, LottieAnimationView lottieAnimationView, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.dotProgressBar = lottieAnimationView;
        this.iconTranscationStatus = imageView;
        this.lytBottomLines = linearLayout;
        this.txtAmount = textView;
        this.txtDecimalAmt = textView2;
        this.txtTranscationStatus = textView3;
    }

    public static LytPaymentStatusSheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytPaymentStatusSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public TranscationStatusViewmodel getTranscationViewModel() {
        return this.mTranscationViewModel;
    }

    public abstract void setTranscationViewModel(TranscationStatusViewmodel transcationStatusViewmodel);

    @Deprecated
    public static LytPaymentStatusSheetBinding bind(View view, Object obj) {
        return (LytPaymentStatusSheetBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_payment_status_sheet);
    }

    @Deprecated
    public static LytPaymentStatusSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytPaymentStatusSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_payment_status_sheet, viewGroup, z10, obj);
    }

    public static LytPaymentStatusSheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytPaymentStatusSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytPaymentStatusSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_payment_status_sheet, null, false, obj);
    }
}
