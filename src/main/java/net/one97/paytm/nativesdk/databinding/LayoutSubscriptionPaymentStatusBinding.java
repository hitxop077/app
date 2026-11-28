package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.util.CircleImageView;
import net.one97.paytm.nativesdk.util.ShimmerFrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class LayoutSubscriptionPaymentStatusBinding extends VI3TfJlk {
    public final Barrier bPaymentStatusMessage;
    public final ImageView ivBackArrowAsps;
    public final CircleImageView ivMerchantLogoAsps;
    public final ImageView ivMotifAsps;
    public final ImageView ivNeedHelpAsps;
    public final ImageView ivPassbokAsps;
    public final ImageView ivPassbookForwardAsps;
    public final ImageView ivPaymentStatusAsps;
    public final ImageView ivPaytmLogoAsps;
    public final ImageView ivSealOfTrustAsps;
    public final ImageView ivShareIconAsps;
    public final RelativeLayout llSummaryHeader;
    public final ConstraintLayout parentView;
    public final RelativeLayout rlSeal;
    public final ConstraintLayout shareView;
    public final ShimmerFrameLayout shimmerView;
    public final TextView tvAmountPaidAsps;
    public final TextView tvDateTimeAsps;
    public final TextView tvNeedHelpTitleAsps;
    public final TextView tvNextPaymentDateAsps;
    public final TextView tvNextPaymentDueOnAsps;
    public final TextView tvOrderIdAsps;
    public final TextView tvPaidSuccessfullyToMerchantAsps;
    public final TextView tvPaymentStatusAsps;
    public final TextView tvPaytmTrustTextAsps;
    public final TextView tvStatusMessageAsps;
    public final TextView tvSubscriptionAmountAsps;
    public final TextView tvSubscriptionDetailsAsps;
    public final TextView tvSubscriptionFrequencyAsps;
    public final TextView tvViewPassbookTitleAsps;
    public final View vBalanceDividerAsps;
    public final View vDarkBlueAsps;
    public final View vLightBlueAsps;
    public final View vSeparatorMessageOrderId;
    public final View vSeparatorSubscriptionDetailPassbook;
    public final View vSubscriptionDetailsAsps;

    public LayoutSubscriptionPaymentStatusBinding(Object obj, View view, int i10, Barrier barrier, ImageView imageView, CircleImageView circleImageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, ImageView imageView8, ImageView imageView9, RelativeLayout relativeLayout, ConstraintLayout constraintLayout, RelativeLayout relativeLayout2, ConstraintLayout constraintLayout2, ShimmerFrameLayout shimmerFrameLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, View view2, View view3, View view4, View view5, View view6, View view7) {
        super(obj, view, i10);
        this.bPaymentStatusMessage = barrier;
        this.ivBackArrowAsps = imageView;
        this.ivMerchantLogoAsps = circleImageView;
        this.ivMotifAsps = imageView2;
        this.ivNeedHelpAsps = imageView3;
        this.ivPassbokAsps = imageView4;
        this.ivPassbookForwardAsps = imageView5;
        this.ivPaymentStatusAsps = imageView6;
        this.ivPaytmLogoAsps = imageView7;
        this.ivSealOfTrustAsps = imageView8;
        this.ivShareIconAsps = imageView9;
        this.llSummaryHeader = relativeLayout;
        this.parentView = constraintLayout;
        this.rlSeal = relativeLayout2;
        this.shareView = constraintLayout2;
        this.shimmerView = shimmerFrameLayout;
        this.tvAmountPaidAsps = textView;
        this.tvDateTimeAsps = textView2;
        this.tvNeedHelpTitleAsps = textView3;
        this.tvNextPaymentDateAsps = textView4;
        this.tvNextPaymentDueOnAsps = textView5;
        this.tvOrderIdAsps = textView6;
        this.tvPaidSuccessfullyToMerchantAsps = textView7;
        this.tvPaymentStatusAsps = textView8;
        this.tvPaytmTrustTextAsps = textView9;
        this.tvStatusMessageAsps = textView10;
        this.tvSubscriptionAmountAsps = textView11;
        this.tvSubscriptionDetailsAsps = textView12;
        this.tvSubscriptionFrequencyAsps = textView13;
        this.tvViewPassbookTitleAsps = textView14;
        this.vBalanceDividerAsps = view2;
        this.vDarkBlueAsps = view3;
        this.vLightBlueAsps = view4;
        this.vSeparatorMessageOrderId = view5;
        this.vSeparatorSubscriptionDetailPassbook = view6;
        this.vSubscriptionDetailsAsps = view7;
    }

    public static LayoutSubscriptionPaymentStatusBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutSubscriptionPaymentStatusBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutSubscriptionPaymentStatusBinding bind(View view, Object obj) {
        return (LayoutSubscriptionPaymentStatusBinding) VI3TfJlk.bind(obj, view, R.layout.layout_subscription_payment_status);
    }

    @Deprecated
    public static LayoutSubscriptionPaymentStatusBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutSubscriptionPaymentStatusBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_subscription_payment_status, viewGroup, z10, obj);
    }

    public static LayoutSubscriptionPaymentStatusBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutSubscriptionPaymentStatusBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutSubscriptionPaymentStatusBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_subscription_payment_status, null, false, obj);
    }
}
