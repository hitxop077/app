package net.one97.paytm.upi.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class ItemViewKnowMoreBindingImpl extends ItemViewKnowMoreBinding {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    public ItemViewKnowMoreBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 3, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String strEszJ2B0a;
        Drawable drawableAXYSYCVY;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        So.XbU7b xbU7b = this.mUiData;
        long j11 = j10 & 3;
        if (j11 == 0 || xbU7b == null) {
            strEszJ2B0a = null;
            drawableAXYSYCVY = null;
        } else {
            strEszJ2B0a = xbU7b.eszJ2B0a();
            drawableAXYSYCVY = xbU7b.aXYSYCVY();
        }
        if (j11 != 0) {
            cozkde5.RFQ3AA8.eszJ2B0a(this.ivLogo, drawableAXYSYCVY);
            cozkde5.XbU7b.osx7Pl0E(this.tvSubTitle, strEszJ2B0a);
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

    @Override // net.one97.paytm.upi.databinding.ItemViewKnowMoreBinding
    public void setUiData(So.XbU7b xbU7b) {
        this.mUiData = xbU7b;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.rjljd6i);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (net.one97.paytm.upi.AAnYcst.rjljd6i != i10) {
            return false;
        }
        setUiData((So.XbU7b) obj);
        return true;
    }

    private ItemViewKnowMoreBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ImageView) objArr[1], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.ivLogo.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.tvSubTitle.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
