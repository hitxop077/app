package net.one97.paytm.moneytransfer.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.common.views.ShimmerFrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MtShimmerLayoutBindingImpl extends MtShimmerLayoutBinding implements p655vf.MY3jR.InterfaceC2296MY3jR {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback11;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.dummy_shimmer_receiver_layout, 2);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.shimmerReceiverContainer, 3);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.dummy_receiver_imageView, 4);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.dummy_receiver_name, 5);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.dummy_receiver_banking_name, 6);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.dummy_tv_to, 7);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.dummy_receiver_selected_bank_name, 8);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.dummy_receiver_selected_bank_logo, 9);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.dummy_shimmer_amount, 10);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.box_one, 11);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.box_two, 12);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.dummy_message, 13);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.box_three, 14);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.dummy_shimmer_sender_layout, 15);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.dummy_btn_pay, 16);
    }

    public MtShimmerLayoutBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 17, sIncludes, sViewsWithIds));
    }

    @Override // p655vf.MY3jR.InterfaceC2296MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS = this.mListener;
        if (bv3FS != null) {
            bv3FS.fUgw8K();
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        if ((j10 & 2) != 0) {
            this.dummyBack.setOnClickListener(this.mCallback11);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.mDirtyFlags != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.paytm.moneytransfer.databinding.MtShimmerLayoutBinding
    public void setListener(net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS) {
        this.mListener = bv3FS;
        synchronized (this) {
            this.mDirtyFlags |= 1;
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

    private MtShimmerLayoutBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (View) objArr[11], (TextView) objArr[14], (View) objArr[12], (ImageView) objArr[1], (View) objArr[16], (ConstraintLayout) objArr[13], (View) objArr[6], (View) objArr[4], (View) objArr[5], (View) objArr[9], (View) objArr[8], (ShimmerFrameLayout) objArr[10], (ShimmerFrameLayout) objArr[2], (ShimmerFrameLayout) objArr[15], (TextView) objArr[7], (ConstraintLayout) objArr[3]);
        this.mDirtyFlags = -1L;
        this.dummyBack.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        this.mCallback11 = new p655vf.MY3jR(this, 1);
        invalidateAll();
    }
}
