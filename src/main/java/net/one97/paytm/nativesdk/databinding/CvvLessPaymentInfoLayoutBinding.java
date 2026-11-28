package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class CvvLessPaymentInfoLayoutBinding extends VI3TfJlk {
    public final ImageView ivCvvFasterCheckoutIcon;
    public final ImageView ivCvvLessCross;
    public final ImageView ivCvvLessLadyIcon;
    public final ImageView ivCvvLessThumbsUpIcon;
    public final ImageView ivCvvLessThumbsUpIcon2;
    public final TextView tvAlwaysSecure;
    public final TextView tvComplaintText;
    public final TextView tvCompletePaymentWithOtp;
    public final TextView tvCvvIsNotStored;
    public final TextView tvCvvLessPayment;
    public final TextView tvCvvNotRequiredText;
    public final TextView tvPayFaster;

    public CvvLessPaymentInfoLayoutBinding(Object obj, View view, int i10, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        super(obj, view, i10);
        this.ivCvvFasterCheckoutIcon = imageView;
        this.ivCvvLessCross = imageView2;
        this.ivCvvLessLadyIcon = imageView3;
        this.ivCvvLessThumbsUpIcon = imageView4;
        this.ivCvvLessThumbsUpIcon2 = imageView5;
        this.tvAlwaysSecure = textView;
        this.tvComplaintText = textView2;
        this.tvCompletePaymentWithOtp = textView3;
        this.tvCvvIsNotStored = textView4;
        this.tvCvvLessPayment = textView5;
        this.tvCvvNotRequiredText = textView6;
        this.tvPayFaster = textView7;
    }

    public static CvvLessPaymentInfoLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static CvvLessPaymentInfoLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static CvvLessPaymentInfoLayoutBinding bind(View view, Object obj) {
        return (CvvLessPaymentInfoLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.cvv_less_payment_info_layout);
    }

    @Deprecated
    public static CvvLessPaymentInfoLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (CvvLessPaymentInfoLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.cvv_less_payment_info_layout, viewGroup, z10, obj);
    }

    public static CvvLessPaymentInfoLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static CvvLessPaymentInfoLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (CvvLessPaymentInfoLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.cvv_less_payment_info_layout, null, false, obj);
    }
}
