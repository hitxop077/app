package net.one97.storefront.databinding;

import android.text.Html;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.ratingreview.CJRReviewDetail;
import net.one97.storefront.modal.ratingreview.TextUtils;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewmodel.ReviewVHViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SfItemReviewsBindingImpl extends SfItemReviewsBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback66;
    private long mDirtyFlags;
    private final View mboundView6;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.star, 7);
    }

    public SfItemReviewsBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 8, sIncludes, sViewsWithIds));
    }

    private boolean onChangeViewModel(ReviewVHViewModel reviewVHViewModel, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 == BR.rating) {
            synchronized (this) {
                this.mDirtyFlags |= 2;
            }
            return true;
        }
        if (i10 == BR.reviewDetail) {
            synchronized (this) {
                this.mDirtyFlags |= 4;
            }
            return true;
        }
        if (i10 == BR.reviewDate) {
            synchronized (this) {
                this.mDirtyFlags |= 8;
            }
            return true;
        }
        if (i10 != BR.name) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        ReviewVHViewModel reviewVHViewModel = this.mViewModel;
        if (reviewVHViewModel != null) {
            reviewVHViewModel.onReportClick();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003e A[PHI: r2
  0x003e: PHI (r2v3 long) = (r2v0 long), (r2v5 long) binds: [B:9:0x0022, B:18:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0083  */
    /* JADX WARN: Code duplicated, block: B:40:0x0088  */
    /* JADX WARN: Code duplicated, block: B:42:0x008c  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        int i10;
        String str;
        String date;
        String str2;
        String strValueOf;
        CJRReviewDetail reviewDetail;
        String reviewDate;
        String name;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ReviewVHViewModel reviewVHViewModel = this.mViewModel;
        int rating = 0;
        String description = null;
        if ((63 & j10) != 0) {
            long j12 = j10 & 33;
            if (j12 == 0) {
                i10 = 0;
            } else {
                boolean zIsLastItem = reviewVHViewModel != null ? reviewVHViewModel.isLastItem() : false;
                if (j12 != 0) {
                    j10 |= zIsLastItem ? 128L : 64L;
                }
                if (zIsLastItem) {
                    i10 = 8;
                } else {
                    i10 = 0;
                }
            }
            if ((j10 & 35) != 0) {
                rating = reviewVHViewModel != null ? reviewVHViewModel.getRating() : 0;
                strValueOf = String.valueOf(rating);
            } else {
                strValueOf = null;
            }
            if ((j10 & 57) != 0) {
                if (reviewVHViewModel != null) {
                    reviewDate = reviewVHViewModel.getReviewDate();
                    name = reviewVHViewModel.getName();
                    j11 = 0;
                } else {
                    j11 = 0;
                    reviewDate = null;
                    name = null;
                }
                if (reviewVHViewModel != null) {
                    date = reviewVHViewModel.getDate(reviewDate, name);
                }
                if ((j10 & 37) != j11) {
                    if (reviewVHViewModel != null) {
                        reviewDetail = reviewVHViewModel.getReviewDetail();
                    } else {
                        reviewDetail = null;
                    }
                    if (reviewDetail != null) {
                        description = reviewDetail.getDescription();
                    }
                }
                str2 = description;
                str = strValueOf;
            } else {
                j11 = 0;
            }
            date = null;
            if ((j10 & 37) != j11) {
                if (reviewVHViewModel != null) {
                    reviewDetail = reviewVHViewModel.getReviewDetail();
                } else {
                    reviewDetail = null;
                }
                if (reviewDetail != null) {
                    description = reviewDetail.getDescription();
                }
            }
            str2 = description;
            str = strValueOf;
        } else {
            j11 = 0;
            i10 = 0;
            str = null;
            date = null;
            str2 = null;
        }
        if ((57 & j10) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.date, date);
        }
        if ((j10 & 35) != j11) {
            TextUtils.setBackGroundColor(this.group, rating);
            cozkde5.XbU7b.osx7Pl0E(this.rating, str);
        }
        if ((j10 & 33) != j11) {
            this.mboundView6.setVisibility(i10);
        }
        if ((32 & j10) != j11) {
            this.report.setOnClickListener(this.mCallback66);
            TextView textView = this.report;
            cozkde5.XbU7b.osx7Pl0E(textView, Html.fromHtml(String.valueOf(textView.getResources().getString(R.string.report))));
        }
        if ((j10 & 37) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.review, str2);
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
            this.mDirtyFlags = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeViewModel((ReviewVHViewModel) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.viewModel != i10) {
            return false;
        }
        setViewModel((ReviewVHViewModel) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.SfItemReviewsBinding
    public void setViewModel(ReviewVHViewModel reviewVHViewModel) {
        updateRegistration(0, reviewVHViewModel);
        this.mViewModel = reviewVHViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    private SfItemReviewsBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (TextView) objArr[4], (Group) objArr[1], (TextView) objArr[2], (TextView) objArr[5], (TextView) objArr[3], (ConstraintLayout) objArr[0], (SFBaseImageView) objArr[7]);
        this.mDirtyFlags = -1L;
        this.date.setTag(null);
        this.group.setTag(null);
        View view2 = (View) objArr[6];
        this.mboundView6 = view2;
        view2.setTag(null);
        this.rating.setTag(null);
        this.report.setTag(null);
        this.review.setTag(null);
        this.root.setTag(null);
        setRootTag(view);
        this.mCallback66 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
