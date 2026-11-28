package net.one97.paytm.upi.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class ItemViewContactPermissionBindingImpl extends ItemViewContactPermissionBinding {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.iv_image, 2);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.heading, 3);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.tnc, 4);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.allowContactsTextView, 5);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.privacyPolicyTv, 6);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.dottedLine, 7);
    }

    public ItemViewContactPermissionBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 8, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Boolean bool = this.mPermissionNeverAskAgain;
        long j11 = j10 & 3;
        int i10 = 0;
        if (j11 != 0) {
            boolean zSafeUnbox = androidx.databinding.VI3TfJlk.safeUnbox(bool);
            if (j11 != 0) {
                j10 |= zSafeUnbox ? 8L : 4L;
            }
            if (!zSafeUnbox) {
                i10 = 8;
            }
        }
        if ((j10 & 3) != 0) {
            this.permissionSettings.setVisibility(i10);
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

    @Override // net.one97.paytm.upi.databinding.ItemViewContactPermissionBinding
    public void setPermissionNeverAskAgain(Boolean bool) {
        this.mPermissionNeverAskAgain = bool;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.oZ7qYn);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (net.one97.paytm.upi.AAnYcst.oZ7qYn != i10) {
            return false;
        }
        setPermissionNeverAskAgain((Boolean) obj);
        return true;
    }

    private ItemViewContactPermissionBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[5], (ConstraintLayout) objArr[0], (View) objArr[7], (TextView) objArr[3], (ImageView) objArr[2], (TextView) objArr[1], (TextView) objArr[6], (TextView) objArr[4]);
        this.mDirtyFlags = -1L;
        this.contactsPermissionLayout.setTag(null);
        this.permissionSettings.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
