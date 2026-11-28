package net.one97.paytm.upi.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class UpiDeeplinkResolverBindingImpl extends UpiDeeplinkResolverBinding {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    public UpiDeeplinkResolverBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 2, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        if ((j10 & 1) != 0) {
            net.one97.paytm.upi.common.util.N1vNRFSd.aXYSYCVY(this.animationView, false);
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

    private UpiDeeplinkResolverBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (LottieAnimationView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.animationView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
