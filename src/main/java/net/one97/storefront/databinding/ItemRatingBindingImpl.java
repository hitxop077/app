package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ObservableDouble;
import androidx.databinding.ObservableInt;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.RecyclerView;
import cozkde5.N1vNRFSd;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.generated.callback.OnRatingBarChangeListener;
import net.one97.storefront.view.viewmodel.RatingVHViewModel;
import net.one97.storefront.view.viewmodel.StoreRatingViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemRatingBindingImpl extends ItemRatingBinding implements OnClickListener.Listener, OnRatingBarChangeListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback132;
    private final View.OnClickListener mCallback133;
    private final View.OnClickListener mCallback134;
    private final RatingBar.OnRatingBarChangeListener mCallback135;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;
    private final Group mboundView5;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(16);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(0, new String[]{"layout_no_rating_reviews_available"}, new int[]{11}, new int[]{R.layout.layout_no_rating_reviews_available});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.header, 12);
        sparseIntArray.put(R.id.view1, 13);
        sparseIntArray.put(R.id.view2, 14);
        sparseIntArray.put(R.id.divider, 15);
    }

    public ItemRatingBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 16, sIncludes, sViewsWithIds));
    }

    private boolean onChangeNoRatingReviewLayout(LayoutNoRatingReviewsAvailableBinding layoutNoRatingReviewsAvailableBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeViewModel(RatingVHViewModel ratingVHViewModel, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 8;
            }
            return true;
        }
        if (i10 != BR.showRatingBar) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModelRatingValue(ObservableDouble observableDouble, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeViewModelShowRatingBar(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        RatingVHViewModel ratingVHViewModel;
        if (i10 == 1) {
            RatingVHViewModel ratingVHViewModel2 = this.mViewModel;
            if (ratingVHViewModel2 != null) {
                ratingVHViewModel2.toggleRatingBar(this.group);
                return;
            }
            return;
        }
        if (i10 != 2) {
            if (i10 == 3 && (ratingVHViewModel = this.mViewModel) != null) {
                ratingVHViewModel.writeAReview();
                return;
            }
            return;
        }
        RatingVHViewModel ratingVHViewModel3 = this.mViewModel;
        if (ratingVHViewModel3 != null) {
            ratingVHViewModel3.writeAReview();
        }
    }

    @Override // net.one97.storefront.generated.callback.OnRatingBarChangeListener.Listener
    public final void _internalCallbackOnRatingChanged(int i10, RatingBar ratingBar, float f10, boolean z10) {
        RatingVHViewModel ratingVHViewModel = this.mViewModel;
        if (ratingVHViewModel != null) {
            ratingVHViewModel.onRatingBarClick(ratingBar, f10, z10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        int i10;
        RecyclerView.GU39Hcg gU39Hcg;
        String str;
        String strValueOf;
        float f10;
        int ratingChartVisivility;
        RecyclerView.GU39Hcg ratingAdapter;
        Integer totalRatings;
        Double avgRating;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        RatingVHViewModel ratingVHViewModel = this.mViewModel;
        int i11 = 0;
        double d10 = 0.0d;
        if ((29 & j10) != 0) {
            if ((j10 & 25) == 0) {
                i10 = 0;
            } else {
                ObservableInt showRatingBar = ratingVHViewModel != null ? ratingVHViewModel.getShowRatingBar() : null;
                updateRegistration(0, showRatingBar);
                if (showRatingBar != null) {
                    i10 = showRatingBar.get();
                } else {
                    i10 = 0;
                }
            }
            if ((j10 & 24) != 0) {
                if (ratingVHViewModel != null) {
                    ratingAdapter = ratingVHViewModel.getRatingAdapter();
                    ratingChartVisivility = ratingVHViewModel.getRatingChartVisivility();
                    totalRatings = ratingVHViewModel.getTotalRatings();
                    avgRating = ratingVHViewModel.getAvgRating();
                    j11 = 0;
                } else {
                    j11 = 0;
                    ratingChartVisivility = 0;
                    totalRatings = null;
                    avgRating = null;
                    ratingAdapter = null;
                }
                j12 = 28;
                str = totalRatings + " Ratings";
                double dSafeUnbox = VI3TfJlk.safeUnbox(avgRating);
                strValueOf = String.valueOf(dSafeUnbox);
                f10 = (float) dSafeUnbox;
            } else {
                j11 = 0;
                j12 = 28;
                str = null;
                strValueOf = null;
                f10 = 0.0f;
                ratingChartVisivility = 0;
                ratingAdapter = null;
            }
            if ((j10 & j12) != j11) {
                ObservableDouble ratingValue = ratingVHViewModel != null ? ratingVHViewModel.getRatingValue() : null;
                updateRegistration(2, ratingValue);
                if (ratingValue != null) {
                    d10 = ratingValue.get();
                }
            }
            gU39Hcg = ratingAdapter;
            i11 = ratingChartVisivility;
        } else {
            j11 = 0;
            j12 = 28;
            i10 = 0;
            gU39Hcg = null;
            str = null;
            strValueOf = null;
            f10 = 0.0f;
        }
        if ((j10 & 24) != j11) {
            N1vNRFSd.aXYSYCVY(this.avgRatingBar, f10);
            this.mboundView5.setVisibility(i11);
            StoreRatingViewModel.bindRecyclerViewAdapter(this.ratingChartRv, gU39Hcg);
            cozkde5.XbU7b.osx7Pl0E(this.ratingCount, str);
            cozkde5.XbU7b.osx7Pl0E(this.storeRating, strValueOf);
        }
        if ((j10 & 25) != j11) {
            this.group.setVisibility(i10);
        }
        if ((16 & j10) != j11) {
            this.rateButton.setOnClickListener(this.mCallback132);
            this.rateString.setOnClickListener(this.mCallback133);
            N1vNRFSd.eszJ2B0a(this.ratingBar, this.mCallback135, null);
            this.writeReview.setOnClickListener(this.mCallback134);
        }
        if ((j10 & j12) != j11) {
            StoreRatingViewModel.setRatingReviewText(this.rateString, Double.valueOf(d10));
            RatingVHViewModel.setRating(this.ratingBar, Double.valueOf(d10));
        }
        VI3TfJlk.executeBindingsOn(this.noRatingReviewLayout);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.noRatingReviewLayout.hasPendingBindings();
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
        this.noRatingReviewLayout.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeViewModelShowRatingBar((ObservableInt) obj, i11);
        }
        if (i10 == 1) {
            return onChangeNoRatingReviewLayout((LayoutNoRatingReviewsAvailableBinding) obj, i11);
        }
        if (i10 == 2) {
            return onChangeViewModelRatingValue((ObservableDouble) obj, i11);
        }
        if (i10 != 3) {
            return false;
        }
        return onChangeViewModel((RatingVHViewModel) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.noRatingReviewLayout.setLifecycleOwner(rkdvoZ);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.viewModel != i10) {
            return false;
        }
        setViewModel((RatingVHViewModel) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.ItemRatingBinding
    public void setViewModel(RatingVHViewModel ratingVHViewModel) {
        updateRegistration(3, ratingVHViewModel);
        this.mViewModel = ratingVHViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    private ItemRatingBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 4, (RatingBar) objArr[8], (View) objArr[15], (Group) objArr[6], (TextView) objArr[12], (LayoutNoRatingReviewsAvailableBinding) objArr[11], (TextView) objArr[1], (TextView) objArr[2], (RatingBar) objArr[4], (RecyclerView) objArr[10], (TextView) objArr[9], (TextView) objArr[7], (View) objArr[13], (View) objArr[14], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.avgRatingBar.setTag(null);
        this.group.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        Group group = (Group) objArr[5];
        this.mboundView5 = group;
        group.setTag(null);
        setContainedBinding(this.noRatingReviewLayout);
        this.rateButton.setTag(null);
        this.rateString.setTag(null);
        this.ratingBar.setTag(null);
        this.ratingChartRv.setTag(null);
        this.ratingCount.setTag(null);
        this.storeRating.setTag(null);
        this.writeReview.setTag(null);
        setRootTag(view);
        this.mCallback134 = new OnClickListener(this, 3);
        this.mCallback132 = new OnClickListener(this, 1);
        this.mCallback135 = new OnRatingBarChangeListener(this, 4);
        this.mCallback133 = new OnClickListener(this, 2);
        invalidateAll();
    }
}
