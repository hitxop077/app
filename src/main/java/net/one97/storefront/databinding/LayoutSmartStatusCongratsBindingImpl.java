package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Header;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LayoutSmartStatusCongratsBindingImpl extends LayoutSmartStatusCongratsBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.iv_task_done, 3);
        sparseIntArray.put(R.id.level_up_lottie, 4);
    }

    public LayoutSmartStatusCongratsBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
    }

    private boolean onChangeSubview(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0025  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String subtitle;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        net.one97.storefront.modal.sfcommon.View view = this.mSubview;
        long j11 = j10 & 3;
        String title = null;
        if (j11 == 0) {
            subtitle = null;
        } else {
            Header header = view != null ? view.getHeader() : null;
            if (header != null) {
                title = header.getTitle();
                subtitle = header.getSubtitle();
            } else {
                subtitle = null;
            }
        }
        if (j11 != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvCongrats, title);
            cozkde5.XbU7b.osx7Pl0E(this.tvTaskDone, subtitle);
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
        return onChangeSubview((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.LayoutSmartStatusCongratsBinding
    public void setSubview(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mSubview = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.subview);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.subview != i10) {
            return false;
        }
        setSubview((net.one97.storefront.modal.sfcommon.View) obj);
        return true;
    }

    private LayoutSmartStatusCongratsBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (LottieAnimationView) objArr[3], (LottieAnimationView) objArr[4], (TextView) objArr[1], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.congratsCc.setTag(null);
        this.tvCongrats.setTag(null);
        this.tvTaskDone.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
