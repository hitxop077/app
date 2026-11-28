package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.design.element.PaytmButton;
import net.one97.paytm.upi.common.util.UpiCircularImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentUpiMandateMoneyRequestDialogBinding extends androidx.databinding.VI3TfJlk {
    public final TextView constraintNote;
    public final Guideline guideline6;
    public final ImageView imageView12;
    public final TextView initialsTv;
    public final ConstraintLayout parentConst;
    public final UpiCircularImageView receiverIv;
    public final ConstraintLayout relativeLayout4;
    public final TextView tvMandateRule;
    public final TextView tvOrderDetails;
    public final TextView tvUpiAmount;
    public final TextView upiBankName;
    public final TextView upiBankUpiid;
    public final PaytmButton upiDecline;
    public final TextView upiMarkSpam;
    public final PaytmButton upiPay;
    public final TextView upiPaymentRequest;
    public final LottieAnimationView upiProgressBar;

    public FragmentUpiMandateMoneyRequestDialogBinding(Object obj, View view, int i10, TextView textView, Guideline guideline, ImageView imageView, TextView textView2, ConstraintLayout constraintLayout, UpiCircularImageView upiCircularImageView, ConstraintLayout constraintLayout2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, PaytmButton paytmButton, TextView textView8, PaytmButton paytmButton2, TextView textView9, LottieAnimationView lottieAnimationView) {
        super(obj, view, i10);
        this.constraintNote = textView;
        this.guideline6 = guideline;
        this.imageView12 = imageView;
        this.initialsTv = textView2;
        this.parentConst = constraintLayout;
        this.receiverIv = upiCircularImageView;
        this.relativeLayout4 = constraintLayout2;
        this.tvMandateRule = textView3;
        this.tvOrderDetails = textView4;
        this.tvUpiAmount = textView5;
        this.upiBankName = textView6;
        this.upiBankUpiid = textView7;
        this.upiDecline = paytmButton;
        this.upiMarkSpam = textView8;
        this.upiPay = paytmButton2;
        this.upiPaymentRequest = textView9;
        this.upiProgressBar = lottieAnimationView;
    }

    public static FragmentUpiMandateMoneyRequestDialogBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentUpiMandateMoneyRequestDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentUpiMandateMoneyRequestDialogBinding bind(View view, Object obj) {
        return (FragmentUpiMandateMoneyRequestDialogBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.fragment_upi_mandate_money_request_dialog);
    }

    @Deprecated
    public static FragmentUpiMandateMoneyRequestDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentUpiMandateMoneyRequestDialogBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.fragment_upi_mandate_money_request_dialog, viewGroup, z10, obj);
    }

    public static FragmentUpiMandateMoneyRequestDialogBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentUpiMandateMoneyRequestDialogBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentUpiMandateMoneyRequestDialogBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.fragment_upi_mandate_money_request_dialog, null, false, obj);
    }
}
