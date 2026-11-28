package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class NativeInstrumentLoadingSheetBinding extends VI3TfJlk {
    public final LottieAnimationView dotProgressBar;
    protected LoadingInstrumentSheetViewModel mSelectedInstrumentSheetViewModel;
    public final RelativeLayout rlLoading;
    public final TextView tvFetchPaymentMethods;
    public final TextView tvPleaseWait;

    public NativeInstrumentLoadingSheetBinding(Object obj, View view, int i10, LottieAnimationView lottieAnimationView, RelativeLayout relativeLayout, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.dotProgressBar = lottieAnimationView;
        this.rlLoading = relativeLayout;
        this.tvFetchPaymentMethods = textView;
        this.tvPleaseWait = textView2;
    }

    public static NativeInstrumentLoadingSheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static NativeInstrumentLoadingSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public LoadingInstrumentSheetViewModel getSelectedInstrumentSheetViewModel() {
        return this.mSelectedInstrumentSheetViewModel;
    }

    public abstract void setSelectedInstrumentSheetViewModel(LoadingInstrumentSheetViewModel loadingInstrumentSheetViewModel);

    @Deprecated
    public static NativeInstrumentLoadingSheetBinding bind(View view, Object obj) {
        return (NativeInstrumentLoadingSheetBinding) VI3TfJlk.bind(obj, view, R.layout.native_instrument_loading_sheet);
    }

    @Deprecated
    public static NativeInstrumentLoadingSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (NativeInstrumentLoadingSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.native_instrument_loading_sheet, viewGroup, z10, obj);
    }

    public static NativeInstrumentLoadingSheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static NativeInstrumentLoadingSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (NativeInstrumentLoadingSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.native_instrument_loading_sheet, null, false, obj);
    }
}
