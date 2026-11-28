package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.instruments.paytmIntent.viewmodel.PaytmIntentViewModel;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class PaytmIntentLayoutBinding extends VI3TfJlk {
    public final ImageView ivPaytmIntentIcon;
    public final ImageView ivUpiIcon;
    public final ChargesAndOfferDetailView llChargesAndOfferDetailPaytmUpi;
    public final LinearLayout llTopLayout;
    protected View mView;
    protected PaytmIntentViewModel mViewModel;
    public final ConstraintLayout paytmIntentLayout;
    public final RadioButton rbCheck;
    public final TextView tvError;
    public final RoboTextView txtPrimaryInfo;

    public PaytmIntentLayoutBinding(Object obj, View view, int i10, ImageView imageView, ImageView imageView2, ChargesAndOfferDetailView chargesAndOfferDetailView, LinearLayout linearLayout, ConstraintLayout constraintLayout, RadioButton radioButton, TextView textView, RoboTextView roboTextView) {
        super(obj, view, i10);
        this.ivPaytmIntentIcon = imageView;
        this.ivUpiIcon = imageView2;
        this.llChargesAndOfferDetailPaytmUpi = chargesAndOfferDetailView;
        this.llTopLayout = linearLayout;
        this.paytmIntentLayout = constraintLayout;
        this.rbCheck = radioButton;
        this.tvError = textView;
        this.txtPrimaryInfo = roboTextView;
    }

    public static PaytmIntentLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PaytmIntentLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public View getView() {
        return this.mView;
    }

    public PaytmIntentViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setView(View view);

    public abstract void setViewModel(PaytmIntentViewModel paytmIntentViewModel);

    @Deprecated
    public static PaytmIntentLayoutBinding bind(View view, Object obj) {
        return (PaytmIntentLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.paytm_intent_layout);
    }

    @Deprecated
    public static PaytmIntentLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PaytmIntentLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.paytm_intent_layout, viewGroup, z10, obj);
    }

    public static PaytmIntentLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PaytmIntentLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PaytmIntentLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.paytm_intent_layout, null, false, obj);
    }
}
