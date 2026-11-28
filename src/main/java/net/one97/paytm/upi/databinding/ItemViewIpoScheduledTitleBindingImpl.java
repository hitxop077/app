package net.one97.paytm.upi.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class ItemViewIpoScheduledTitleBindingImpl extends ItemViewIpoScheduledTitleBinding {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    public ItemViewIpoScheduledTitleBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 2, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        So.N1vNRFSd n1vNRFSd = this.mUiData;
        long j11 = j10 & 5;
        String strEszJ2B0a = (j11 == 0 || n1vNRFSd == null) ? null : n1vNRFSd.eszJ2B0a();
        if (j11 != 0) {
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

    @Override // net.one97.paytm.upi.databinding.ItemViewIpoScheduledTitleBinding
    public void setCallback(Qo.RFQ3AA8 rfq3aa8) {
        this.mCallback = rfq3aa8;
    }

    @Override // net.one97.paytm.upi.databinding.ItemViewIpoScheduledTitleBinding
    public void setUiData(So.N1vNRFSd n1vNRFSd) {
        this.mUiData = n1vNRFSd;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.rjljd6i);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (net.one97.paytm.upi.AAnYcst.rjljd6i == i10) {
            setUiData((So.N1vNRFSd) obj);
            return true;
        }
        if (net.one97.paytm.upi.AAnYcst.zDWsfFRp != i10) {
            return false;
        }
        setCallback((Qo.RFQ3AA8) obj);
        return true;
    }

    private ItemViewIpoScheduledTitleBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.tvTitle.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
