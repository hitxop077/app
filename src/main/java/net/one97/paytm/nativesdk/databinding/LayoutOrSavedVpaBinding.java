package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.orflow.customviews.upibalanceview.UpiBalanceView;
import net.one97.paytm.nativesdk.orflow.transaction.savedvpa.BankOfferCommonPaymodeViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class LayoutOrSavedVpaBinding extends VI3TfJlk {
    public final ImageView icUpiCCLogo;
    public final ImageView ivBankLogo;
    public final ImageView ivUpiLogo;
    public final LinearLayout llLogoHolder;
    protected View mView;
    protected BankOfferCommonPaymodeViewModel mViewModel;
    public final TextView tvBankNameUpi;
    public final TextView tvSavedCardTitle;
    public final UpiBalanceView upiBalanceInfoView;

    public LayoutOrSavedVpaBinding(Object obj, View view, int i10, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, TextView textView, TextView textView2, UpiBalanceView upiBalanceView) {
        super(obj, view, i10);
        this.icUpiCCLogo = imageView;
        this.ivBankLogo = imageView2;
        this.ivUpiLogo = imageView3;
        this.llLogoHolder = linearLayout;
        this.tvBankNameUpi = textView;
        this.tvSavedCardTitle = textView2;
        this.upiBalanceInfoView = upiBalanceView;
    }

    public static LayoutOrSavedVpaBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutOrSavedVpaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public View getView() {
        return this.mView;
    }

    public BankOfferCommonPaymodeViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setView(View view);

    public abstract void setViewModel(BankOfferCommonPaymodeViewModel bankOfferCommonPaymodeViewModel);

    @Deprecated
    public static LayoutOrSavedVpaBinding bind(View view, Object obj) {
        return (LayoutOrSavedVpaBinding) VI3TfJlk.bind(obj, view, R.layout.layout_or_saved_vpa);
    }

    @Deprecated
    public static LayoutOrSavedVpaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutOrSavedVpaBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_or_saved_vpa, viewGroup, z10, obj);
    }

    public static LayoutOrSavedVpaBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutOrSavedVpaBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutOrSavedVpaBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_or_saved_vpa, null, false, obj);
    }
}
