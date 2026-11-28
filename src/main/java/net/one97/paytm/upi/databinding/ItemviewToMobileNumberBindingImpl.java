package net.one97.paytm.upi.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class ItemviewToMobileNumberBindingImpl extends ItemviewToMobileNumberBinding {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tvRightArrow, 5);
    }

    public ItemviewToMobileNumberBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 6, sIncludes, sViewsWithIds));
    }

    private boolean onChangeCTAModel(net.one97.paytm.pluginupi.common.model.transaction.AfGFIA afGFIA, int i10) {
        if (i10 != net.one97.paytm.upi.AAnYcst.aXYSYCVY) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        long j11 = j10 & 3;
        if (j11 != 0 && j11 != 0) {
            j10 |= 4;
        }
        if ((j10 & 3) != 0) {
            cozkde5.XbU7b.zDWsfFRp(this.CTASubTitle, null);
            this.CTASubTitle.setText(0);
            this.CTASubTitle1.setText(0);
            this.CTATitle.setText(0);
            cozkde5.RFQ3AA8.eszJ2B0a(this.circularImageView, null);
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
        if (i10 != 0) {
            return false;
        }
        android.support.v4.media.MY3jR.eszJ2B0a(obj);
        return onChangeCTAModel(null, i11);
    }

    @Override // net.one97.paytm.upi.databinding.ItemviewToMobileNumberBinding
    public void setCTAModel(net.one97.paytm.pluginupi.common.model.transaction.AfGFIA afGFIA) {
        updateRegistration(0, afGFIA);
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.eszJ2B0a);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (net.one97.paytm.upi.AAnYcst.eszJ2B0a != i10) {
            return false;
        }
        android.support.v4.media.MY3jR.eszJ2B0a(obj);
        setCTAModel(null);
        return true;
    }

    private ItemviewToMobileNumberBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (TextView) objArr[3], (TextView) objArr[4], (TextView) objArr[2], (ImageView) objArr[1], (ConstraintLayout) objArr[0], (ImageView) objArr[5]);
        this.mDirtyFlags = -1L;
        this.CTASubTitle.setTag(null);
        this.CTASubTitle1.setTag(null);
        this.CTATitle.setTag(null);
        this.circularImageView.setTag(null);
        this.root.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
