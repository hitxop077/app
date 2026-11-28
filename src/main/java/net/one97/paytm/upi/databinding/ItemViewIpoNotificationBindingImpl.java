package net.one97.paytm.upi.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class ItemViewIpoNotificationBindingImpl extends ItemViewIpoNotificationBinding implements Un.MY3jR.InterfaceC0201MY3jR {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback21;
    private long mDirtyFlags;

    public ItemViewIpoNotificationBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 4, sIncludes, sViewsWithIds));
    }

    @Override // Un.MY3jR.InterfaceC0201MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        Qo.RFQ3AA8 rfq3aa8 = this.mCallback;
        if (rfq3aa8 != null) {
            rfq3aa8.cVesuPTl();
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String strEszJ2B0a;
        String strAXYSYCVY;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        So.LNd998w lNd998w = this.mUiData;
        long j11 = 5 & j10;
        if (j11 == 0 || lNd998w == null) {
            strEszJ2B0a = null;
            strAXYSYCVY = null;
        } else {
            strEszJ2B0a = lNd998w.eszJ2B0a();
            strAXYSYCVY = lNd998w.aXYSYCVY();
        }
        if ((j10 & 4) != 0) {
            this.ivClose.setOnClickListener(this.mCallback21);
        }
        if (j11 != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvNotificationDetail, strEszJ2B0a);
            cozkde5.XbU7b.osx7Pl0E(this.tvNotificationTitle, strAXYSYCVY);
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

    @Override // net.one97.paytm.upi.databinding.ItemViewIpoNotificationBinding
    public void setCallback(Qo.RFQ3AA8 rfq3aa8) {
        this.mCallback = rfq3aa8;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.zDWsfFRp);
        super.requestRebind();
    }

    @Override // net.one97.paytm.upi.databinding.ItemViewIpoNotificationBinding
    public void setUiData(So.LNd998w lNd998w) {
        this.mUiData = lNd998w;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.rjljd6i);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (net.one97.paytm.upi.AAnYcst.rjljd6i == i10) {
            setUiData((So.LNd998w) obj);
            return true;
        }
        if (net.one97.paytm.upi.AAnYcst.zDWsfFRp != i10) {
            return false;
        }
        setCallback((Qo.RFQ3AA8) obj);
        return true;
    }

    private ItemViewIpoNotificationBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (MaterialCardView) objArr[0], (ImageView) objArr[3], (TextView) objArr[2], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.cvRoot.setTag(null);
        this.ivClose.setTag(null);
        this.tvNotificationDetail.setTag(null);
        this.tvNotificationTitle.setTag(null);
        setRootTag(view);
        this.mCallback21 = new Un.MY3jR(this, 1);
        invalidateAll();
    }
}
