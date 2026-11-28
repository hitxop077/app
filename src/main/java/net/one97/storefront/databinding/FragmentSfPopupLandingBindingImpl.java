package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.customviews.SFCustomPager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class FragmentSfPopupLandingBindingImpl extends FragmentSfPopupLandingBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.sfNoNetwork, 3);
        sparseIntArray.put(R.id.cv_folder_view, 4);
        sparseIntArray.put(R.id.closeButton, 5);
        sparseIntArray.put(R.id.sfLoadingItem, 6);
        sparseIntArray.put(R.id.shimmer_ll, 7);
        sparseIntArray.put(R.id.view_pager, 8);
        sparseIntArray.put(R.id.scroll_indicator, 9);
        sparseIntArray.put(R.id.view, 10);
        sparseIntArray.put(R.id.view1, 11);
    }

    public FragmentSfPopupLandingBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 12, sIncludes, sViewsWithIds));
    }

    private boolean onChangeData(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 != BR.title) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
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
        net.one97.storefront.modal.sfcommon.View view = this.mData;
        long j11 = j10 & 7;
        String title = (j11 == 0 || view == null) ? null : view.getTitle();
        if (j11 != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.title, title);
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
        if (i10 != 0) {
            return false;
        }
        return onChangeData((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.FragmentSfPopupLandingBinding
    public void setData(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mData = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.data);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.data != i10) {
            return false;
        }
        setData((net.one97.storefront.modal.sfcommon.View) obj);
        return true;
    }

    private FragmentSfPopupLandingBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[1], (SFBaseImageView) objArr[5], (CardView) objArr[4], (ConstraintLayout) objArr[0], (LinearLayout) objArr[9], (ShimmerFrameLayout) objArr[6], (View) objArr[3], (View) objArr[7], (TextView) objArr[2], (View) objArr[10], (View) objArr[11], (SFCustomPager) objArr[8]);
        this.mDirtyFlags = -1L;
        this.clCardLayout.setTag(null);
        this.parentCardview.setTag(null);
        this.title.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
