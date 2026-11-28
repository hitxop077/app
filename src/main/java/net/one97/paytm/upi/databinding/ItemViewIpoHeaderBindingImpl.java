package net.one97.paytm.upi.databinding;

import android.text.Spannable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class ItemViewIpoHeaderBindingImpl extends ItemViewIpoHeaderBinding implements Un.MY3jR.InterfaceC0201MY3jR {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback10;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    public ItemViewIpoHeaderBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 4, sIncludes, sViewsWithIds));
    }

    @Override // Un.MY3jR.InterfaceC0201MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        Qo.RFQ3AA8 rfq3aa8 = this.mCallback;
        if (rfq3aa8 != null) {
            rfq3aa8.hLnhOuCL();
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        Spannable spannableAXYSYCVY;
        boolean zELbhX59K;
        String strEszJ2B0a;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        So.AAnYcst aAnYcst = this.mUiData;
        long j11 = 5 & j10;
        if (j11 == 0 || aAnYcst == null) {
            spannableAXYSYCVY = null;
            zELbhX59K = false;
            strEszJ2B0a = null;
        } else {
            zELbhX59K = aAnYcst.eLbhX59K();
            spannableAXYSYCVY = aAnYcst.aXYSYCVY();
            strEszJ2B0a = aAnYcst.eszJ2B0a();
        }
        if ((j10 & 4) != 0) {
            this.ivSetUpNew.setOnClickListener(this.mCallback10);
        }
        if (j11 != 0) {
            net.one97.paytm.upi.common.util.N1vNRFSd.zDWsfFRp(this.ivSetUpNew, zELbhX59K);
            net.one97.paytm.upi.common.util.N1vNRFSd.rjljd6i(this.tvSubTitle, spannableAXYSYCVY);
            cozkde5.XbU7b.osx7Pl0E(this.tvTitle, strEszJ2B0a);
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
            this.mDirtyFlags = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.paytm.upi.databinding.ItemViewIpoHeaderBinding
    public void setCallback(Qo.RFQ3AA8 rfq3aa8) {
        this.mCallback = rfq3aa8;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.zDWsfFRp);
        super.requestRebind();
    }

    @Override // net.one97.paytm.upi.databinding.ItemViewIpoHeaderBinding
    public void setUiData(So.AAnYcst aAnYcst) {
        this.mUiData = aAnYcst;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.rjljd6i);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (net.one97.paytm.upi.AAnYcst.rjljd6i == i10) {
            setUiData((So.AAnYcst) obj);
            return true;
        }
        if (net.one97.paytm.upi.AAnYcst.zDWsfFRp != i10) {
            return false;
        }
        setCallback((Qo.RFQ3AA8) obj);
        return true;
    }

    private ItemViewIpoHeaderBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ImageView) objArr[3], (TextView) objArr[2], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.ivSetUpNew.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.tvSubTitle.setTag(null);
        this.tvTitle.setTag(null);
        setRootTag(view);
        this.mCallback10 = new Un.MY3jR(this, 1);
        invalidateAll();
    }
}
