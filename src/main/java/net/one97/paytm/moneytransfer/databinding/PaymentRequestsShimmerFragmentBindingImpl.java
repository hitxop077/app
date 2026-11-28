package net.one97.paytm.moneytransfer.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import net.one97.paytm.common.views.ShimmerFrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class PaymentRequestsShimmerFragmentBindingImpl extends PaymentRequestsShimmerFragmentBinding {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.dummy_back_new, 1);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.dummy_receiver_imageView_new, 2);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.dummy_receiver_name_new, 3);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.dummy_receiver_paying_name_new, 4);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.dummy_amount_new, 5);
    }

    public PaymentRequestsShimmerFragmentBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 6, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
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
            this.mDirtyFlags = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        return true;
    }

    private PaymentRequestsShimmerFragmentBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (View) objArr[5], (ImageView) objArr[1], (View) objArr[2], (View) objArr[3], (View) objArr[4], (ShimmerFrameLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        this.shimmerNew.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
