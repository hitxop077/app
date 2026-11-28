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
public abstract class CvvLessKnowMoreLayoutBinding extends VI3TfJlk {
    public final TextView cvvLessKnowMore;
    public final ImageView ivSecureIconCvv;
    public final TextView tvCvvLessPaymentTitle;
    public final TextView tvDoNotRequireCvv;

    public CvvLessKnowMoreLayoutBinding(Object obj, View view, int i10, TextView textView, ImageView imageView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.cvvLessKnowMore = textView;
        this.ivSecureIconCvv = imageView;
        this.tvCvvLessPaymentTitle = textView2;
        this.tvDoNotRequireCvv = textView3;
    }

    public static CvvLessKnowMoreLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static CvvLessKnowMoreLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static CvvLessKnowMoreLayoutBinding bind(View view, Object obj) {
        return (CvvLessKnowMoreLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.cvv_less_know_more_layout);
    }

    @Deprecated
    public static CvvLessKnowMoreLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (CvvLessKnowMoreLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.cvv_less_know_more_layout, viewGroup, z10, obj);
    }

    public static CvvLessKnowMoreLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static CvvLessKnowMoreLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (CvvLessKnowMoreLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.cvv_less_know_more_layout, null, false, obj);
    }
}
