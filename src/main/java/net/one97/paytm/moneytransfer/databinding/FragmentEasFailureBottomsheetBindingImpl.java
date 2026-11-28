package net.one97.paytm.moneytransfer.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class FragmentEasFailureBottomsheetBindingImpl extends FragmentEasFailureBottomsheetBinding {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.redStripTitle, 1);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.contentHolder, 2);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.title, 3);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.message, 4);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.buttonContainer, 5);
    }

    public FragmentEasFailureBottomsheetBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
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

    private FragmentEasFailureBottomsheetBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (LinearLayout) objArr[5], (ConstraintLayout) objArr[2], (TextView) objArr[4], (TextView) objArr[1], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
