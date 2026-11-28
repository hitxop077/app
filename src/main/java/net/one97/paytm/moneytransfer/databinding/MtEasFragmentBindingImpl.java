package net.one97.paytm.moneytransfer.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.RkdvoZ;
import net.one97.paytm.upi.databinding.O0DWnU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MtEasFragmentBindingImpl extends MtEasFragmentBinding implements p655vf.MY3jR.InterfaceC2296MY3jR {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback1;
    private final View.OnClickListener mCallback2;
    private final View.OnClickListener mCallback3;
    private long mDirtyFlags;
    private final FrameLayout mboundView0;

    static {
        androidx.databinding.VI3TfJlk.HicDZW hicDZW = new androidx.databinding.VI3TfJlk.HicDZW(24);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(0, new String[]{"mt_shimmer_layout"}, new int[]{8}, new int[]{net.one97.paytm.moneytransfer.AXWzg4r.mt_shimmer_layout});
        hicDZW.eszJ2B0a(1, new String[]{"payment_amount_layout_v2", "payment_instrument_layout_v2"}, new int[]{6, 7}, new int[]{net.one97.paytm.moneytransfer.AXWzg4r.payment_amount_layout_v2, net.one97.paytm.moneytransfer.AXWzg4r.payment_instrument_layout_v2});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.logo_container, 5);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.topPaymentCardLayout, 9);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.receiver_imageView, 10);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.initials, 11);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.receiver_name, 12);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.receiver_banking_name, 13);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.receiverInstrument, 14);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.tv_to, 15);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.bankImage, 16);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.receiver_selected_bank_name, 17);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.receiver_sub_header, 18);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.bottom_payment_cards_barrier, 19);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.promoOfferBanner, 20);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.educationWidgetBannerContainer, 21);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.preSelectionBottomSheet, 22);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.fallbackRetryBanner, 23);
    }

    public MtEasFragmentBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 24, sIncludes, sViewsWithIds));
    }

    private boolean onChangePaymentAmountContainer(PaymentAmountLayoutV2Binding paymentAmountLayoutV2Binding, int i10) {
        if (i10 != net.one97.paytm.moneytransfer.MY3jR.aXYSYCVY) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangePaymentInstrumentContainer(PaymentInstrumentLayoutV2Binding paymentInstrumentLayoutV2Binding, int i10) {
        if (i10 != net.one97.paytm.moneytransfer.MY3jR.aXYSYCVY) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeShimmerMtV4Layout(MtShimmerLayoutBinding mtShimmerLayoutBinding, int i10) {
        if (i10 != net.one97.paytm.moneytransfer.MY3jR.aXYSYCVY) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // p655vf.MY3jR.InterfaceC2296MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS;
        if (i10 == 1) {
            net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS2 = this.mListener;
            if (bv3FS2 != null) {
                bv3FS2.fUgw8K();
                return;
            }
            return;
        }
        if (i10 != 2) {
            if (i10 == 3 && (bv3FS = this.mListener) != null) {
                bv3FS.j22Ow9vN(true);
                return;
            }
            return;
        }
        net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS3 = this.mListener;
        if (bv3FS3 != null) {
            bv3FS3.j22Ow9vN(false);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS = this.mListener;
        long j11 = 24 & j10;
        if ((j10 & 16) != 0) {
            this.back.setOnClickListener(this.mCallback1);
            this.ivDisplayTick.setOnClickListener(this.mCallback2);
            this.ivVerifiedTick.setOnClickListener(this.mCallback3);
        }
        if (j11 != 0) {
            this.paymentAmountContainer.setListener(bv3FS);
            this.paymentInstrumentContainer.setListener(bv3FS);
        }
        androidx.databinding.VI3TfJlk.executeBindingsOn(this.paymentAmountContainer);
        androidx.databinding.VI3TfJlk.executeBindingsOn(this.paymentInstrumentContainer);
        androidx.databinding.VI3TfJlk.executeBindingsOn(this.shimmerMtV4Layout);
        if (this.educationWidgetBannerContainer.dUI84() != null) {
            androidx.databinding.VI3TfJlk.executeBindingsOn(this.educationWidgetBannerContainer.dUI84());
        }
        if (this.fallbackRetryBanner.dUI84() != null) {
            androidx.databinding.VI3TfJlk.executeBindingsOn(this.fallbackRetryBanner.dUI84());
        }
        if (this.preSelectionBottomSheet.dUI84() != null) {
            androidx.databinding.VI3TfJlk.executeBindingsOn(this.preSelectionBottomSheet.dUI84());
        }
        if (this.promoOfferBanner.dUI84() != null) {
            androidx.databinding.VI3TfJlk.executeBindingsOn(this.promoOfferBanner.dUI84());
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.paymentAmountContainer.hasPendingBindings() || this.paymentInstrumentContainer.hasPendingBindings() || this.shimmerMtV4Layout.hasPendingBindings();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 16L;
        }
        this.paymentAmountContainer.invalidateAll();
        this.paymentInstrumentContainer.invalidateAll();
        this.shimmerMtV4Layout.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeShimmerMtV4Layout((MtShimmerLayoutBinding) obj, i11);
        }
        if (i10 == 1) {
            return onChangePaymentAmountContainer((PaymentAmountLayoutV2Binding) obj, i11);
        }
        if (i10 != 2) {
            return false;
        }
        return onChangePaymentInstrumentContainer((PaymentInstrumentLayoutV2Binding) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.paymentAmountContainer.setLifecycleOwner(rkdvoZ);
        this.paymentInstrumentContainer.setLifecycleOwner(rkdvoZ);
        this.shimmerMtV4Layout.setLifecycleOwner(rkdvoZ);
    }

    @Override // net.one97.paytm.moneytransfer.databinding.MtEasFragmentBinding
    public void setListener(net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS) {
        this.mListener = bv3FS;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(net.one97.paytm.moneytransfer.MY3jR.ivfTYNl);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (net.one97.paytm.moneytransfer.MY3jR.ivfTYNl != i10) {
            return false;
        }
        setListener((net.one97.paytm.moneytransfer.eas.helper.Bv3FS) obj);
        return true;
    }

    private MtEasFragmentBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        ImageView imageView = (ImageView) objArr[2];
        ImageView imageView2 = (ImageView) objArr[16];
        Barrier barrier = (Barrier) objArr[19];
        androidx.databinding.Gyx10a gyx10a = new androidx.databinding.Gyx10a((ViewStub) objArr[21]);
        androidx.databinding.Gyx10a gyx10a2 = new androidx.databinding.Gyx10a((ViewStub) objArr[23]);
        TextView textView = (TextView) objArr[11];
        ImageView imageView3 = (ImageView) objArr[3];
        ImageView imageView4 = (ImageView) objArr[4];
        Object obj = objArr[5];
        super(xbU7b, view, 3, imageView, imageView2, barrier, gyx10a, gyx10a2, textView, imageView3, imageView4, obj != null ? O0DWnU.eszJ2B0a((View) obj) : null, (PaymentAmountLayoutV2Binding) objArr[6], (PaymentInstrumentLayoutV2Binding) objArr[7], new androidx.databinding.Gyx10a((ViewStub) objArr[22]), new androidx.databinding.Gyx10a((ViewStub) objArr[20]), (TextView) objArr[13], (AppCompatImageView) objArr[10], (ConstraintLayout) objArr[14], (TextView) objArr[12], (TextView) objArr[17], (TextView) objArr[18], (ConstraintLayout) objArr[1], (MtShimmerLayoutBinding) objArr[8], (ConstraintLayout) objArr[9], (TextView) objArr[15]);
        this.mDirtyFlags = -1L;
        this.back.setTag(null);
        this.educationWidgetBannerContainer.qLLw0g(this);
        this.fallbackRetryBanner.qLLw0g(this);
        this.ivDisplayTick.setTag(null);
        this.ivVerifiedTick.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.mboundView0 = frameLayout;
        frameLayout.setTag(null);
        setContainedBinding(this.paymentAmountContainer);
        setContainedBinding(this.paymentInstrumentContainer);
        this.preSelectionBottomSheet.qLLw0g(this);
        this.promoOfferBanner.qLLw0g(this);
        this.root.setTag(null);
        setContainedBinding(this.shimmerMtV4Layout);
        setRootTag(view);
        this.mCallback2 = new p655vf.MY3jR(this, 2);
        this.mCallback3 = new p655vf.MY3jR(this, 3);
        this.mCallback1 = new p655vf.MY3jR(this, 1);
        invalidateAll();
    }
}
