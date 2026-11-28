package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.orflow.transaction.upiwallet.BankOfferPaytmUpiWalletViewModel;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class LayoutBankOfferUpiWalletBinding extends VI3TfJlk {
    public final ImageView ivUpiInstrumentIcon;
    protected View mView;
    protected BankOfferPaytmUpiWalletViewModel mViewModel;
    public final TextView tvBalance;
    public final RoboTextView tvBankInfo;
    public final TextView tvPrimaryInfo;

    public LayoutBankOfferUpiWalletBinding(Object obj, View view, int i10, ImageView imageView, TextView textView, RoboTextView roboTextView, TextView textView2) {
        super(obj, view, i10);
        this.ivUpiInstrumentIcon = imageView;
        this.tvBalance = textView;
        this.tvBankInfo = roboTextView;
        this.tvPrimaryInfo = textView2;
    }

    public static LayoutBankOfferUpiWalletBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutBankOfferUpiWalletBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public View getView() {
        return this.mView;
    }

    public BankOfferPaytmUpiWalletViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setView(View view);

    public abstract void setViewModel(BankOfferPaytmUpiWalletViewModel bankOfferPaytmUpiWalletViewModel);

    @Deprecated
    public static LayoutBankOfferUpiWalletBinding bind(View view, Object obj) {
        return (LayoutBankOfferUpiWalletBinding) VI3TfJlk.bind(obj, view, R.layout.layout_bank_offer_upi_wallet);
    }

    @Deprecated
    public static LayoutBankOfferUpiWalletBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutBankOfferUpiWalletBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_bank_offer_upi_wallet, viewGroup, z10, obj);
    }

    public static LayoutBankOfferUpiWalletBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutBankOfferUpiWalletBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutBankOfferUpiWalletBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_bank_offer_upi_wallet, null, false, obj);
    }
}
