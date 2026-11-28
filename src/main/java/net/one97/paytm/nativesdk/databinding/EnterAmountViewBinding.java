package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.paymethods.widgets.CustomInstrumentsToolbar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class EnterAmountViewBinding extends VI3TfJlk {
    public final TextView amtError;
    public final EditText amtValue;
    public final View amtView;
    public final View buttonContainer;
    public final DialogPaymentWebProgressNativeBinding dialogWebProgressEnterAmount;
    public final TextView enterAmtTxt;
    public final RelativeLayout loaderContainer;
    public final LottieAnimationView ltvLoading1;
    public final ConstraintLayout mainLayout;
    public final CustomInstrumentsToolbar mainToolbar;
    public final TextView proceedText;
    public final LottieAnimationView progressLoading;
    public final TextView rupeeSymbol;

    public EnterAmountViewBinding(Object obj, View view, int i10, TextView textView, EditText editText, View view2, View view3, DialogPaymentWebProgressNativeBinding dialogPaymentWebProgressNativeBinding, TextView textView2, RelativeLayout relativeLayout, LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout, CustomInstrumentsToolbar customInstrumentsToolbar, TextView textView3, LottieAnimationView lottieAnimationView2, TextView textView4) {
        super(obj, view, i10);
        this.amtError = textView;
        this.amtValue = editText;
        this.amtView = view2;
        this.buttonContainer = view3;
        this.dialogWebProgressEnterAmount = dialogPaymentWebProgressNativeBinding;
        this.enterAmtTxt = textView2;
        this.loaderContainer = relativeLayout;
        this.ltvLoading1 = lottieAnimationView;
        this.mainLayout = constraintLayout;
        this.mainToolbar = customInstrumentsToolbar;
        this.proceedText = textView3;
        this.progressLoading = lottieAnimationView2;
        this.rupeeSymbol = textView4;
    }

    public static EnterAmountViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static EnterAmountViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static EnterAmountViewBinding bind(View view, Object obj) {
        return (EnterAmountViewBinding) VI3TfJlk.bind(obj, view, R.layout.enter_amount_view);
    }

    @Deprecated
    public static EnterAmountViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (EnterAmountViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.enter_amount_view, viewGroup, z10, obj);
    }

    public static EnterAmountViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static EnterAmountViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EnterAmountViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.enter_amount_view, null, false, obj);
    }
}
