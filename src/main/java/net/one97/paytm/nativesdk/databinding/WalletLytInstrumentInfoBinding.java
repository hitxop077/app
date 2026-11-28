package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.instruments.wallet.viewmodel.WalletViewModel;
import net.one97.paytm.nativesdk.widget.BreakLineTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class WalletLytInstrumentInfoBinding extends VI3TfJlk {
    public final CheckBox cbWalletView;
    public final ConstraintLayout clWalletView;
    public final ImageView ivWalletIcon;
    public final ChargesAndOfferDetailView llChangesAndOfferDetail;
    protected View mView;
    protected WalletViewModel mWalletViewModel;
    public final RelativeLayout rlWalletError;
    public final TextView tvLimitExhaust;
    public final BreakLineTextView tvPrimaryInfo;
    public final TextView tvSecondaryInfo;
    public final TextView tvWalletError;

    public WalletLytInstrumentInfoBinding(Object obj, View view, int i10, CheckBox checkBox, ConstraintLayout constraintLayout, ImageView imageView, ChargesAndOfferDetailView chargesAndOfferDetailView, RelativeLayout relativeLayout, TextView textView, BreakLineTextView breakLineTextView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.cbWalletView = checkBox;
        this.clWalletView = constraintLayout;
        this.ivWalletIcon = imageView;
        this.llChangesAndOfferDetail = chargesAndOfferDetailView;
        this.rlWalletError = relativeLayout;
        this.tvLimitExhaust = textView;
        this.tvPrimaryInfo = breakLineTextView;
        this.tvSecondaryInfo = textView2;
        this.tvWalletError = textView3;
    }

    public static WalletLytInstrumentInfoBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static WalletLytInstrumentInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public View getView() {
        return this.mView;
    }

    public WalletViewModel getWalletViewModel() {
        return this.mWalletViewModel;
    }

    public abstract void setView(View view);

    public abstract void setWalletViewModel(WalletViewModel walletViewModel);

    @Deprecated
    public static WalletLytInstrumentInfoBinding bind(View view, Object obj) {
        return (WalletLytInstrumentInfoBinding) VI3TfJlk.bind(obj, view, R.layout.wallet_lyt_instrument_info);
    }

    @Deprecated
    public static WalletLytInstrumentInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (WalletLytInstrumentInfoBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.wallet_lyt_instrument_info, viewGroup, z10, obj);
    }

    public static WalletLytInstrumentInfoBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static WalletLytInstrumentInfoBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (WalletLytInstrumentInfoBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.wallet_lyt_instrument_info, null, false, obj);
    }
}
