package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.common.views.ShimmerFrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MtShimmerLayoutBinding extends androidx.databinding.VI3TfJlk {
    public final View boxOne;
    public final TextView boxThree;
    public final View boxTwo;
    public final ImageView dummyBack;
    public final View dummyBtnPay;
    public final ConstraintLayout dummyMessage;
    public final View dummyReceiverBankingName;
    public final View dummyReceiverImageView;
    public final View dummyReceiverName;
    public final View dummyReceiverSelectedBankLogo;
    public final View dummyReceiverSelectedBankName;
    public final ShimmerFrameLayout dummyShimmerAmount;
    public final ShimmerFrameLayout dummyShimmerReceiverLayout;
    public final ShimmerFrameLayout dummyShimmerSenderLayout;
    public final TextView dummyTvTo;
    protected net.one97.paytm.moneytransfer.eas.helper.Bv3FS mListener;
    public final ConstraintLayout shimmerReceiverContainer;

    public MtShimmerLayoutBinding(Object obj, View view, int i10, View view2, TextView textView, View view3, ImageView imageView, View view4, ConstraintLayout constraintLayout, View view5, View view6, View view7, View view8, View view9, ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2, ShimmerFrameLayout shimmerFrameLayout3, TextView textView2, ConstraintLayout constraintLayout2) {
        super(obj, view, i10);
        this.boxOne = view2;
        this.boxThree = textView;
        this.boxTwo = view3;
        this.dummyBack = imageView;
        this.dummyBtnPay = view4;
        this.dummyMessage = constraintLayout;
        this.dummyReceiverBankingName = view5;
        this.dummyReceiverImageView = view6;
        this.dummyReceiverName = view7;
        this.dummyReceiverSelectedBankLogo = view8;
        this.dummyReceiverSelectedBankName = view9;
        this.dummyShimmerAmount = shimmerFrameLayout;
        this.dummyShimmerReceiverLayout = shimmerFrameLayout2;
        this.dummyShimmerSenderLayout = shimmerFrameLayout3;
        this.dummyTvTo = textView2;
        this.shimmerReceiverContainer = constraintLayout2;
    }

    public static MtShimmerLayoutBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static MtShimmerLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public net.one97.paytm.moneytransfer.eas.helper.Bv3FS getListener() {
        return this.mListener;
    }

    public abstract void setListener(net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS);

    @Deprecated
    public static MtShimmerLayoutBinding bind(View view, Object obj) {
        return (MtShimmerLayoutBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.moneytransfer.AXWzg4r.mt_shimmer_layout);
    }

    @Deprecated
    public static MtShimmerLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (MtShimmerLayoutBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.mt_shimmer_layout, viewGroup, z10, obj);
    }

    public static MtShimmerLayoutBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static MtShimmerLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (MtShimmerLayoutBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.mt_shimmer_layout, null, false, obj);
    }
}
