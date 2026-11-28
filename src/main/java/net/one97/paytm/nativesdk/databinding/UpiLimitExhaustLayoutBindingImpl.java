package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class UpiLimitExhaustLayoutBindingImpl extends UpiLimitExhaustLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.iv_upi_limit_information, 2);
        sparseIntArray.put(R.id.tvUpiLimitHeader, 3);
    }

    public UpiLimitExhaustLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 4, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        String string = this.mUpiLimitExhaustMessage;
        long j11 = j10 & 3;
        boolean z10 = false;
        if (j11 != 0) {
            z10 = string != null;
            if (j11 != 0) {
                j10 |= z10 ? 8L : 4L;
            }
        }
        long j12 = j10 & 3;
        if (j12 == 0) {
            string = null;
        } else if (!z10) {
            string = this.tvUpiLimitErrorMessage.getResources().getString(R.string.pg_upi_limit_exhaust_error_msg);
        }
        if (j12 != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvUpiLimitErrorMessage, string);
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

    @Override // net.one97.paytm.nativesdk.databinding.UpiLimitExhaustLayoutBinding
    public void setUpiLimitExhaustMessage(String str) {
        this.mUpiLimitExhaustMessage = str;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.upiLimitExhaustMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.upiLimitExhaustMessage != i10) {
            return false;
        }
        setUpiLimitExhaustMessage((String) obj);
        return true;
    }

    private UpiLimitExhaustLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ImageView) objArr[2], (TextView) objArr[1], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.tvUpiLimitErrorMessage.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
