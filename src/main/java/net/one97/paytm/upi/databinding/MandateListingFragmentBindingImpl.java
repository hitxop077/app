package net.one97.paytm.upi.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class MandateListingFragmentBindingImpl extends MandateListingFragmentBinding {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.guide_left, 1);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.guide_right, 2);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.guide_vertical, 3);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.iv_back, 4);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.iv_title, 5);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.ivRefresh, 6);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.rvIPOOptions, 7);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.bottomPowerLayout, 8);
    }

    public MandateListingFragmentBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 9, sIncludes, sViewsWithIds));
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

    private MandateListingFragmentBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ImageView) objArr[8], (Guideline) objArr[1], (Guideline) objArr[2], (Guideline) objArr[3], (ConstraintLayout) objArr[0], (ImageView) objArr[4], (ImageView) objArr[6], (TextView) objArr[5], (RecyclerView) objArr[7]);
        this.mDirtyFlags = -1L;
        this.iPOListing.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
