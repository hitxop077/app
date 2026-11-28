package net.one97.paytm.upiplugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.design.v3.components.PaytmButtonV3;
import p363lp.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class DialogDuringCallPaymentWarningBinding extends VI3TfJlk {
    public final ImageView appIcon;
    public final LinearLayout appInfo;
    public final TextView appName;
    public final TextView bvAuthorisePay;
    public final PaytmButtonV3 bvSecondary;
    public final ConstraintLayout clInfo;
    public final ImageView ivWarning;
    public final TextView tvDescription;
    public final TextView tvNote;
    public final TextView tvTitle;

    public DialogDuringCallPaymentWarningBinding(Object obj, View view, int i10, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2, PaytmButtonV3 paytmButtonV3, ConstraintLayout constraintLayout, ImageView imageView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i10);
        this.appIcon = imageView;
        this.appInfo = linearLayout;
        this.appName = textView;
        this.bvAuthorisePay = textView2;
        this.bvSecondary = paytmButtonV3;
        this.clInfo = constraintLayout;
        this.ivWarning = imageView2;
        this.tvDescription = textView3;
        this.tvNote = textView4;
        this.tvTitle = textView5;
    }

    public static DialogDuringCallPaymentWarningBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static DialogDuringCallPaymentWarningBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static DialogDuringCallPaymentWarningBinding bind(View view, Object obj) {
        return (DialogDuringCallPaymentWarningBinding) VI3TfJlk.bind(obj, view, XbU7b.dialog_during_call_payment_warning);
    }

    @Deprecated
    public static DialogDuringCallPaymentWarningBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (DialogDuringCallPaymentWarningBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.dialog_during_call_payment_warning, viewGroup, z10, obj);
    }

    public static DialogDuringCallPaymentWarningBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static DialogDuringCallPaymentWarningBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (DialogDuringCallPaymentWarningBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.dialog_during_call_payment_warning, null, false, obj);
    }
}
