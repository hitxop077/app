package net.one97.storefront.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewmodel.RatingVHViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SfItemChartBindingImpl extends SfItemChartBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final RelativeLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.star_icon, 4);
    }

    public SfItemChartBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
    }

    private boolean onChangeViewModel(RatingVHViewModel ratingVHViewModel, int i10) {
        if (i10 != BR._all) {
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
        Integer num = this.mRatingData;
        String str = this.mStarNumber;
        String str2 = this.mRatingTotal;
        RatingVHViewModel ratingVHViewModel = this.mViewModel;
        long j11 = 18 & j10;
        int iSafeUnbox = j11 != 0 ? VI3TfJlk.safeUnbox(num) : 0;
        long j12 = 21 & j10;
        Drawable drawable = (j12 == 0 || ratingVHViewModel == null) ? null : ratingVHViewModel.getDrawable(this.progressBar, str);
        long j13 = 24 & j10;
        if (j12 != 0) {
            this.progressBar.setProgressDrawable(drawable);
        }
        if (j11 != 0) {
            this.progressBar.setProgress(iSafeUnbox);
        }
        if (j13 != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.ratingTotal, str2);
        }
        if ((j10 & 20) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.startNumber, str);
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
            this.mDirtyFlags = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeViewModel((RatingVHViewModel) obj, i11);
    }

    @Override // net.one97.storefront.databinding.SfItemChartBinding
    public void setRatingData(Integer num) {
        this.mRatingData = num;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.ratingData);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.SfItemChartBinding
    public void setRatingTotal(String str) {
        this.mRatingTotal = str;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.ratingTotal);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.SfItemChartBinding
    public void setStarNumber(String str) {
        this.mStarNumber = str;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.starNumber);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.ratingData == i10) {
            setRatingData((Integer) obj);
            return true;
        }
        if (BR.starNumber == i10) {
            setStarNumber((String) obj);
            return true;
        }
        if (BR.ratingTotal == i10) {
            setRatingTotal((String) obj);
            return true;
        }
        if (BR.viewModel != i10) {
            return false;
        }
        setViewModel((RatingVHViewModel) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.SfItemChartBinding
    public void setViewModel(RatingVHViewModel ratingVHViewModel) {
        updateRegistration(0, ratingVHViewModel);
        this.mViewModel = ratingVHViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    private SfItemChartBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ProgressBar) objArr[2], (TextView) objArr[3], (SFBaseImageView) objArr[4], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.mboundView0 = relativeLayout;
        relativeLayout.setTag(null);
        this.progressBar.setTag(null);
        this.ratingTotal.setTag(null);
        this.startNumber.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
