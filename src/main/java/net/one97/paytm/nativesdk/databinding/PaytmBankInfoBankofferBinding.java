package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.orflow.transaction.ppb.BankOfferPaytmBankViewModel;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class PaytmBankInfoBankofferBinding extends VI3TfJlk {
    public final ImageView ivPaytmInstrumentIcon;
    public final LinearLayout llMictLines;
    public final RoboTextView lytFetchPaymentBankBalance;
    protected BankOfferPaytmBankViewModel mBankViewModel;
    protected View mView;
    public final RadioButton rbCardNumber;
    public final TextView tvPayback;
    public final RoboTextView txtFdInfo;
    public final TextView txtPrimaryInfo;
    public final RoboTextView txtSecondaryInfo;

    public PaytmBankInfoBankofferBinding(Object obj, View view, int i10, ImageView imageView, LinearLayout linearLayout, RoboTextView roboTextView, RadioButton radioButton, TextView textView, RoboTextView roboTextView2, TextView textView2, RoboTextView roboTextView3) {
        super(obj, view, i10);
        this.ivPaytmInstrumentIcon = imageView;
        this.llMictLines = linearLayout;
        this.lytFetchPaymentBankBalance = roboTextView;
        this.rbCardNumber = radioButton;
        this.tvPayback = textView;
        this.txtFdInfo = roboTextView2;
        this.txtPrimaryInfo = textView2;
        this.txtSecondaryInfo = roboTextView3;
    }

    public static PaytmBankInfoBankofferBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PaytmBankInfoBankofferBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public BankOfferPaytmBankViewModel getBankViewModel() {
        return this.mBankViewModel;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setBankViewModel(BankOfferPaytmBankViewModel bankOfferPaytmBankViewModel);

    public abstract void setView(View view);

    @Deprecated
    public static PaytmBankInfoBankofferBinding bind(View view, Object obj) {
        return (PaytmBankInfoBankofferBinding) VI3TfJlk.bind(obj, view, R.layout.paytm_bank_info_bankoffer);
    }

    @Deprecated
    public static PaytmBankInfoBankofferBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PaytmBankInfoBankofferBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.paytm_bank_info_bankoffer, viewGroup, z10, obj);
    }

    public static PaytmBankInfoBankofferBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PaytmBankInfoBankofferBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PaytmBankInfoBankofferBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.paytm_bank_info_bankoffer, null, false, obj);
    }
}
