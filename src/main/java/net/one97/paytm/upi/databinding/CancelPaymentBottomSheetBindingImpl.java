package net.one97.paytm.upi.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class CancelPaymentBottomSheetBindingImpl extends CancelPaymentBottomSheetBinding implements Un.MY3jR.InterfaceC0201MY3jR {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback1;
    private final View.OnClickListener mCallback2;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.payContainer, 3);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.pay, 4);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.underline, 5);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.view, 6);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.heading, 7);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.subHeading, 8);
    }

    public CancelPaymentBottomSheetBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 9, sIncludes, sViewsWithIds));
    }

    @Override // Un.MY3jR.InterfaceC0201MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        Ao.MY3jR mY3jR;
        if (i10 != 1) {
            if (i10 == 2 && (mY3jR = this.mListener) != null) {
                mY3jR.z8FYmQ();
                return;
            }
            return;
        }
        Ao.MY3jR mY3jR2 = this.mListener;
        if (mY3jR2 != null) {
            mY3jR2.pShAnnp();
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
            this.cancel.setOnClickListener(this.mCallback2);
            this.dntCancel.setOnClickListener(this.mCallback1);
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

    @Override // net.one97.paytm.upi.databinding.CancelPaymentBottomSheetBinding
    public void setListener(Ao.MY3jR mY3jR) {
        this.mListener = mY3jR;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.ivfTYNl);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (net.one97.paytm.upi.AAnYcst.ivfTYNl != i10) {
            return false;
        }
        setListener((Ao.MY3jR) obj);
        return true;
    }

    private CancelPaymentBottomSheetBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[2], (ConstraintLayout) objArr[0], (TextView) objArr[1], (TextView) objArr[7], (TextView) objArr[4], (FrameLayout) objArr[3], (TextView) objArr[8], (View) objArr[5], (TextView) objArr[6]);
        this.mDirtyFlags = -1L;
        this.cancel.setTag(null);
        this.cancelPaymentBottomSheetNew.setTag(null);
        this.dntCancel.setTag(null);
        setRootTag(view);
        this.mCallback1 = new Un.MY3jR(this, 1);
        this.mCallback2 = new Un.MY3jR(this, 2);
        invalidateAll();
    }
}
