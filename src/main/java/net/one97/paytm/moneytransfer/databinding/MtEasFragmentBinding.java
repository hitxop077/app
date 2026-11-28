package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.upi.databinding.O0DWnU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MtEasFragmentBinding extends androidx.databinding.VI3TfJlk {
    public final ImageView back;
    public final ImageView bankImage;
    public final Barrier bottomPaymentCardsBarrier;
    public final androidx.databinding.Gyx10a educationWidgetBannerContainer;
    public final androidx.databinding.Gyx10a fallbackRetryBanner;
    public final TextView initials;
    public final ImageView ivDisplayTick;
    public final ImageView ivVerifiedTick;
    public final O0DWnU logoContainer;
    protected net.one97.paytm.moneytransfer.eas.helper.Bv3FS mListener;
    public final PaymentAmountLayoutV2Binding paymentAmountContainer;
    public final PaymentInstrumentLayoutV2Binding paymentInstrumentContainer;
    public final androidx.databinding.Gyx10a preSelectionBottomSheet;
    public final androidx.databinding.Gyx10a promoOfferBanner;
    public final TextView receiverBankingName;
    public final AppCompatImageView receiverImageView;
    public final ConstraintLayout receiverInstrument;
    public final TextView receiverName;
    public final TextView receiverSelectedBankName;
    public final TextView receiverSubHeader;
    public final ConstraintLayout root;
    public final MtShimmerLayoutBinding shimmerMtV4Layout;
    public final ConstraintLayout topPaymentCardLayout;
    public final TextView tvTo;

    public MtEasFragmentBinding(Object obj, View view, int i10, ImageView imageView, ImageView imageView2, Barrier barrier, androidx.databinding.Gyx10a gyx10a, androidx.databinding.Gyx10a gyx10a2, TextView textView, ImageView imageView3, ImageView imageView4, O0DWnU o0DWnU, PaymentAmountLayoutV2Binding paymentAmountLayoutV2Binding, PaymentInstrumentLayoutV2Binding paymentInstrumentLayoutV2Binding, androidx.databinding.Gyx10a gyx10a3, androidx.databinding.Gyx10a gyx10a4, TextView textView2, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, TextView textView3, TextView textView4, TextView textView5, ConstraintLayout constraintLayout2, MtShimmerLayoutBinding mtShimmerLayoutBinding, ConstraintLayout constraintLayout3, TextView textView6) {
        super(obj, view, i10);
        this.back = imageView;
        this.bankImage = imageView2;
        this.bottomPaymentCardsBarrier = barrier;
        this.educationWidgetBannerContainer = gyx10a;
        this.fallbackRetryBanner = gyx10a2;
        this.initials = textView;
        this.ivDisplayTick = imageView3;
        this.ivVerifiedTick = imageView4;
        this.logoContainer = o0DWnU;
        this.paymentAmountContainer = paymentAmountLayoutV2Binding;
        this.paymentInstrumentContainer = paymentInstrumentLayoutV2Binding;
        this.preSelectionBottomSheet = gyx10a3;
        this.promoOfferBanner = gyx10a4;
        this.receiverBankingName = textView2;
        this.receiverImageView = appCompatImageView;
        this.receiverInstrument = constraintLayout;
        this.receiverName = textView3;
        this.receiverSelectedBankName = textView4;
        this.receiverSubHeader = textView5;
        this.root = constraintLayout2;
        this.shimmerMtV4Layout = mtShimmerLayoutBinding;
        this.topPaymentCardLayout = constraintLayout3;
        this.tvTo = textView6;
    }

    public static MtEasFragmentBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static MtEasFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public net.one97.paytm.moneytransfer.eas.helper.Bv3FS getListener() {
        return this.mListener;
    }

    public abstract void setListener(net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS);

    @Deprecated
    public static MtEasFragmentBinding bind(View view, Object obj) {
        return (MtEasFragmentBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.moneytransfer.AXWzg4r.mt_eas_fragment);
    }

    @Deprecated
    public static MtEasFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (MtEasFragmentBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.mt_eas_fragment, viewGroup, z10, obj);
    }

    public static MtEasFragmentBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static MtEasFragmentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (MtEasFragmentBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.mt_eas_fragment, null, false, obj);
    }
}
