package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.instruments.aoa_wallet.viewmodel.AOAWalletViewModel;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AoaWalletLayoutBinding extends VI3TfJlk {
    public final RelativeLayout btnProceed;
    public final RelativeLayout cardTextLayout;
    public final ImageView ivRightArrow;
    protected AOAWalletViewModel mAoaWalletViewModel;
    protected View mView;
    public final TextView paysecurely;
    public final RadioButton radioButton;
    public final RelativeLayout topLayout;
    public final TextView tvBankOfferError;
    public final RoboTextView tvCod;
    public final TextView txtamount;

    public AoaWalletLayoutBinding(Object obj, View view, int i10, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, ImageView imageView, TextView textView, RadioButton radioButton, RelativeLayout relativeLayout3, TextView textView2, RoboTextView roboTextView, TextView textView3) {
        super(obj, view, i10);
        this.btnProceed = relativeLayout;
        this.cardTextLayout = relativeLayout2;
        this.ivRightArrow = imageView;
        this.paysecurely = textView;
        this.radioButton = radioButton;
        this.topLayout = relativeLayout3;
        this.tvBankOfferError = textView2;
        this.tvCod = roboTextView;
        this.txtamount = textView3;
    }

    public static AoaWalletLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static AoaWalletLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public AOAWalletViewModel getAoaWalletViewModel() {
        return this.mAoaWalletViewModel;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setAoaWalletViewModel(AOAWalletViewModel aOAWalletViewModel);

    public abstract void setView(View view);

    @Deprecated
    public static AoaWalletLayoutBinding bind(View view, Object obj) {
        return (AoaWalletLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.aoa_wallet_layout);
    }

    @Deprecated
    public static AoaWalletLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AoaWalletLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.aoa_wallet_layout, viewGroup, z10, obj);
    }

    public static AoaWalletLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static AoaWalletLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (AoaWalletLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.aoa_wallet_layout, null, false, obj);
    }
}
