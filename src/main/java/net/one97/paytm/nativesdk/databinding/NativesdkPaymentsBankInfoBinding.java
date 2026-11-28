package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.viewmodel.PaytmPaymentsBankViewModel;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class NativesdkPaymentsBankInfoBinding extends VI3TfJlk {
    public final CheckBox cbTermsAndCondition;
    public final ImageView ivPaytmInstrumentIcon;
    public final ChargesAndOfferDetailView llChangesAndOfferDetail;
    public final LinearLayout llFdConsent;
    public final LinearLayout llMictLines;
    public final LinearLayout llTermConditions;
    public final TextView lytFetchPaymentBankBalance;
    protected PaytmPaymentsBankViewModel mBankViewModel;
    protected View mView;
    public final RadioButton rbCardNumber;
    public final TextView tvConsentErrorMessage;
    public final TextView tvDisableErrorMessage;
    public final TextView tvLastUsedTag;
    public final TextView tvLimitExhaust;
    public final TextView tvPayback;
    public final TextView tvPostpaidLenderText;
    public final TextView tvPromotion;
    public final TextView tvTerms;
    public final TextView tvTnc;
    public final RoboTextView txtFdInfo;
    public final TextView txtPrimaryInfo;
    public final RoboTextView txtSecondaryInfo;

    public NativesdkPaymentsBankInfoBinding(Object obj, View view, int i10, CheckBox checkBox, ImageView imageView, ChargesAndOfferDetailView chargesAndOfferDetailView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView, RadioButton radioButton, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, RoboTextView roboTextView, TextView textView11, RoboTextView roboTextView2) {
        super(obj, view, i10);
        this.cbTermsAndCondition = checkBox;
        this.ivPaytmInstrumentIcon = imageView;
        this.llChangesAndOfferDetail = chargesAndOfferDetailView;
        this.llFdConsent = linearLayout;
        this.llMictLines = linearLayout2;
        this.llTermConditions = linearLayout3;
        this.lytFetchPaymentBankBalance = textView;
        this.rbCardNumber = radioButton;
        this.tvConsentErrorMessage = textView2;
        this.tvDisableErrorMessage = textView3;
        this.tvLastUsedTag = textView4;
        this.tvLimitExhaust = textView5;
        this.tvPayback = textView6;
        this.tvPostpaidLenderText = textView7;
        this.tvPromotion = textView8;
        this.tvTerms = textView9;
        this.tvTnc = textView10;
        this.txtFdInfo = roboTextView;
        this.txtPrimaryInfo = textView11;
        this.txtSecondaryInfo = roboTextView2;
    }

    public static NativesdkPaymentsBankInfoBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static NativesdkPaymentsBankInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public PaytmPaymentsBankViewModel getBankViewModel() {
        return this.mBankViewModel;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setBankViewModel(PaytmPaymentsBankViewModel paytmPaymentsBankViewModel);

    public abstract void setView(View view);

    @Deprecated
    public static NativesdkPaymentsBankInfoBinding bind(View view, Object obj) {
        return (NativesdkPaymentsBankInfoBinding) VI3TfJlk.bind(obj, view, R.layout.nativesdk_payments_bank_info);
    }

    @Deprecated
    public static NativesdkPaymentsBankInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (NativesdkPaymentsBankInfoBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.nativesdk_payments_bank_info, viewGroup, z10, obj);
    }

    public static NativesdkPaymentsBankInfoBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static NativesdkPaymentsBankInfoBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (NativesdkPaymentsBankInfoBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.nativesdk_payments_bank_info, null, false, obj);
    }
}
