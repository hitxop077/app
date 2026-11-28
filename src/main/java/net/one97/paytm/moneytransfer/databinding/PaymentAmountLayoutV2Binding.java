package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import net.one97.paytm.upi.common.util.UpiCommentsEditText;
import net.one97.paytm.upi.transaction.common.CustomAmountTextInputEditText;
import net.one97.paytm.upi.transaction.common.SmoothTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class PaymentAmountLayoutV2Binding extends androidx.databinding.VI3TfJlk {
    public final ConstraintLayout amountContainer;
    public final TextView amountErrorTv;
    public final CustomAmountTextInputEditText amountEt;
    public final View amountEtHitbox;
    public final NestedScrollView amountScrollview;
    public final Barrier barrierErrorTv;
    public final LayoutCurrencyConversionBinding conversionDetails;
    public final View emptyView;
    public final View emptyViewInternational;
    public final FrameLayout expireContainer;
    public final Group groupInternationalEt;
    public final Group groupNationalEt;
    public final ImageView icSecurityArrow;
    public final CustomAmountTextInputEditText internationalAmountEt;
    public final View internationalAmountEtHitbox;
    public final TextView internationalConversionTv;
    public final TextView internationalCurrencyTv;
    public final TextView internationalToInrTv;
    protected net.one97.paytm.moneytransfer.eas.helper.Bv3FS mListener;
    public final View messageBottomSpace;
    public final UpiCommentsEditText messageEdittext;
    public final SmoothTextView messagePayeeTitle;
    public final TextView rupeePrefixTv;
    public final TextView securityBlockRequest;
    public final TextView securityInfoHeader;
    public final TextView securityInfoMsg;
    public final View securityView;
    public final TextView tvExpire;

    public PaymentAmountLayoutV2Binding(Object obj, View view, int i10, ConstraintLayout constraintLayout, TextView textView, CustomAmountTextInputEditText customAmountTextInputEditText, View view2, NestedScrollView nestedScrollView, Barrier barrier, LayoutCurrencyConversionBinding layoutCurrencyConversionBinding, View view3, View view4, FrameLayout frameLayout, Group group, Group group2, ImageView imageView, CustomAmountTextInputEditText customAmountTextInputEditText2, View view5, TextView textView2, TextView textView3, TextView textView4, View view6, UpiCommentsEditText upiCommentsEditText, SmoothTextView smoothTextView, TextView textView5, TextView textView6, TextView textView7, TextView textView8, View view7, TextView textView9) {
        super(obj, view, i10);
        this.amountContainer = constraintLayout;
        this.amountErrorTv = textView;
        this.amountEt = customAmountTextInputEditText;
        this.amountEtHitbox = view2;
        this.amountScrollview = nestedScrollView;
        this.barrierErrorTv = barrier;
        this.conversionDetails = layoutCurrencyConversionBinding;
        this.emptyView = view3;
        this.emptyViewInternational = view4;
        this.expireContainer = frameLayout;
        this.groupInternationalEt = group;
        this.groupNationalEt = group2;
        this.icSecurityArrow = imageView;
        this.internationalAmountEt = customAmountTextInputEditText2;
        this.internationalAmountEtHitbox = view5;
        this.internationalConversionTv = textView2;
        this.internationalCurrencyTv = textView3;
        this.internationalToInrTv = textView4;
        this.messageBottomSpace = view6;
        this.messageEdittext = upiCommentsEditText;
        this.messagePayeeTitle = smoothTextView;
        this.rupeePrefixTv = textView5;
        this.securityBlockRequest = textView6;
        this.securityInfoHeader = textView7;
        this.securityInfoMsg = textView8;
        this.securityView = view7;
        this.tvExpire = textView9;
    }

    public static PaymentAmountLayoutV2Binding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PaymentAmountLayoutV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public net.one97.paytm.moneytransfer.eas.helper.Bv3FS getListener() {
        return this.mListener;
    }

    public abstract void setListener(net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS);

    @Deprecated
    public static PaymentAmountLayoutV2Binding bind(View view, Object obj) {
        return (PaymentAmountLayoutV2Binding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.moneytransfer.AXWzg4r.payment_amount_layout_v2);
    }

    @Deprecated
    public static PaymentAmountLayoutV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PaymentAmountLayoutV2Binding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.payment_amount_layout_v2, viewGroup, z10, obj);
    }

    public static PaymentAmountLayoutV2Binding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PaymentAmountLayoutV2Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PaymentAmountLayoutV2Binding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.payment_amount_layout_v2, null, false, obj);
    }
}
