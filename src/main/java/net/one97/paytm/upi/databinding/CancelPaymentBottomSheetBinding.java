package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class CancelPaymentBottomSheetBinding extends androidx.databinding.VI3TfJlk {
    public final TextView cancel;
    public final ConstraintLayout cancelPaymentBottomSheetNew;
    public final TextView dntCancel;
    public final TextView heading;
    protected Ao.MY3jR mListener;
    public final TextView pay;
    public final FrameLayout payContainer;
    public final TextView subHeading;
    public final View underline;
    public final TextView view;

    public CancelPaymentBottomSheetBinding(Object obj, View view, int i10, TextView textView, ConstraintLayout constraintLayout, TextView textView2, TextView textView3, TextView textView4, FrameLayout frameLayout, TextView textView5, View view2, TextView textView6) {
        super(obj, view, i10);
        this.cancel = textView;
        this.cancelPaymentBottomSheetNew = constraintLayout;
        this.dntCancel = textView2;
        this.heading = textView3;
        this.pay = textView4;
        this.payContainer = frameLayout;
        this.subHeading = textView5;
        this.underline = view2;
        this.view = textView6;
    }

    public static CancelPaymentBottomSheetBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static CancelPaymentBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Ao.MY3jR getListener() {
        return this.mListener;
    }

    public abstract void setListener(Ao.MY3jR mY3jR);

    @Deprecated
    public static CancelPaymentBottomSheetBinding bind(View view, Object obj) {
        return (CancelPaymentBottomSheetBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.cancel_payment_bottom_sheet);
    }

    @Deprecated
    public static CancelPaymentBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (CancelPaymentBottomSheetBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.cancel_payment_bottom_sheet, viewGroup, z10, obj);
    }

    public static CancelPaymentBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static CancelPaymentBottomSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (CancelPaymentBottomSheetBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.cancel_payment_bottom_sheet, null, false, obj);
    }
}
