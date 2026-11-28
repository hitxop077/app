package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.orflow.transaction.wallet.BankOfferPaytmWalletViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class LayoutBankOfferWalletBinding extends VI3TfJlk {
    public final RelativeLayout llInstrumentInfo;
    protected View mView;
    protected BankOfferPaytmWalletViewModel mWalletViewModel;
    public final RadioButton rbCardNumber;
    public final TextView tvSecondaryInfo;
    public final TextView txtPrimaryInfo;
    public final TextView txtamount;

    public LayoutBankOfferWalletBinding(Object obj, View view, int i10, RelativeLayout relativeLayout, RadioButton radioButton, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.llInstrumentInfo = relativeLayout;
        this.rbCardNumber = radioButton;
        this.tvSecondaryInfo = textView;
        this.txtPrimaryInfo = textView2;
        this.txtamount = textView3;
    }

    public static LayoutBankOfferWalletBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutBankOfferWalletBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public View getView() {
        return this.mView;
    }

    public BankOfferPaytmWalletViewModel getWalletViewModel() {
        return this.mWalletViewModel;
    }

    public abstract void setView(View view);

    public abstract void setWalletViewModel(BankOfferPaytmWalletViewModel bankOfferPaytmWalletViewModel);

    @Deprecated
    public static LayoutBankOfferWalletBinding bind(View view, Object obj) {
        return (LayoutBankOfferWalletBinding) VI3TfJlk.bind(obj, view, R.layout.layout_bank_offer_wallet);
    }

    @Deprecated
    public static LayoutBankOfferWalletBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutBankOfferWalletBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_bank_offer_wallet, viewGroup, z10, obj);
    }

    public static LayoutBankOfferWalletBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutBankOfferWalletBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutBankOfferWalletBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_bank_offer_wallet, null, false, obj);
    }
}
