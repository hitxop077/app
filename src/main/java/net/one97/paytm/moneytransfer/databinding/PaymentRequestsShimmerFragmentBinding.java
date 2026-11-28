package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import net.one97.paytm.common.views.ShimmerFrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class PaymentRequestsShimmerFragmentBinding extends androidx.databinding.VI3TfJlk {
    public final View dummyAmountNew;
    public final ImageView dummyBackNew;
    public final View dummyReceiverImageViewNew;
    public final View dummyReceiverNameNew;
    public final View dummyReceiverPayingNameNew;
    public final ShimmerFrameLayout shimmerNew;

    public PaymentRequestsShimmerFragmentBinding(Object obj, View view, int i10, View view2, ImageView imageView, View view3, View view4, View view5, ShimmerFrameLayout shimmerFrameLayout) {
        super(obj, view, i10);
        this.dummyAmountNew = view2;
        this.dummyBackNew = imageView;
        this.dummyReceiverImageViewNew = view3;
        this.dummyReceiverNameNew = view4;
        this.dummyReceiverPayingNameNew = view5;
        this.shimmerNew = shimmerFrameLayout;
    }

    public static PaymentRequestsShimmerFragmentBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PaymentRequestsShimmerFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PaymentRequestsShimmerFragmentBinding bind(View view, Object obj) {
        return (PaymentRequestsShimmerFragmentBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.moneytransfer.AXWzg4r.payment_requests_shimmer_fragment);
    }

    @Deprecated
    public static PaymentRequestsShimmerFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PaymentRequestsShimmerFragmentBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.payment_requests_shimmer_fragment, viewGroup, z10, obj);
    }

    public static PaymentRequestsShimmerFragmentBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PaymentRequestsShimmerFragmentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PaymentRequestsShimmerFragmentBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.payment_requests_shimmer_fragment, null, false, obj);
    }
}
