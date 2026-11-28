package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class PaymentInstrumentLayoutV2Binding extends androidx.databinding.VI3TfJlk {
    public final View addBankBottomEmptySpace;
    public final ImageView arrowIv;
    public final Barrier barrierArrowBottom;
    public final Barrier barrierArrowTop;
    public final Barrier barrierPayButtonTop;
    public final Barrier barrierTnc;
    public final CheckBox cbDebConsent;
    public final CheckBox cbInternationalConsent;
    public final FrameLayout checkBalanceContainer;
    public final LottieAnimationView checkBalanceLoader;
    public final TextView checkBalanceTv;
    public final View clickWall;
    public final Group clickableGroup;
    public final Group groupAddNewBank;
    public final Group groupFromInstrument;
    public final ImageView ivAddBank;
    protected net.one97.paytm.moneytransfer.eas.helper.Bv3FS mListener;
    public final ConstraintLayout offerLayout;
    public final TextView offerTv;
    public final View paddedView;
    public final TextView pay;
    public final FrameLayout payButtonContainer;
    public final TextView payFrom;
    public final ConstraintLayout paymentInstrument;
    public final TextView proceed;
    public final ConstraintLayout proceedButtonContainer;
    public final FrameLayout proceedButtonFrame;
    public final LottieAnimationView progress;
    public final ImageView senderBankLogo;
    public final TextView senderBankName;
    public final TextView subHeadingTv;
    public final RelativeLayout subheaderCheckBalanceContainer;
    public final TextView tvAddBankMessage;
    public final TextView tvAddBankTitle;
    public final TextView tvInternationalTnc;
    public final TextView tvOffer;
    public final LottieAnimationView upiLiteAnimation;

    public PaymentInstrumentLayoutV2Binding(Object obj, View view, int i10, View view2, ImageView imageView, Barrier barrier, Barrier barrier2, Barrier barrier3, Barrier barrier4, CheckBox checkBox, CheckBox checkBox2, FrameLayout frameLayout, LottieAnimationView lottieAnimationView, TextView textView, View view3, Group group, Group group2, Group group3, ImageView imageView2, ConstraintLayout constraintLayout, TextView textView2, View view4, TextView textView3, FrameLayout frameLayout2, TextView textView4, ConstraintLayout constraintLayout2, TextView textView5, ConstraintLayout constraintLayout3, FrameLayout frameLayout3, LottieAnimationView lottieAnimationView2, ImageView imageView3, TextView textView6, TextView textView7, RelativeLayout relativeLayout, TextView textView8, TextView textView9, TextView textView10, TextView textView11, LottieAnimationView lottieAnimationView3) {
        super(obj, view, i10);
        this.addBankBottomEmptySpace = view2;
        this.arrowIv = imageView;
        this.barrierArrowBottom = barrier;
        this.barrierArrowTop = barrier2;
        this.barrierPayButtonTop = barrier3;
        this.barrierTnc = barrier4;
        this.cbDebConsent = checkBox;
        this.cbInternationalConsent = checkBox2;
        this.checkBalanceContainer = frameLayout;
        this.checkBalanceLoader = lottieAnimationView;
        this.checkBalanceTv = textView;
        this.clickWall = view3;
        this.clickableGroup = group;
        this.groupAddNewBank = group2;
        this.groupFromInstrument = group3;
        this.ivAddBank = imageView2;
        this.offerLayout = constraintLayout;
        this.offerTv = textView2;
        this.paddedView = view4;
        this.pay = textView3;
        this.payButtonContainer = frameLayout2;
        this.payFrom = textView4;
        this.paymentInstrument = constraintLayout2;
        this.proceed = textView5;
        this.proceedButtonContainer = constraintLayout3;
        this.proceedButtonFrame = frameLayout3;
        this.progress = lottieAnimationView2;
        this.senderBankLogo = imageView3;
        this.senderBankName = textView6;
        this.subHeadingTv = textView7;
        this.subheaderCheckBalanceContainer = relativeLayout;
        this.tvAddBankMessage = textView8;
        this.tvAddBankTitle = textView9;
        this.tvInternationalTnc = textView10;
        this.tvOffer = textView11;
        this.upiLiteAnimation = lottieAnimationView3;
    }

    public static PaymentInstrumentLayoutV2Binding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PaymentInstrumentLayoutV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public net.one97.paytm.moneytransfer.eas.helper.Bv3FS getListener() {
        return this.mListener;
    }

    public abstract void setListener(net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS);

    @Deprecated
    public static PaymentInstrumentLayoutV2Binding bind(View view, Object obj) {
        return (PaymentInstrumentLayoutV2Binding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.moneytransfer.AXWzg4r.payment_instrument_layout_v2);
    }

    @Deprecated
    public static PaymentInstrumentLayoutV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PaymentInstrumentLayoutV2Binding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.payment_instrument_layout_v2, viewGroup, z10, obj);
    }

    public static PaymentInstrumentLayoutV2Binding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PaymentInstrumentLayoutV2Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PaymentInstrumentLayoutV2Binding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.payment_instrument_layout_v2, null, false, obj);
    }
}
