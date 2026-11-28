package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.customviews.InfiniteGridCustomRecyclerview;
import net.one97.storefront.view.adapter.StoreRatingAdapter;
import net.one97.storefront.view.viewmodel.StoreRatingViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class RatingReviewFragmentBindingImpl extends RatingReviewFragmentBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;
    private final InfiniteGridCustomRecyclerview mboundView1;

    public RatingReviewFragmentBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 2, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        StoreRatingViewModel storeRatingViewModel = this.mModel;
        StoreRatingAdapter storeRatingAdapter = this.mAdapter;
        long j11 = 5 & j10;
        if ((j10 & 6) != 0) {
            StoreRatingViewModel.bindRecyclerViewAdapter(this.mboundView1, storeRatingAdapter);
        }
        if (j11 != 0) {
            StoreRatingViewModel.bindRecyclerViewAdapter(this.mboundView1, storeRatingViewModel);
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

    @Override // net.one97.storefront.databinding.RatingReviewFragmentBinding
    public void setAdapter(StoreRatingAdapter storeRatingAdapter) {
        this.mAdapter = storeRatingAdapter;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.adapter);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.RatingReviewFragmentBinding
    public void setModel(StoreRatingViewModel storeRatingViewModel) {
        this.mModel = storeRatingViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.model);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.model == i10) {
            setModel((StoreRatingViewModel) obj);
            return true;
        }
        if (BR.adapter != i10) {
            return false;
        }
        setAdapter((StoreRatingAdapter) obj);
        return true;
    }

    private RatingReviewFragmentBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        InfiniteGridCustomRecyclerview infiniteGridCustomRecyclerview = (InfiniteGridCustomRecyclerview) objArr[1];
        this.mboundView1 = infiniteGridCustomRecyclerview;
        infiniteGridCustomRecyclerview.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
